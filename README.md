# Laboratorio Vetores

## Como rodar o programa

### Pelo terminal

Na pasta do projeto:

```bash
javac LaboratorioVetores.java
java LaboratorioVetores
```

### No Eclipse

1. Abra `LaboratorioVetores.java`.
2. Clique com o botão direito no arquivo → **Run As → Java Application**.
3. Use o **Console** para escolher as opções do menu.

---

## Como usar o JUnit (testes)

O JUnit **não vem dentro do JDK**. No Eclipse você não “instala” um programa à parte: você **adiciona a biblioteca JUnit ao projeto**.

### Instalar / configurar JUnit no Eclipse

1. Clique com o **botão direito no projeto** (na árvore à esquerda) → **Properties** (ou **Propriedades**).
2. Vá em **Java Build Path**.
3. Aba **Libraries** → selecione **Classpath** (ou o classpath do módulo) → **Add Library…**.
4. Escolha **JUnit** → **Next**.
5. Selecione **JUnit 5** → **Finish** → **Apply and Close**.

Pronto: o Eclipse passa a ter o JUnit no classpath desse projeto.

### Rodar os testes

1. Abra `LaboratorioVetoresTest.java`.
2. Clique com o botão direito no arquivo → **Run As → JUnit Test**.

A aba **JUnit** mostra se os testes passaram ou falharam.
