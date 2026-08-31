import { render, screen } from '@testing-library/react';
import App from './App';

test('renders the hotel navigation', () => {
  render(<App />);
  const linkElement = screen.getByRole('link', { name: /hm hotel/i });
  expect(linkElement).toBeInTheDocument();
});
