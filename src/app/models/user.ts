export interface User {
  id?: number;
  username: string;
  password?: string;       // opcional, nunca debería viajar en respuestas
  roles: string[];         // ['ROLE_ADMIN', 'ROLE_USER']
  enabled?: boolean;
}
