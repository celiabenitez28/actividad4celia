package Actividad4;

public class Cliente {

	int DNI;
	String nombre;
	String apellido;
	double telefono;
	String mail;
	String direccion;
	String localidad;
	int codigopostal;
	int clavedeseguridad;
	char clasedecliente = 'C';
	String tipodetarjeta;
	int numerodetarjeta;

	// Atributo unificado
	String tipoBilletera;

	double saldoEnCuenta;
	double deudaTarjeta;

	public Cliente() {
		super();
	}

	// Constructor actualizado
	public Cliente(String nombre, String apellido, double telefono, String mail, String direccion, String localidad,
			int codigopostal, int clavedeseguridad, char clasedecliente, String tipodetarjeta, int numerodetarjeta,
			String tipoBilletera) {

		this.nombre = nombre;
		this.apellido = apellido;
		this.telefono = telefono;
		this.mail = mail;
		this.direccion = direccion;
		this.localidad = localidad;
		this.codigopostal = codigopostal;
		this.clavedeseguridad = clavedeseguridad;
		this.clasedecliente = clasedecliente;
		this.tipodetarjeta = tipodetarjeta;
		this.numerodetarjeta = numerodetarjeta;
		this.tipoBilletera = tipoBilletera; // Se asigna el valor único
	}

	// --- Getters y Setters actualizados ---

	public String getTipoBilletera() {
		return tipoBilletera;
	}

	public void setTipoBilletera(String tipoBilletera) {
		this.tipoBilletera = tipoBilletera;
	}

	// (El resto de tus getters y setters de DNI, nombre, etc., se mantienen igual)

	public int getDNI() {
		return DNI;
	}

	public void setDNI(int dNI) {
		DNI = dNI;
	}

	public double getSaldoEnCuenta() {
		return saldoEnCuenta;
	}

	public void setSaldoEnCuenta(double saldoEnCuenta) {
		this.saldoEnCuenta = saldoEnCuenta;
	}

	public double getDeudaTarjeta() {
		return deudaTarjeta;
	}

	public void setDeudaTarjeta(double deudaTarjeta) {
		this.deudaTarjeta = deudaTarjeta;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public double getTelefono() {
		return telefono;
	}

	public void setTelefono(double telefono) {
		this.telefono = telefono;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public int getCodigopostal() {
		return codigopostal;
	}

	public void setCodigopostal(int codigopostal) {
		this.codigopostal = codigopostal;
	}

	public int getClavedeseguridad() {
		return clavedeseguridad;
	}

	public void setClavedeseguridad(int clavedeseguridad) {
		this.clavedeseguridad = clavedeseguridad;
	}

	public char getClasedecliente() {
		return clasedecliente;
	}

	public void setClasedecliente(char clasedecliente) {
		this.clasedecliente = clasedecliente;
	}

	public String getTipodetarjeta() {
		return tipodetarjeta;
	}

	public void setTipodetarjeta(String tipodetarjeta) {
		this.tipodetarjeta = tipodetarjeta;
	}

	public int getNumerodetarjeta() {
		return numerodetarjeta;
	}

	public void setNumerodetarjeta(int numerodetarjeta) {
		this.numerodetarjeta = numerodetarjeta;
	}

	public void cobroMantenimiento() {
		deudaTarjeta += 5000;
	}

	public void InterésporAhorros() {
		saldoEnCuenta *= 1.10;

	}

	public void CierreMes() {
		 double	 saldoTotal= saldoEnCuenta - deudaTarjeta;
	System.out.println("SaldoTotal: $"+saldoTotal);
	}

	@Override
	public String toString() {
		return "Cliente [DNI=" + DNI + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono=" + telefono
				+ ", mail=" + mail + ", direccion=" + direccion + ", localidad=" + localidad + ", codigopostal="
				+ codigopostal + ", clavedeseguridad=" + clavedeseguridad + ", clasedecliente=" + clasedecliente
				+ ", tipodetarjeta=" + tipodetarjeta + ", numerodetarjeta=" + numerodetarjeta + ", tipoBilletera="
				+ tipoBilletera + ", saldoEnCuenta=" + saldoEnCuenta + ", deudaTarjeta=" + deudaTarjeta + "]";
	}
public void MostrarResumen() {
	System.out.println(toString());
}
}
