# ATM Low-Level Design

## Class Diagram

```mermaid
classDiagram
    class Main {
        +main(String[] args)
    }

    class AtmMachine {
        -AtmState atmState
        -int atmFund
        +AtmMachine(int atmFund)
        +getAtmFund() int
        +setAtmFund(int amount)
        +setAtmState(AtmState)
        +insertCard()
        +enterPin(String pin)
        +selectOperation(Operations)
        +withdrawCash(int amount)
        +checkBalance()
        +exit()
        +pinGeneration()
    }

    class AtmState {
        <<abstract>>
        +insertCard(AtmMachine)
        +enterPin(AtmMachine, String)
        +selectOperation(AtmMachine, Operations)
        +withdrawCash(AtmMachine, int)
        +checkBalance(AtmMachine)
        +cancel(AtmMachine)
        +pinGeneration(AtmMachine)
    }

    class InsertCardState
    class EnterPinState
    class SelectOperationState
    class CheckBalanceState
    class WithdrawCashState
    class CancelState

    class Operations {
        <<enumeration>>
        CHECKBALANCE
        WITHDRAWCASH
        CANCEL
    }

    Main --> AtmMachine : creates and invokes
    AtmMachine --> AtmState : current state
    AtmMachine --> Operations : selects
    AtmState <|-- InsertCardState
    AtmState <|-- EnterPinState
    AtmState <|-- SelectOperationState
    AtmState <|-- CheckBalanceState
    AtmState <|-- WithdrawCashState
    AtmState <|-- CancelState
    InsertCardState ..> EnterPinState : transition
    EnterPinState ..> SelectOperationState : transition
    SelectOperationState ..> CheckBalanceState : CHECKBALANCE
    SelectOperationState ..> WithdrawCashState : WITHDRAWCASH
    SelectOperationState ..> CancelState : CANCEL
    CheckBalanceState ..> SelectOperationState : transition
    WithdrawCashState ..> SelectOperationState : transition
    CancelState ..> InsertCardState : reset
```

## State Transition Diagram

```mermaid
stateDiagram-v2
    [*] --> InsertCard

    InsertCard --> EnterPin : insertCard()
    EnterPin --> SelectOperation : enterPin()

    SelectOperation --> CheckBalance : CHECKBALANCE
    SelectOperation --> WithdrawCash : WITHDRAWCASH
    SelectOperation --> Cancel : CANCEL

    CheckBalance --> SelectOperation : checkBalance()
    WithdrawCash --> SelectOperation : withdrawCash()
    Cancel --> InsertCard : cancel()

    state CheckBalance {
        [*] --> CheckBalanceComplete
    }

    state WithdrawCash {
        [*] --> ValidateFund
        ValidateFund --> AmountDispensed : amount <= atmFund
        ValidateFund --> InsufficientCash : amount > atmFund
        AmountDispensed --> [*]
        InsufficientCash --> [*]
    }
```
