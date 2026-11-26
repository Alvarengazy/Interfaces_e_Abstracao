 <div align="center">

# 🎓 Java — Interfaces & Abstraction

**A practical Java study exploring abstract classes, interfaces, inheritance, multiple interface implementation, and polymorphism through a vehicle and device-based application.**

![Java](https://img.shields.io/badge/Java-OOP-orange?logo=openjdk)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)
![Level](https://img.shields.io/badge/Level-Beginner%20%2F%20Intermediate-blue)

**· [🇺🇸 English](#-english) · [🇧🇷 Português](#-português) · [🧭 Learning Roadmap](#-learning-roadmap--roteiro-de-estudos) ·**

</div>

---

<details open>
<summary><strong>🇺🇸 English</strong></summary>

### 📖 About

This project explores abstraction and interfaces in Java, focusing on how classes can share structures, define common contracts, and implement different capabilities.

The study covers abstract classes, constructors, inheritance, method overriding, interfaces, multiple interface implementation, and polymorphism.

The practical implementation uses an abstract `Veiculo` class as a common base for `Carro` and `Moto`, while the `Rastreavel` and `Carregavel` interfaces define independent capabilities that can be implemented by different classes.

The project also demonstrates how unrelated classes, such as `Notebook` and `Celular`, can share interfaces without requiring a common superclass.

### 🎯 Topics Covered

**Abstract Classes**
- **abstract:** Declaring classes that cannot be instantiated directly.
- **Abstract Methods:** Defining methods that must be implemented by concrete subclasses.
- **Concrete Methods:** Providing shared behavior inside an abstract class.
- **Constructors:** Initializing inherited attributes through superclass constructors.
- **super():** Calling the constructor of the parent class.
- **Inheritance:** Reusing attributes and behaviors through `extends`.

**Method Overriding**
- **@Override:** Indicating that a subclass provides its own implementation of an inherited method.
- **Method Implementation:** Customizing inherited behavior in different subclasses.
- **Polymorphic Behavior:** Allowing different objects to respond to the same method call according to their implementations.

**Interfaces**
- **interface:** Defining contracts that classes agree to implement.
- **implements:** Establishing a class's implementation of an interface.
- **Public Methods:** Understanding why implemented interface methods must be declared `public`.
- **Multiple Interfaces:** Allowing a class to implement more than one interface.
- **Independent Contracts:** Understanding that interfaces do not require classes to share an inheritance hierarchy.

**Polymorphism with Interfaces**
- **Interface References:** Using an interface as the reference type for different objects.
- **Implementation Selection:** Understanding how Java executes the implementation belonging to the actual object.
- **Flexible Code:** Working with different classes through a common interface.

### 💻 Practical Examples

**Declaring an Abstract Class**

```java
public abstract class Veiculo {
    String modelo;

    abstract void mover();
}
```

The `Veiculo` class defines a common structure for vehicles and requires concrete subclasses to implement the `mover()` method.

**Extending an Abstract Class**

```java
public class Moto extends Veiculo {
    @Override
    void mover() {
        System.out.println("A moto está se movendo!");
    }
}
```

The `Moto` class inherits from `Veiculo` and provides its own implementation of the abstract method.

**Using the Superclass Constructor**

```java
public Moto(String modelo) {
    super(modelo);
}
```

The `super()` call invokes the parent constructor, allowing inherited attributes to be initialized through the superclass.

**Declaring an Interface**

```java
public interface Rastreavel {
    void rastrear();
}
```

The interface defines a contract. Classes implementing it must provide the required method.

**Implementing Multiple Interfaces**

```java
public class Notebook implements Rastreavel, Carregavel {

    @Override
    public void rastrear() {
        System.out.println("Rastreando notebook!");
    }

    @Override
    public void carregar() {
        System.out.println("Carregando notebook!");
    }
}
```

The `Notebook` class implements two independent interfaces, providing the methods required by both contracts.

**Combining Inheritance and Interfaces**

```java
public class Carro extends Veiculo implements Rastreavel {
    // Implementations
}
```

A class can extend an abstract superclass and implement one or more interfaces at the same time.

**Using Different Classes Through an Interface Reference**

```java
Rastreavel primeiro = new Carro("Honda");
primeiro.rastrear();
```

The reference type is `Rastreavel`, while the actual object is a `Carro`.

The same reference type can point to another class implementing `Rastreavel`, such as `Notebook`, without changing the method call.

**Changing the Actual Object**

```java
Rastreavel primeiro = new Notebook();
primeiro.rastrear();
```

The reference remains `Rastreavel`, but Java executes the implementation provided by `Notebook`.

### 🧠 Key Concepts

**Abstraction and Shared Structure**

An abstract class represents a common base for related classes. It can contain attributes, constructors, concrete methods, and abstract methods.

For example, `Moto` and `Carro` share the `Veiculo` structure while providing their own implementations of specific behaviors.

**Abstract Classes vs. Interfaces**

Although both support abstraction, they serve different purposes.

- **Abstract Class:** Provides a shared structure and can contain state, constructors, and implemented behavior.
- **Interface:** Defines a contract or capability that different classes can implement independently.

An abstract class establishes an inheritance relationship, while an interface allows classes to share capabilities without requiring the same superclass.

**Multiple Interface Implementation**

Java allows a class to implement multiple interfaces, enabling it to adopt different contracts simultaneously.

For example, `Notebook` and `Celular` implement both `Rastreavel` and `Carregavel`.

**Inheritance and Implementation**

A class can extend only one direct superclass, but it can implement multiple interfaces.

This allows a class to inherit shared structure while adopting additional capabilities.

**Polymorphism**

Polymorphism allows a reference of a common type, such as `Rastreavel`, to refer to objects from different classes.

When a method is called, Java executes the implementation associated with the actual object.

This makes code more flexible and reduces dependence on specific implementations.

</details>

---

<details open>
<summary><strong>🇧🇷 Português</strong></summary>

### 📖 Sobre

Este projeto explora abstração e interfaces em Java, com foco em como classes podem compartilhar estruturas, estabelecer contratos em comum e implementar diferentes capacidades.

O estudo aborda classes abstratas, construtores, herança, sobrescrita de métodos, interfaces, implementação de múltiplas interfaces e polimorfismo.

A implementação prática utiliza a classe abstrata `Veiculo` como uma estrutura comum para `Carro` e `Moto`, enquanto as interfaces `Rastreavel` e `Carregavel` definem capacidades independentes que podem ser implementadas por diferentes classes.

O projeto também demonstra como classes sem uma relação direta de herança, como `Notebook` e `Celular`, podem compartilhar interfaces.

### 🎯 Conteúdos Estudados

**Classes Abstratas**
- **abstract:** Declaração de classes que não podem ser instanciadas diretamente.
- **Métodos Abstratos:** Definição de métodos que devem ser implementados pelas subclasses concretas.
- **Métodos Concretos:** Implementação de comportamentos compartilhados dentro de uma classe abstrata.
- **Construtores:** Inicialização de atributos herdados por meio dos construtores da classe superior.
- **super():** Chamada ao construtor da classe pai.
- **Herança:** Reutilização de atributos e comportamentos por meio de `extends`.

**Sobrescrita de Métodos**
- **@Override:** Indicação de que uma subclasse fornece sua própria implementação de um método herdado.
- **Implementação de Métodos:** Personalização de comportamentos herdados em diferentes subclasses.
- **Comportamento Polimórfico:** Possibilidade de diferentes objetos responderem à mesma chamada de método conforme suas implementações.

**Interfaces**
- **interface:** Definição de contratos que as classes concordam em implementar.
- **implements:** Estabelecimento da implementação de uma interface por uma classe.
- **Métodos Públicos:** Compreensão de por que métodos implementados de interfaces precisam ser declarados como `public`.
- **Múltiplas Interfaces:** Possibilidade de uma classe implementar mais de uma interface.
- **Contratos Independentes:** Compreensão de que interfaces não exigem uma hierarquia de herança em comum.

**Polimorfismo com Interfaces**
- **Referências de Interface:** Utilização de uma interface como tipo de referência para diferentes objetos.
- **Seleção da Implementação:** Compreensão de como Java executa a implementação pertencente ao objeto real.
- **Código Flexível:** Utilização de diferentes classes por meio de uma interface em comum.

### 💻 Exemplos Práticos

**Declarando uma Classe Abstrata**

```java
public abstract class Veiculo {
    String modelo;

    abstract void mover();
}
```

A classe `Veiculo` define uma estrutura comum para veículos e exige que as subclasses concretas implementem o método `mover()`.

**Herdando de uma Classe Abstrata**

```java
public class Moto extends Veiculo {
    @Override
    void mover() {
        System.out.println("A moto está se movendo!");
    }
}
```

A classe `Moto` herda de `Veiculo` e fornece sua própria implementação do método abstrato.

**Utilizando o Construtor da Superclasse**

```java
public Moto(String modelo) {
    super(modelo);
}
```

A chamada `super()` invoca o construtor da classe pai, permitindo inicializar os atributos herdados por meio da superclasse.

**Declarando uma Interface**

```java
public interface Rastreavel {
    void rastrear();
}
```

A interface estabelece um contrato. As classes que a implementam precisam fornecer o método exigido.

**Implementando Múltiplas Interfaces**

```java
public class Notebook implements Rastreavel, Carregavel {

    @Override
    public void rastrear() {
        System.out.println("Rastreando notebook!");
    }

    @Override
    public void carregar() {
        System.out.println("Carregando notebook!");
    }
}
```

A classe `Notebook` implementa duas interfaces independentes, fornecendo os métodos exigidos pelos dois contratos.

**Combinando Herança e Interfaces**

```java
public class Carro extends Veiculo implements Rastreavel {
    // Implementações
}
```

Uma classe pode herdar de uma superclasse abstrata e implementar uma ou mais interfaces simultaneamente.

**Utilizando Diferentes Classes por Meio de uma Referência de Interface**

```java
Rastreavel primeiro = new Carro("Honda");
primeiro.rastrear();
```

O tipo da referência é `Rastreavel`, enquanto o objeto real é um `Carro`.

O mesmo tipo de referência pode apontar para outra classe que implemente `Rastreavel`, como `Notebook`, sem precisar alterar a chamada do método.

**Alterando o Objeto Real**

```java
Rastreavel primeiro = new Notebook();
primeiro.rastrear();
```

A referência continua sendo `Rastreavel`, mas Java executa a implementação fornecida por `Notebook`.

### 🧠 Conceitos Importantes

**Abstração e Estrutura Compartilhada**

Uma classe abstrata representa uma base comum para classes relacionadas. Ela pode conter atributos, construtores, métodos concretos e métodos abstratos.

Por exemplo, `Moto` e `Carro` compartilham a estrutura de `Veiculo`, mas fornecem suas próprias implementações para comportamentos específicos.

**Classes Abstratas vs. Interfaces**

Embora ambas permitam trabalhar com abstração, possuem finalidades diferentes.

- **Classe Abstrata:** Fornece uma estrutura compartilhada e pode conter estado, construtores e comportamentos implementados.
- **Interface:** Define um contrato ou capacidade que diferentes classes podem implementar independentemente.

Uma classe abstrata estabelece uma relação de herança, enquanto uma interface permite que classes compartilhem capacidades sem exigir a mesma superclasse.

**Implementação de Múltiplas Interfaces**

Java permite que uma classe implemente várias interfaces, possibilitando a adoção de diferentes contratos simultaneamente.

Por exemplo, `Notebook` e `Celular` implementam tanto `Rastreavel` quanto `Carregavel`.

**Herança e Implementação**

Uma classe pode estender apenas uma superclasse diretamente, mas pode implementar múltiplas interfaces.

Isso permite herdar uma estrutura compartilhada e, ao mesmo tempo, adotar capacidades adicionais.

**Polimorfismo**

O polimorfismo permite que uma referência de um tipo em comum, como `Rastreavel`, aponte para objetos de diferentes classes.

Quando um método é chamado, Java executa a implementação associada ao objeto real.

Isso torna o código mais flexível e reduz a dependência de implementações específicas.

</details>

---

## 🛣️ Learning Roadmap / Roteiro de Estudos

### Abstract Classes / Classes Abstratas

- [x] Understand the purpose of abstract classes / Compreender a finalidade das classes abstratas.
- [x] Declare abstract classes and methods / Declarar classes e métodos abstratos.
- [x] Understand concrete and abstract methods / Diferenciar métodos concretos e abstratos.
- [x] Work with constructors in abstract classes / Trabalhar com construtores em classes abstratas.
- [x] Use `super()` to initialize inherited attributes / Utilizar `super()` para inicializar atributos herdados.
- [x] Apply inheritance using `extends` / Aplicar herança com `extends`.
- [x] Override inherited methods / Sobrescrever métodos herdados.

### Interfaces

- [x] Understand the purpose of interfaces / Compreender a finalidade das interfaces.
- [x] Declare interfaces / Declarar interfaces.
- [x] Implement interfaces using `implements` / Implementar interfaces com `implements`.
- [x] Implement required public methods / Implementar os métodos públicos exigidos.
- [x] Implement multiple interfaces in one class / Implementar múltiplas interfaces em uma classe.
- [x] Combine inheritance and interfaces / Combinar herança e interfaces.

### Polymorphism / Polimorfismo

- [x] Understand interface references / Compreender referências de interface.
- [x] Reference different objects through the same interface / Referenciar diferentes objetos pela mesma interface.
- [x] Understand runtime method implementation / Compreender a execução da implementação do objeto real.
- [x] Apply polymorphism through practical examples / Aplicar polimorfismo por meio de exemplos práticos.

### Practical Implementation / Implementação Prática

- [x] Create the abstract `Veiculo` class / Criar a classe abstrata `Veiculo`.
- [x] Implement `Moto` and `Carro` / Implementar `Moto` e `Carro`.
- [x] Create the `Rastreavel` interface / Criar a interface `Rastreavel`.
- [x] Create the `Carregavel` interface / Criar a interface `Carregavel`.
- [x] Implement interfaces in `Notebook` and `Celular` / Implementar interfaces em `Notebook` e `Celular`.
- [x] Integrate the classes in `Main` / Integrar as classes na `Main`.
- [x] Test interface polymorphism / Testar o polimorfismo com interfaces.

---

<div align="center">

## 🚀 Next Steps / Próximos Passos

**English**

Continue developing Java knowledge by exploring Maven, project structure, dependency management, and build automation. Prepare for the development of REST APIs using Spring Boot.

**Português**

Continuar desenvolvendo os conhecimentos em Java explorando Maven, estrutura de projetos, gerenciamento de dependências e automação de compilação. Preparação para o desenvolvimento de APIs REST utilizando Spring Boot.

## 📚 Repository / Repositório

Part of the **Java-Learning-Library**, a collection of practical projects documenting the learning process from Java fundamentals to more advanced concepts.

Parte da **Java-Learning-Library**, uma coleção de projetos práticos que documentam o processo de aprendizagem, desde os fundamentos de Java até conceitos mais avançados.

**Made with ☕, curiosity, and consistency.**

**Feito com ☕, curiosidade e consistência.**

</div>