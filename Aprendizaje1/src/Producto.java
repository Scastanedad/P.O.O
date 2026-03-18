public class Producto {

        private String nombre;
        private double precio;

        //Para crear un constructor debemos ponerle el mismo nombre que la clase, aparte va sin tipo de retorno
        public Producto(String nombre, double precio){
            //Usamos this para referirnos al atributo del objeto que estemos instanciando
            this.nombre = nombre;
            this.precio = precio;
        }

        public void mostrarInfo(){
            System.out.println("Producto: "+ this.nombre +" | Precio: "+ this.precio);
        }

        public String getNombre(){
            return this.nombre;
        }

        //Los getters siempre seran del mismo tipo que el dato que retornan
        public double getPrecio(){
            return this.precio;
        }
        //EL objetivo de los metodos setters es cambiar algo del objeto, por lo tanto no retornan nada, por ende, 'void'
        public void setNombre(String nombre){
                if (nombre != null  && !nombre.isEmpty() ){
                    this.nombre = nombre;
                } else {
                    System.out.println("Nombre en formato no valido");
                }
        }

        public void setPrecio(double precio){
            if (precio >0){
                this.precio = precio;
            } else{
                System.out.println("Precio invalido");
            }

        }
}
