# Java Ciclabile

## Descrizione del progetto

L'obiettivo del progetto è realizzare una classe che contenga un elenco di numeri interi e permetta di scorrerli in sequenza dal primo all'ultimo elemento.

La classe dovrà gestire internamente l'elenco utilizzando esclusivamente un **array nativo di interi** senza utilizzare `ArrayList` o altre strutture dati simili.

## Funzionalità richieste

La classe dovrà offrire i seguenti metodi:

### `int getElementoSuccessivo()`

Restituisce il prossimo elemento dell'array rispetto all'ultima chiamata effettuata.

- La prima chiamata restituisce il primo elemento.
- La seconda chiamata restituisce il secondo elemento.
- La terza chiamata restituisce il terzo elemento e cosi via.

### `boolean hasAncoraElementi()`

Restituisce `true` se sono ancora presenti elementi da restituire altrimenti restituisce `false`.

## Costruttore

La classe dovrà prevedere un costruttore che accetta come parametro un array di interi (`int[]`) che rappresenta l'elenco degli elementi da gestire internamente.

## Bonus

Prevedere anche:

- Un costruttore senza parametri che permetta di creare un elenco inizialmente vuoto.
- Un metodo `addElemento()` che permetta di aggiungere un nuovo numero intero all'elenco da ciclare.

## Vincoli tecnici

- Utilizzare esclusivamente gli array nativi di Java (`int[]`).
- Non utilizzare `ArrayList` o altre collezioni.
- Non utilizzare iteratori (`Iterator` o simili).

