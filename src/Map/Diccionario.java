package Map;

import java.util.Iterator;

import Position.Position;
import PositionList.InvalidPositionException;
import PositionList.ListaDoblementeEnlazada;

public class Diccionario<K,V> implements Dictionary<K,V> {
	
	protected ListaDoblementeEnlazada<Entry<K,V>> lista;
	
	public Diccionario() {
		lista = new ListaDoblementeEnlazada<Entry<K,V>>();
	}
	@Override
	public int size() {
		return lista.size();
	}

	@Override
	public boolean isEmpty() {
		return lista.isEmpty();
	}

	@Override
	public Entry<K, V> find(K key) throws InvalidKeyException {
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		Entry<K,V> retorno = null;
		Iterator<Entry<K,V>> ite = lista.iterator();
		while(retorno==null&&ite.hasNext()) {
			Entry<K,V> actual = ite.next();
			if(key==actual.getKey()) {
				retorno = actual;
			}
		}
		return retorno;
	}

	@Override
	public Iterable<Entry<K, V>> findAll(K key) throws InvalidKeyException {
		ListaDoblementeEnlazada<Entry<K,V>> todos = new ListaDoblementeEnlazada<Entry<K,V>>();
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		for(Entry<K,V> actual : lista) {
			if(key==actual.getKey()) {
				todos.addLast(actual);
			}
		}
		return todos;
	}

	@Override
	public Entry<K, V> insert(K key, V value) throws InvalidKeyException {
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		Entrada<K,V> nueva = new Entrada<K,V>(key, value);
		lista.addLast(nueva);
		return nueva;
	}

	@Override
	public Entry<K, V> remove(Entry<K, V> entrada) throws InvalidEntryException {
		Entry<K,V> retorno = null;
		Iterator<Position<Entry<K,V>>> ite = lista.positions().iterator();
		while(ite.hasNext()&&retorno==null) {
			Position<Entry<K,V>> actual = ite.next();
			if(actual.element()==entrada) {
				retorno=actual.element();
				try {
					lista.remove(actual);
				} catch (InvalidPositionException e) {
					e.printStackTrace();
				}
			}
		}
		return retorno;
	}

	@Override
	public Iterable<Entry<K, V>> entries() {
		return lista;
	}

}
