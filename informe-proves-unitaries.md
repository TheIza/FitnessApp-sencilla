# Informe de pruebas unitarias


## Actividad 1. Pruebas existentes

| Método | Entradas (kg, cm) | Resultado esperado | Tipo | Resultado inicial |
| --- | --- | --- | --- | --- |
| testCalcularIMC_ValorsStandard | 70, 170 | 24.22 | Normal | Pasa |
| testCalcularIMC_AlçadaBaixa | 70, 100 | 70.0 | Normal | Pasa |
| testCalcularIMC_AlçadaAlta | 70, 250 | 11.2 | Normal | Pasa |
| testCalcularIMC_PesVariat | 60, 170; 85, 180 | 20.76; 26.23 | Normal | Pasa |
| testCalcularIMC_PesZero | 0, 170 | 0.0 | Límite | Pasa |
| testCalcularIMC_AlçadaZeroOInvalida | 70, 0; 70, -170 | 0.0 en ambos casos | Inválido | Falla |
| testCalcularIMC_PesNegatiu | -70, 170 | 0.0 | Inválido | Falla |

**¿Por qué hay siete métodos, pero más combinaciones de entrada?**

Los metodos son bloques de codigo que estan compuestos de posibles casos, en un metodo puedes tener por ejemplo un codigo que busque comprobar que pasaria si la altura es 0 y otro que compruebe con -23, por eso hay mas combinaciones que metodos.

**¿Para qué sirve el tercer parámetro de assertEquals?**

El assertEquals se utiliza para comparar el resultado que esperas con el que calcula el programa. El tercer parámetro es el margen de diferencia que "aceptas" en la comparacion entre tu valor esperado y el valor que da el programa. Por ejemplo, si el resultado esperado es 24.22 y ponemos un margen de 0.01, el assertEquals marca como correcto un valor de 24.23 y 24.21.

**¿Por qué no hace falta emulador?**

Porque los test son pruebas para que el programador pueda determinar si sus funciones o metodos del programa funcionan como esperaba, no es algo que necesites ejecutar como app. Es simplemente un codigo que ayuda al programador para perfecionar su codigo. Estos test solo hacen calculos con numeros y no utilizan funciones de android.

![Resultado inicial](https://github.com/user-attachments/assets/7f370bb0-bc1a-473f-b072-1cc6fe414151)

## Actividad 2. Pruebas nuevas

| Caso | Peso | Altura | Resultado esperado | Resultado |
| --- | --- | --- | --- | --- |
| Ejemplo guiado | 80.0 | 200 | 20.0 | Pasa |
| U01 | 72.5 | 175 | 23.67 | Pasa |
| U02 | 65.0 | 173 | 21.72 | Pasa |
| U03 | 1.0 | 1 | 10000.0 | Pasa |
| U04 | 0.0 | 0 | 0.0 | Pasa |
| U05 | -0.01 | 180 | 0.0 | Pasa |

## Actividad 3. Regresión

Se ha cambiado temporalmente el redondeo por `return round(imc)` y después se ha restaurado la fórmula correcta.

| Método | Esperado | Con el error | Después de restaurar |
| --- | --- | --- | --- |
| testCalcularIMC_ValorsStandard | 24.22 | 24.0 | Pasa: 24.22 |
| calcularIMC_pesDecimal_retorna2367 | 23.67 | 24.0 | Pasa: 23.67 |

Algunas pruebas siguen pasando porque su resultado ya es entero. Las entradas inválidas también siguen devolviendo cero antes de llegar al redondeo.

![Pruebas con el error de redondeo](https://github.com/user-attachments/assets/e4eb260d-c9f1-4d0f-b893-d8fd7effa332)

## Actividad 4. Red–Green

| Peso, con altura de 170 cm | Antes de corregir | Después de corregir |
| --- | --- | --- |
| Double.NaN | Falla: devuelve NaN | Pasa: devuelve 0.0 |
| Double.POSITIVE_INFINITY | Falla: devuelve Infinity | Pasa: devuelve 0.0 |

Primero fallan las dos pruebas. Después se añade `!pes.isFinite()` a la validación y pasan las 15 pruebas.

Comprobar solo `pes < 0` no sirve para estos casos porque ni NaN ni el infinito positivo son menores que cero.

![Pruebas de NaN e infinito antes de corregir](https://github.com/user-attachments/assets/df3fb9d8-1813-49fb-8a06-ca30d01f63fb)

## Resultados

| Ejecución | Total | Correctas | Fallidas |
| --- | --- | --- | --- |
| Inicial | 7 | 5 | 2 |
| Con las pruebas nuevas | 13 | 13 | 0 |
| Con el error de redondeo | 13 | 8 | 5 |
| Después de restaurar | 13 | 13 | 0 |
| NaN e infinito antes de corregir | 15 | 13 | 2 |
| IMC final | 15 | 15 | 0 |
| Todo el módulo, con ExampleUnitTest | 16 | 16 | 0 |

El código final conserva la validación de valores no finitos y no contiene el error temporal de redondeo.

![Resultado final](https://github.com/user-attachments/assets/320d257d-d0e4-43b7-8655-4a366dbfd39d)
