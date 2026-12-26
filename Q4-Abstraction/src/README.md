
Notification n = new Notification("0241234567", "Hello");
java: Notification is abstract; cannot be instantiated

Java can't create an object from an abstract class, so you create a subclass such as SmsNotification instead.

Notification is an abstract class because all channels share fields, a constructor and send(). Schedulable is an interface because it's an extra ability that only SMS and email have, not push.