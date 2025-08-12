package Map;

import java.util.Iterator;

import Position.Position;
import PositionList.InvalidPositionException;
import PositionList.ListaDoblementeEnlazada;

public class Mapeo<K, V> implements Map<K,V> {

	protected ListaDoblementeEnlazada<Entry<K,V>> lista;
	
	public Mapeo() {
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
	public V get(K key) throws InvalidKeyException {
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		Iterator<Entry<K,V>> ite = lista.iterator();
		V valor =null;
		while(valor==null&&ite.hasNext()) {
			Entry<K,V> actual = ite.next();
			if(key==actual.getKey()) {
				valor=actual.getValue();		
			}
		}
		return valor;
	}

	@Override
	public V put(K key, V value) throws InvalidKeyException {
		V resultado = null;
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		Iterator<Position<Entry<K,V>>> ite = lista.positions().iterator();
		while(ite.hasNext()&&resultado==null) {
			Position<Entry<K,V>> actual = ite.next();
			if(key==actual.element().getKey()) {
				resultado = actual.element().getValue();
				try {
					lista.remove(actual);
				} catch (InvalidPositionException e) {
					e.printStackTrace();
				}
				Entrada<K,V> nueva = new Entrada<K,V>(key,value);
				lista.addLast(nueva);
			}
		}
		if(resultado==null) {
			Entrada<K,V> nueva = new Entrada<K,V>(key,value);
			lista.addLast(nueva);
		}
		return resultado;
	}

	@Override
	public V remove(K key) throws InvalidKeyException {
		V resultado = null;
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		Iterator<Position<Entry<K,V>>> ite = lista.positions().iterator();
		while(ite.hasNext()&&resultado==null) {
			Position<Entry<K,V>> actual = ite.next();
			if(key==actual.element().getKey()) {
				resultado = actual.element().getValue();
				try {
					lista.remove(actual);
				} catch (InvalidPositionException e) {
					e.printStackTrace();
				}
			}
		}
		return resultado;
	}

	@Override
	public Iterable<K> keys() {
		ListaDoblementeEnlazada<K> llaves = new ListaDoblementeEnlazada<K>();
		for(Entry<K,V> actual : lista) {
			llaves.addLast(actual.getKey());
		}
		return llaves;
	}

	@Override
	public Iterable<V> values() {
		ListaDoblementeEnlazada<V> valores = new ListaDoblementeEnlazada<V>();
		for(Entry<K,V> actual : lista) {
			valores.addLast(actual.getValue());
		}
		return valores;
	}

	@Override
	public Iterable<Entry<K, V>> entries() {
		return lista;
	}
}
