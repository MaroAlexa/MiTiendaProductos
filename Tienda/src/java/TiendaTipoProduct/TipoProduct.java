/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TiendaTipoProduct;


public class TipoProduct {
    private int Id;
    private String Categoria;    

    public TipoProduct() {
    }

    public TipoProduct(int Id, String Categoria) {
        this.Id = Id;
        this.Categoria = Categoria;
    }

    

    public int getId() {
        return Id;
    }

    public String getCategoria() {
        return Categoria;
    }
    
        public void setId(int Id) {
        this.Id = Id;
    }

    public void setCategoria(String Categoria) {
        this.Categoria = Categoria;
    
    }
}
