package com.community.wishlist.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@Entity
public class Wishlist {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    // Explicação: A coluna customer_id é criada na tabela wishlist
    // o customer deve estar cadastrado previamente, ou seja, nesse caso o customer informado não é cadastrado no momento do post de wishlist
    // diferente de cada produto, que é criado a cada post de wishlist
    // Embora na documentação do swagger é previsto o fornecimento dos dados de customer, basta apenas o UUID, já que ele está previamente
    // cadastrado
    // um consumidor pode ter apenas uma lista de desejos e vice-versa
    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;


    // Explicação: a coluna wishlist_id será criada na tabela de produtos
    // cada produto informado no post é persistida na tabela de produtos já com a coluna wishlist_id relacionada
    // ou seja, não precisa fornecer o UUID do produto pq ele gera.
    //uma lista de desejos pode ter vários produtos
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "wishlist_id")
    Set<Product> products = new LinkedHashSet<>();


    /**
     * Exemplo de post de wishlist. Perceba que não se preenche nada de wishlist, já que ele gera o UUID.
     * Se preenche o UUID de customer, já que ele deve estar previamente cadastrado. Por isso também os campos name, email e password não
     * precisam ser informados como está abaixo.
     * Já em produtos, como eles serão cadastrados no momento do post de wishlist, não precisa preencher o UUID de cada produto.
     *
     * {
     *   "customer": {
     *     "id": "d17d1829-390f-4e97-ba5a-fcafe75d552c",
     *     "name": "Nicole Raposo",
     *     "email": "nicoleraposo@gmail.com",
     *     "password": "senha@123"
     *   },
     *   "products": [
     *     {
     *       "price": 457,
     *       "brand": "Teste 14",
     *       "title": "Teste 15"
     *     },
     *     {
     *       "price": 556,
     *       "brand": "Teste 16",
     *       "title": "Teste 17"
     *     },
     *     {
     *       "price": 100,
     *       "brand": "Teste 18",
     *       "title": "Teste 19"
     *     }
     *   ]
     * }
     */



}
