import org.w3c.dom.ls.LSOutput;

class pokemon{  // parent class
    int attack;
    String name;
    int power;
    String type;
    pokemon(String type , int attack){
        this.type = type;
        this.attack = attack;
    }
    pokemon(){}
    void print(){
        System.out.println(type+" "+attack);
    }
    }
class legendarypokemon extends pokemon{ // child class
    String ability;

}

public class inheritance {
    public static void main(String[] args) {
        pokemon p = new pokemon("water" , 100);
           legendarypokemon Pikachu = new legendarypokemon();
           Pikachu.ability = "elctric current deta hai sala ";
        System.out.println(Pikachu.ability);
        p.print();
    }
}
