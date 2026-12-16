import axios from 'axios';
import type { Film } from '../types/film';

export async function ladeFilme(): Promise<Film[]> {
  const antwort = await axios.get<Film[]>('/api/filme')
  return antwort.data
}
