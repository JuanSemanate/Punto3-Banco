# Punto 3 — Banco (MVC, interactivo, Maven)
- Herencia: `Cuenta` (abstracta) → `Ahorros`, `Corriente` (con sobregiro).
- Polimorfismo: `consignar`, `retirar`, `imprimirDatos`.
- Sobrecarga: `consignar(double)`, `consignar(double,String)`, `retirar(double)`, `retirar(double,String)`.
- MVC en español con `VistaConsola` y `ControladorBanco`.
- Tests unitarios e integración (JUnit 5).
