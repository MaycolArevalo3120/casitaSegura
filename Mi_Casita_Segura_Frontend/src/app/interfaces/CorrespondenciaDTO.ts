export interface CorrespondenciaDTO {
  descripcion: string;
  remitente: number;      // ← id del catalogo detalle
  modoEntrega: number;    // ← id del catalogo detalle
  idEmpleadoResibe: number;
  idResidente: number;
  idUsuario: number;
}

