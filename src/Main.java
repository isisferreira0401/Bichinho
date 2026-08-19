//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    BichinhoVirtual pet = new BichinhoVirtual("caramelo", 20, 34);
    IO.println("Nome: " + pet.getNome());
    IO.println("Fome: " + pet.getFome());
    IO.println("Energia: " + pet.getEnergia());
    IO.println("Humor: " + pet.getHumor());
}
