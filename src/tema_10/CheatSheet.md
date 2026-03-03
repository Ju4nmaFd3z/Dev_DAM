# 📚 Java Collections - Cheat Sheet

## 🗂️ HashMaps functions

| Método | Descripción |
|---|---|
| `put(key, value)` | Añade o actualiza un elemento |
| `get(key)` | Obtiene el valor de una key |
| `remove(key)` | Elimina un elemento |
| `containsKey(key)` | ¿Existe esa key? → `boolean` |
| `containsValue(value)` | ¿Existe ese valor? → `boolean` |
| `size()` | Número de elementos |
| `isEmpty()` | ¿Está vacío? → `boolean` |
| `clear()` | Elimina todos los elementos |
| `keySet()` | Devuelve todas las keys → `Set` |
| `values()` | Devuelve todos los valores → `Collection` |
| `entrySet()` | Devuelve pares key-valor → `Set<Map.Entry>` |
| `getOrDefault(key, valor)` | Devuelve el valor o uno por defecto si no existe la key |
| `putIfAbsent(key, value)` | Solo añade si la key no existe ya |
| `replace(key, value)` | Reemplaza el valor de una key existente |

## 📋 ArrayList functions

| Método | Descripción |
|---|---|
| `add(value)` | Añade un elemento al final |
| `add(index, value)` | Añade un elemento en una posición concreta |
| `get(index)` | Obtiene el elemento de una posición |
| `set(index, value)` | Reemplaza el elemento de una posición |
| `remove(index)` | Elimina el elemento de una posición |
| `remove(value)` | Elimina la primera ocurrencia de un valor |
| `size()` | Número de elementos |
| `isEmpty()` | ¿Está vacío? → `boolean` |
| `clear()` | Elimina todos los elementos |
| `contains(value)` | ¿Existe ese valor? → `boolean` |
| `indexOf(value)` | Índice de la primera ocurrencia → `int` |
| `lastIndexOf(value)` | Índice de la última ocurrencia → `int` |
| `subList(from, to)` | Devuelve una sublista entre dos índices |
| `sort(Comparator)` | Ordena la lista |
| `toArray()` | Convierte la lista a un array |
| `addAll(collection)` | Añade todos los elementos de otra colección |
| `removeAll(collection)` | Elimina todos los elementos de otra colección |
| `containsAll(collection)` | ¿Contiene todos los elementos de otra colección? → `boolean` |

# 📚 Java Avanzado - Cheat Sheet

## 🔄 compareTo — Orden natural

Implementar `Comparable<T>` para que los objetos sean ordenables con `Collections.sort()`.

| Resultado de `compareTo` | Significado |
|---|---|
| Número **negativo** | `this` va **antes** que `otro` |
| **Cero** | Son iguales en orden |
| Número **positivo** | `this` va **después** que `otro` |

```java
// Ascendente (menor primero)
return Integer.compare(this.x, otro.x);

// Descendente (mayor primero)
return Integer.compare(otro.x, this.x);
```

---

## 🔑 equals y hashCode — Contrato del HashMap

Siempre deben basarse en los **mismos campos** (el identificador único).

```java
@Override
public boolean equals(Object o) {
    if (this == o) return true;
    return o instanceof MiClase m && Objects.equals(id, m.id);
}

@Override
public int hashCode() {
    return Objects.hash(id); // mismo campo que equals
}
```

| Regla del contrato | Por qué |
|---|---|
| Si `equals` → `true`, mismo `hashCode` **obligatorio** | Sin esto el HashMap busca en el cajón equivocado |
| Siempre que sobrescribas uno, sobrescribe el otro | Son inseparables |
| Usa solo el identificador único | Nickname, precio, etc. no deben influir |

---

## 🛠️ Objects — Clase utilitaria

| Método | Para qué sirve |
|---|---|
| `Objects.equals(a, b)` | Compara sin riesgo de `NullPointerException` |
| `Objects.hash(a, b, ...)` | Genera `hashCode` combinando varios campos |
| `Objects.toString(o)` | Convierte a String de forma segura |
| `Objects.requireNonNull(o)` | Lanza excepción si el objeto es `null` |
| `Objects.isNull(o)` | `true` si es `null` |
| `Objects.nonNull(o)` | `true` si NO es `null` |

---

## 📦 Genéricos — Sintaxis clave

| Sintaxis | Significado |
|---|---|
| `Clase<T>` | Clase genérica, `T` puede ser cualquier tipo |
| `<T extends Interfaz>` | `T` debe implementar esa interfaz |
| `<T extends Comparable<T>>` | `T` debe ser ordenable (tiene `compareTo`) |
| `Almacen<Libro>` | Uso concreto: `T` = `Libro` |

```java
// Interfaz genérica
public interface Identificable<ID> {
    ID obtenerId();
}

// Clase genérica con restricción
public class Almacen<T extends Identificable<String>> {
    HashMap<String, T> inventario = new HashMap<>();

    void agregar(T item) {
        inventario.put(item.obtenerId(), item); // funciona porque T tiene obtenerId()
    }
}
```

> Sin `extends` en el genérico, el compilador no sabe qué métodos tiene `T` y da error.

---

## 🗃️ Collections — Métodos de utilidad

| Método | Descripción |
|---|---|
| `Collections.sort(list)` | Ordena usando `compareTo` de los elementos |
| `Collections.sort(list, comparator)` | Ordena usando un `Comparator` externo |
| `Collections.reverse(list)` | Invierte el orden de la lista |
| `Collections.shuffle(list)` | Desordena aleatoriamente |
| `Collections.min(collection)` | Devuelve el elemento menor |
| `Collections.max(collection)` | Devuelve el elemento mayor |
| `Collections.frequency(collection, obj)` | Número de veces que aparece un elemento |
| `Collections.unmodifiableList(list)` | Devuelve una lista de solo lectura |

---

## 🧩 Patrón típico: HashMap con objeto propio como clave

```java
// 1. La clase implementa equals + hashCode por su id
HashMap<Jugador, String> rangos = new HashMap<>();
rangos.put(new Jugador("J001", "Pepe", 500), "Oro");

// 2. Sacar las claves a una lista y ordenar
List<Jugador> lista = new ArrayList<>(rangos.keySet());
Collections.sort(lista); // usa compareTo de Jugador

// 3. Recorrer el mapa por pares
for (Map.Entry<Jugador, String> entry : rangos.entrySet()) {
    System.out.println(entry.getKey().getNickname() + " → " + entry.getValue());
}
```