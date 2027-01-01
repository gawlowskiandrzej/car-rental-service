import { useEffect, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import { getStatus, getResult } from './api';

export default function Status() {
  const { uuid } = useParams();
  const [status, setStatus] = useState('PENDING');
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');
  const [message, setMessage] = useState('');

  useEffect(() => {
    let timer;
    let active = true;

    async function poll() {
      try {
        const { status, message } = await getStatus(uuid);
        if (status === 'CONFIRMED') {
          const data = await getResult(uuid);
          if (active) { setResult(data); setStatus(status); }
          return;
        }
        if (status === 'CANCELLED') {
          if (active) { setMessage(message); setStatus(status); }
          return;
        }
        if (active) setError('');
      } catch (e) {
        if (active) setError(e.message);
      }
      if (active) timer = setTimeout(poll, 1000);
    }

    poll();
    return () => { active = false; clearTimeout(timer); };
  }, [uuid]);

  if (status === 'CANCELLED') {
    return (
      <div className="center">
        <div className="fail-icon">✕</div>
        <h1>Operacja nie powiodła się</h1>
        {message && <p className="error">{message}</p>}
        <Link to="/">Wróć do listy</Link>
      </div>
    );
  }

  if (status !== 'CONFIRMED') {
    return (
      <div className="center">
        <div className="spinner" />
        <p>Przetwarzamy rezerwację…</p>
        {error && <p className="error">{error}. Próbuję ponownie.</p>}
      </div>
    );
  }

  const parts = Object.values(result).flat();
  const car = parts.find((p) => p?.serviceName === 'rental');
  const policy = parts.find((p) => p?.serviceName === 'insurance');
  const premium = policy?.insurancePremium;

  return (
    <>
      <h1>Rezerwacja potwierdzona</h1>
      {car && (
        <section>
          <h2>Auto</h2>
          <img src={car.imageUrl} alt={`${car.brand} ${car.model}`} />
          <p><strong>{car.brand}</strong> <span className="muted">{car.model}</span></p>
          <p>Cena wynajmu: <strong>{Number(car.price).toFixed(2)} USD</strong></p>
          <p className="muted">Numer referencyjny: {car.externalReference}</p>
        </section>
      )}
      {policy && (
        <section>
          <h2>Ubezpieczenie</h2>
          <p>Cena polisy: <strong>
            {premium ? `${Number(premium.premium).toFixed(2)} ${premium.currency}` : 'brak'}
          </strong></p>
          <p>Numer polisy: {policy.policyNumber}</p>
          <p>Wystawiona: {policy.issuedAt
              ? new Date(policy.issuedAt).toLocaleString('pl-PL')
              : ''}
          </p>
          <p className="muted">Numer referencyjny: {policy.externalReference}</p>
        </section>
      )}
      <Link to="/">Wróć do listy</Link>
    </>
  );
}
