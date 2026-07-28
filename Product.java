public class Product {
    private Long id;
    private String name;
    private double price;
    private int quantity;

    // Construtor
    public Product(Long id, String name, double price, int quantity) {
        if (price < 0) {
            throw new IllegalArgumentException("O preço não pode ser negativo.");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("A quantidade inicial não pode ser negativa.");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Getters e Setters 
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    // --- Regras de Negócio do Estoque ---

    // Adiciona estoque
    public void addStock(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        }
    }

    // Remove estoque considerando a regra de validação
    public boolean removeStock(int amount) {
        if (amount <= 0) {
            return false;
        }
        
        if (amount <= this.quantity) {
            this.quantity -= amount;
            return true; // Remoção realizada com sucesso
        } else {
            return false; // Quantidade indisponível (aciona o alerta na interface)
        }
    }
}