import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { getCars } from './api';

export default function CarList() {
  const [cars, setCars] = useState(null);
  const [error, setError] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    getCars().then(setCars).catch((e) => setError(e.message));
  }, []);

  if (error) return <p className="error">Nie udało się pobrać aut. {error}</p>;
  if (!cars) return <div className="spinner" />;

  return (
    <>
      <h1>Wybierz auto</h1>
      {cars.length === 0 && <p>Brak dostępnych aut.</p>}
      <table>
        <tbody>
          {cars.map((car) => {
            const open = () => navigate(`/rent/${car.id}`);
            return (
              // id jest ukryte: używamy go tylko przy wyborze wiersza
              <tr key={car.id} tabIndex={0} onClick={open}
                  onKeyDown={(e) => e.key === 'Enter' && open()}>
                <td className="photo">
                  <img src={car.imageUrl} alt={`${car.brand} ${car.model}`} />
                </td>
                <td>
                  <strong>{car.brand}</strong>
                  <div className="muted">{car.model}</div>
                </td>
                <td className="price">{Number(car.price).toFixed(2)} USD</td>
              </tr>
            );
          })}
        </tbody>
      </table>
    </>
  );
}
