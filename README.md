MY SHELFIE

Implementazione:
1) Regole Complete
2) TUI
3) GUI
4) RMI
5) Socket
6) 1 FA (Chat)

Voto massimo: 27

Istruzioni per l'avvio:
1. Posizionarsi nella directory del file jar
2. Digitare "java -jar nomefile.jar"
3. Digitare 0 per avviare il Server, 1 per avviare il Client in modalità CLI, 2 per avviare il Client in modalità GUI



All'inizio viene chiesto l'indirizzo IP del server, sia per l'applicazione Client che Server

Lato client una volta avviato va scelta la modalità di connessione a internet (RMI o Socket), successivamente si inserisce l'indirizzo IP.

Il programma rimane in attesa del comando '-j', ovvero la richiesta esplicita di connesione al Server.

Viene poi chiesto il nickname da usare in gioco (in caso di primo giocatore viene chiesto il numero di giocatori che possono partecipare alla partita).

Una volta iniziato il gioco viene mostrata una porzione ridotta di comandi (i più utilizzzati), solo tramite il comando '-h' vengono illustrati tutti i comandi completi

NOTA BENE: seguire con precisione la sintassi dei comandi.

Nel caso di -p (ovvero pick tiles) il campo direzione accetta solo le 4 direzioni cardinali (N, S, E, W)
