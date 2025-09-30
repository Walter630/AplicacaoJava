public class Personagens {
  public static void main(String[] args) {
    System.out.println("Classe Personagens carregada com sucesso!");
    private int vida;
    public dano(int dano) {
        this.vida = Math.max(0, this.vida - dano);
    }
    public boolean estaVivo() {
          return this.vida > 0;
    }
      System.out.println("Personagem criado com vida: " + vida);
    }

  public class Guerreiro extends Personagem {
    public Guerreiro(String nome, int vida) {
        super(nome, vida);
        System.out.println("Guerreiro criado com vida: " + vida);
    }
    public int AtaqueEspecial() {
        return (int)(Math.random() * 11) + 10; // Dano entre 10 e 20 
    }
  }
}
