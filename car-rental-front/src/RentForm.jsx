import { useState } from 'react';
import { Link, useNavigate, useParams } from 'react-router-dom';
import { rentCar } from './api';

// Input type="date" zwraca "RRRR-MM-DD". Jackson zamienia to
// na XMLGregorianCalendar, więc niczego nie konwertujemy.
function DateField({ label, name, value, onChange, min }) {
  return (
    <label>
      {label}
      <input type="date" name={name} value={value} onChange={onChange}
             min={min} required />
    </label>
  );
}

export default function RentForm() {
  const { carId } = useParams();
  const navigate = useNavigate();
  const [error, setError] = useState('');
  const [sending, setSending] = useState(false);
  const [form, setForm] = useState({
    licenseNumber: '', licenseIssueDate: '', licenseExpireDate: '',
    birthDate: '', startDate: '', endDate: '',
  });

  const today = new Date().toLocaleDateString('sv-SE'); // RRRR-MM-DD, czas lokalny
  const field = (name) => ({
    name,
    value: form[name],
    onChange: (e) => setForm({ ...form, [name]: e.target.value }),
  });

  async function submit(e) {
    e.preventDefault();
    setSending(true);
    setError('');
    const { startDate, endDate, ...driver } = form;
    try {
      const uuid = await rentCar(carId, { driver, startDate, endDate });
      navigate(`/status/${uuid}`);
    } catch (err) {
      setError(err.message);
      setSending(false);
    }
  }

  return (
    <form onSubmit={submit}>
      <Link to="/">Wróć do listy</Link>
      <h1>Dane kierowcy</h1>
      <label>
        Numer prawa jazdy
        <input {...field('licenseNumber')} required />
      </label>
      <DateField label="Data wydania prawa jazdy" {...field('licenseIssueDate')} />
      <DateField label="Data ważności prawa jazdy" {...field('licenseExpireDate')} />
      <DateField label="Data urodzenia" {...field('birthDate')} />

      <h2>Okres wynajmu</h2>
      <DateField label="Od" {...field('startDate')} min={today} />
      <DateField label="Do" {...field('endDate')} min={form.startDate || today} />

      {error && <p className="error">Nie udało się wysłać. {error}</p>}
      <button disabled={sending}>{sending ? 'Wysyłanie…' : 'Wyślij'}</button>
    </form>
  );
}
