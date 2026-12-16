import { useQuery } from '@tanstack/react-query'
import { ladeFilme } from '../api/filme'

export function useFilme() {
  return useQuery({
    queryKey: ['filme'],
    queryFn: ladeFilme,
  })
}
