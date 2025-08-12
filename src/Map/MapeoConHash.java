package Map;

import java.util.Iterator;

import Position.Position;
import PositionList.InvalidPositionException;
import PositionList.ListaDoblementeEnlazada;
import PositionList.PositionList;

public class MapeoConHash<K,V> implements Map<K,V>{
	
	protected int cubetas;
	protected int cant;
	protected PositionList<Entry<K,V>>[] mapeo;
	protected static double factorCarga = 0.5;
	
	public MapeoConHash() {
		cubetas=11;
		cant=0;
		mapeo = new ListaDoblementeEnlazada[cubetas];
		for(int i=0;i<cubetas;i++) {
			mapeo[i]= new ListaDoblementeEnlazada<Entry<K,V>>();
		}	
	}
	
	private int hash(K key) {
		return (key.hashCode()%cubetas);
	}
	
	@Override
	public int size() {
		return cant;
	}

	@Override
	public boolean isEmpty() {
		return cant==0;
	}

	@Override
	public V get(K key) throws InvalidKeyException {
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		int cubeta = hash(key);
		Iterator<Entry<K,V>> ite = mapeo[cubeta].iterator();
		V resultado = null;
		while(ite.hasNext()&& resultado==null) {
			Entry<K,V> actual = ite.next();
			if(key==actual.getKey()) {
				resultado=actual.getValue();
			}
		}
		return resultado;
	}

	@Override
	public V put(K key, V value) throws InvalidKeyException {
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		V valor = null;
		int cubeta = hash(key);
		Iterator<Position<Entry<K,V>>> ite = mapeo[cubeta].positions().iterator();
		while(ite.hasNext()&&valor==null) {
			Position<Entry<K,V>> actual = ite.next();
			if(key==actual.element().getKey()) {
				valor=actual.element().getValue();
				try {
					mapeo[cubeta].remove(actual);
				} catch (InvalidPositionException e) {
					e.printStackTrace();
				}
				mapeo[cubeta].addLast(new Entrada<K,V>(key, value));
			}
		}
		if(valor==null) {
			if(((double)cant/cubetas)>factorCarga) {
				rehash();
			}
			mapeo[cubeta].addLast(new Entrada<K,V>(key, value));
			cant++;
		}
		return valor;
	}
	
	private void rehash() {
		cubetas = nextPrimo();
		Iterable<Entry<K, V>> aux = entries();
		mapeo = new ListaDoblementeEnlazada[cubetas];
		for(int i = 0; i < cubetas; i++) {
			mapeo[i] = new ListaDoblementeEnlazada<Entry<K,V>>();
		}
		cant = 0;
		try {
			for(Entry<K,V> entry : aux) {
				put(entry.getKey(), entry.getValue());
			} 
		} catch (InvalidKeyException e) {}
	}
	
	private int nextPrimo() {
		int aux = cubetas;
		for(int i = ((cubetas * 2) + 1); aux == cubetas; i++) {
			if(esPrimo(i)) {
				cubetas = i;
			}
		}
		return cubetas;
	}
	
	private boolean esPrimo(int num) {
	    boolean primo = true;
	    if (num<2) {
	        primo = false;
	    } else {
	        for (int i=2; i*i <= num && primo;i++) {
	            if (num % i == 0) {
	                primo = false;
	            }
	        }
	    }
	    return primo;
	}

	@Override
	public V remove(K key) throws InvalidKeyException {
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		V valor = null;
		int cubeta = hash(key);
		Iterator<Position<Entry<K,V>>> ite = mapeo[cubeta].positions().iterator();
		while(ite.hasNext()&&valor==null) {
			Position<Entry<K,V>> actual = ite.next();
			if(key==actual.element().getKey()) {
				valor=actual.element().getValue();
				try {
					mapeo[cubeta].remove(actual);
				} catch (InvalidPositionException e) {
					e.printStackTrace();
				}
				cant--;
			}
		}
		return valor;
	}

	@Override
	public Iterable<K> keys() {
		ListaDoblementeEnlazada<K> llaves = new ListaDoblementeEnlazada<K>();
		for(int i =0; i<cubetas;i++) {
			for(Entry<K,V> actual : mapeo[i]) {
				llaves.addLast(actual.getKey());
			}
		}
		return llaves;
	}

	@Override
	public Iterable<V> values() {
		ListaDoblementeEnlazada<V> valores = new ListaDoblementeEnlazada<V>();
		for(int i =0; i<cubetas;i++) {
			for(Entry<K,V> actual : mapeo[i]) {
				valores.addLast(actual.getValue());
			}
		}
		return valores;
	}

	@Override
	public Iterable<Entry<K, V>> entries() {
		ListaDoblementeEnlazada<Entry<K,V>> entradas = new ListaDoblementeEnlazada<Entry<K,V>>();
		for(int i =0; i<cubetas;i++) {
			for(Entry<K,V> actual : mapeo[i]) {
				entradas.addLast(actual);
			}
		}
		return entradas;
	}
}
