public class BichinhoVirtual {
    private String nome;
    private int fome;
    private int energia;


    public BichinhoVirtual(String nome, int fome, int energia, String humor) {
        this.nome = nome;
        this.fome = fome;
        this.energia = energia;
        this.humor = humor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getFome() {
        return fome;
    }

    public void setFome(int fome) {
        this.fome = fome;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public String gethumor() {
        return humor;
    }

    public void setHumor(String humor) {
        this.humor = humor;
    }

    private String humor;

    public BichinhoVirtual(String nome, int fome, int energia) {
        nome = nome;
        fome = fome;
        energia = energia;
    }
    public String getHumor() {
        int media = (energia + (100 - fome)) / 2;

        if (media >= 70) {
            return "Feliz";
        } else if (media >= 40) {
            return "Normal";
        } else {
            return "Triste";
        }
    }

}
