QUESTION 1: Multithreaded Bank Account System
==============================================

Console program
---------------
The program asks for the account holder's name and opening balance in MWK.
Depositor extends Thread and makes five MWK 100,000 deposits. Withdrawer
implements Runnable and makes five MWK 80,000 withdrawals. Both transactions
use a short delay, and their priorities differ.

The synchronized account methods protect the shared balance. A withdrawal
above MWK 500,000 throws InsufficientFundsException. If the balance is
temporarily too low, the withdrawer waits; a deposit wakes waiting threads
using notifyAll(). The main thread joins both transaction threads before
displaying the final balance.

Compile and run from the project directory:

    javac -d out src\*.java
    java -cp out Main

Applet (JDK 8)
--------------
BankApplet reads accountHolder and bankName parameters in init() and displays
them in paint(). Edit the sample values in applet\BankApplet.html as needed.
Modern Java versions and browsers no longer support applets; use JDK 8 and
appletviewer for this section.

Compile the applet class into the directory referenced by the HTML:

    javac -d src src\BankApplet.java
    appletviewer applet\BankApplet.html
