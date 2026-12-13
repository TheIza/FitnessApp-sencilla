# Informe de proves unitàries

Projecte: FitnessApp

Repositori: https://github.com/TheIza/FitnessApp-sencilla

Branca: [practica-tests-unitaris](https://github.com/TheIza/FitnessApp-sencilla/tree/practica-tests-unitaris)

## Activitat 1. Proves existents

Les set proves originals s'han incorporat des de FitnessAppClase, adaptant el paquet a FitnessApp. S'han executat abans de modificar la calculadora.

| Mètode existent | Entrades (kg, cm) | Resultat esperat | Tipus | Resultat inicial |
| --- | --- | --- | --- | --- |
| testCalcularIMC_ValorsStandard | 70, 170 | 24.22 | Normal | Passa |
| testCalcularIMC_AlçadaBaixa | 70, 100 | 70.0 | Normal | Passa |
| testCalcularIMC_AlçadaAlta | 70, 250 | 11.2 | Normal | Passa |
| testCalcularIMC_PesVariat | 60, 170; 85, 180 | 20.76; 26.23 | Normal | Passa |
| testCalcularIMC_PesZero | 0, 170 | 0.0 | Límit | Passa |
| testCalcularIMC_AlçadaZeroOInvalida | 70, 0; 70, -170 | 0.0 en tots dos | Invàlid | Falla |
| testCalcularIMC_PesNegatiu | -70, 170 | 0.0 | Invàlid | Falla |

Resultat inicial: 7 proves executades, 5 correctes i 2 fallides.

Missatges inicials:

- Alçada zero: `expected:<0.0> but was:<Infinity>`.
- Pes negatiu: `expected:<0.0> but was:<-24.22>`.

La prova d'alçada s'atura a la primera comprovació fallida. Després s'ha afegit la validació d'alçada menor o igual a zero i de pes negatiu que apareix a l'enunciat.

Hi ha set mètodes però nou combinacions perquè els mètodes de pes variat i d'alçada invàlida comproven dos casos cadascun.

El tercer paràmetre d'assertEquals és la tolerància: la diferència màxima acceptada entre el resultat esperat i el real.

No cal un emulador perquè aquestes proves executen una funció Kotlin a la JVM de l'ordinador, sense utilitzar components d'Android.

<img width="1556" height="737" alt="image" src="https://github.com/user-attachments/assets/7f370bb0-bc1a-473f-b072-1cc6fe414151" />


## Activitat 2. Ampliació

Els resultats esperats s'han calculat amb `pes / (alçada en metres)²`, independentment de la funció provada, i s'han arrodonit a dos decimals.

| Cas | Pes | Alçada | Càlcul | Esperat | Resultat |
| --- | --- | --- | --- | --- | --- |
| Guiat | 80.0 | 200 | 80 / 2² | 20.0 | Passa |
| U01 | 72.5 | 175 | 72.5 / 1.75² | 23.67 | Passa |
| U02 | 65.0 | 173 | 65 / 1.73² | 21.72 | Passa |
| U03 | 1.0 | 1 | 1 / 0.01² | 10000.0 | Passa |
| U04 | 0.0 | 0 | Entrada invàlida: s'aplica la validació | 0.0 | Passa |
| U05 | -0.01 | 180 | Pes negatiu: s'aplica la validació | 0.0 | Passa |

Cada mètode nou prepara les dades, crida la funció i comprova el resultat, seguint AAA. La tolerància és 0.000001.

Resultat: 13 proves executades, 13 correctes i 0 fallides.

## Activitat 3. Regressió

Abans d'introduir el defecte s'ha conservat una còpia del fitxer correcte. Temporalment s'ha substituït `return round(imc * 100) / 100.0` per `return round(imc)`.

Amb el defecte: 13 proves executades, 8 correctes i 5 fallides.

| Mètode | Esperat | Obtingut amb el defecte | Després de restaurar |
| --- | --- | --- | --- |
| testCalcularIMC_ValorsStandard | 24.22 | 24.0 | Passa, 24.22 |
| calcularIMC_pesDecimal_retorna2367 | 23.67 | 24.0 | Passa, 23.67 |

Algunes proves continuen passant perquè el resultat ja és enter, com 20.0 o 10000.0. Les entrades invàlides també retornen zero abans d'arribar al arrodoniment.

Després de restaurar la fórmula: 13 proves executades, 13 correctes i 0 fallides. El defecte temporal no es conserva al codi final.

<img width="1558" height="452" alt="image" src="https://github.com/user-attachments/assets/e4eb260d-c9f1-4d0f-b893-d8fd7effa332" />


## Activitat 4. Valors no finits

S'han afegit dues proves independents amb alçada de 170 cm i resultat esperat 0.0.

| Pes | Abans de corregir | Després de corregir |
| --- | --- | --- |
| Double.NaN | Falla: retorna NaN | Passa: retorna 0.0 |
| Double.POSITIVE_INFINITY | Falla: retorna Infinity | Passa: retorna 0.0 |

Red: 15 proves executades, 13 correctes i 2 fallides.

Green: s'ha afegit `!pes.isFinite()` a la validació inicial. Les 15 proves del càlcul passen.

Refactor: s'ha mantingut la funció simple, amb una única validació inicial i la fórmula original.

Comprovar només `pes < 0` no és suficient: NaN no és menor que zero i l'infinit positiu tampoc. isFinite rebutja aquests valors.

<img width="1563" height="646" alt="image" src="https://github.com/user-attachments/assets/df3fb9d8-1813-49fb-8a06-ca30d01f63fb" />


## Resultat final

| Execució | Executades | Correctes | Fallides |
| --- | --- | --- | --- |
| Inicial | 7 | 5 | 2 |
| Ampliació | 13 | 13 | 0 |
| Defecte de arrodoniment | 13 | 8 | 5 |
| Fórmula restaurada | 13 | 13 | 0 |
| Valors no finits abans de corregir | 15 | 13 | 2 |
| IMC final | 15 | 15 | 0 |
| Tot el mòdul, incloent ExampleUnitTest | 16 | 16 | 0 |

Execució des del terminal:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

<img width="732" height="452" alt="image" src="https://github.com/user-attachments/assets/320d257d-d0e4-43b7-8655-4a366dbfd39d" />


Limitació: aquestes proves només comproven la calculadora de l'IMC. No comproven les pantalles, el registre de pes ni la connexió amb l'API.
