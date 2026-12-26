Vehicle
├── Trotro
├── Taxi
└── IntercityBus
└── VipBus

java: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
overridden method is final

Explanation
getRegistrationNumber() is declared final in Vehicle, so no subclass can override it.