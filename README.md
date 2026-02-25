Relacinamentos 
* Um cliente pode fazer vários agendamentos --> 1:N.
* Um serviço pode ser agendado em vários agendamentos --> 1:N.
* Um agendamentos esta ligado a 1 cliente e 1 serviço.


<h3>Diagrama UML (Classes + Relacionamentos)</h3>
<img width="900" height="326" alt="image" src="https://github.com/user-attachments/assets/0812edbc-e178-4a3b-a924-34027556cf23" />
<h5>Visão Geral do Desafio</h5>
O desafio consiste em desenvolver sistema de agendamento com 3 entidades principais (Cliente, Serviço, Agendamento) e seus devidos relacionamentos.
A proposta é conduzir você desde a modelagem conceitual(UML), passando pela construção deas camadas da aplicação, até a entrega de uma API RESTfull robusta e bem estrutura.
<hr></hr>
<h3>Racíonio do Desenvolvimento</h3>
<h5>1.Modelagem Conceital(Pensamento de Sistema)</h5>
Antes de escrever código, precisamos entender o domínio. Quem são os atores? Quais são as entidades envolvidas? Quais ações elas executam?
* Pensamos "um cliente agenda um serviço em uma data e hora específica".
* Isso nos leva a pensar em entidades reais que serão transformadas em tabelas e depois em classes java.
Resultado: definimos as classes Clientes, Serviço e agendamento, com seus relacionamentos (1:N).
<hr>
