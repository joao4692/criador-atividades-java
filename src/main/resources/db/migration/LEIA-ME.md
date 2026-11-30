# Migrations (Flyway)

Cada mudança no banco é um arquivo `.sql` nesta pasta. O Flyway aplica os arquivos
sozinho quando a aplicação sobe, e o Hibernate só confere (`ddl-auto: validate`).

## Nome do arquivo

```
V<ano>_<mês>_<dia>_<hora><minuto>__<o_que_faz>.sql
```

Exemplo: `V2026_12_01_1430__cria_tabela_usuarios.sql`

- Use a data e a hora em que você CRIOU o arquivo. Assim duas pessoas nunca usam o
  mesmo número, mesmo trabalhando ao mesmo tempo.
- Dois sublinhados (`__`) entre a versão e a descrição.
- Descrição em minúsculas, com `_` no lugar de espaço.

## Regras

- Nunca edite uma migration que já entrou na develop: crie uma nova que corrige.
- Uma migration por card, com o nome do card na descrição do PR.
- Esta pasta é área sensível: todo PR que mexe aqui é revisado pelo líder.
