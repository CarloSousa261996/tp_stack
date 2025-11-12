//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    /**
    List<Integer> lista = new ArrayList<>();
    lista.add(16);  //0
    lista.add(300);  //1
    lista.add(-1);   //2

    for (int i=0;i<lista.size();i++) {
        System.out.println(lista.get(i));
    }

    /**
    HashSet<String> name = new HashSet<>();
    name.add("Miguelito");
    name.add("João");
    name.add("Maria");
    name.add("Mariana");
    name.add("Luís");

    for (String na : name) {
        System.out.println(na);
    }**/

    Map<Integer,String> livros = new HashMap<>();
    livros.put(-1,"Z");
    livros.put(1,"A");
    livros.put(2,"B");
    livros.put(3,"C");
/**
    for (Integer key : livros.keySet()) {
        System.out.println(livros.get(key));
    }
 **/

   Stack<String> names  = new Stack<>(20);

   System.out.println(names.size());
    names.push("Carlos");

    names.push("Albano");

    names.push("Soares");

   names.push("Sousa");
   System.out.println(names.size());

   names.push("Adolfo");
   System.out.println(names.size());

   names.push("Gomes");
   System.out.println(names.size());

   System.out.println(names.peek());

   System.out.println("Remove :"+ names.pop());

    System.out.println("Devolve o top:   "+names.peek());

    System.out.println(names.size());

    System.out.println("Está vazio? "+ names.isEmpty());
    names.clear();
    System.out.println("Está vazio? "+ names.isEmpty());

    System.out.println(names.size());
    System.out.println(names.peek());


}

