// Wszystkie zapytania do gateway w jednym miejscu.
// Prefiks /api obsługuje proxy (Vite lokalnie, nginx w Dockerze).
async function request(path, options) {
  const res = await fetch('/api' + path, options);
  if (!res.ok) throw new Error(`Błąd serwera (${res.status})`);
  return res.json();
}

export const getCars = () => request('/car');
export const getStatus = (uuid) => request(`/car/rental/status/${uuid}`);
export const getResult = (uuid) => request(`/car/rental/result/${uuid}`);

// UWAGA: kształt body musi odpowiadać klasie RentalInput w gateway.
export const rentCar = (carId, { driver, startDate, endDate }) =>
  request(`/car/rental/${carId}`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ driver, startDate, endDate }),
  });
