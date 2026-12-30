import { createRoot } from 'react-dom/client';
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import CarList from './CarList';
import RentForm from './RentForm';
import Status from './Status';
import './style.css';

createRoot(document.getElementById('root')).render(
  <BrowserRouter>
    <main>
      <Routes>
        <Route path="/" element={<CarList />} />
        <Route path="/rent/:carId" element={<RentForm />} />
        <Route path="/status/:uuid" element={<Status />} />
      </Routes>
    </main>
  </BrowserRouter>
);
