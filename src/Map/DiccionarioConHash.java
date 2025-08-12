package Map;

import java.util.Iterator;

import Position.Position;
import PositionList.InvalidPositionException;
import PositionList.ListaDoblementeEnlazada;

public class DiccionarioConHash<K,V> implements Dictionary<K,V> {
	
	protected int cubetas;
	protected int cant;
	protected static double factorCarga = 0.5;
	protected ListaDoblementeEnlazada<Entry<K,V>>[] diccionario;
	
	public DiccionarioConHash() {
		cubetas=11;
		cant=0;
		diccionario = new ListaDoblementeEnlazada[cubetas];
		for(int i=0;i<cubetas;i++) {
			diccionario[i] = new ListaDoblementeEnlazada<Entry<K,V>>();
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
	public Entry<K, V> find(K key) throws InvalidKeyException {
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		Entry<K,V> retorno = null;
		int cubeta = hash(key);
		Iterator<Entry<K,V>> ite = diccionario[cubeta].iterator(); 
		while(ite.hasNext()&&retorno==null) {
			Entry<K,V> actual = ite.next();
			if(key==actual.getKey()) {
				retorno = actual;
			}
		}
		return retorno;
	}

	@Override
	public Iterable<Entry<K, V>> findAll(K key) throws InvalidKeyException {
		if(key==null) {
			throw new InvalidKeyException("La llave no existe");
		}
		ListaDoblementeEnlazada<Entry<K,V>> todos = new ListaDoblementeEnlazada<Entry<K,V>>();
		int cubeta = hash(key);
		for(Entry<K,V> actual : diccionario[cubeta]) {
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
		Entry<K,V> nueva = new Entrada<K,V>(key,value);
		int cubeta = hash(key);
		if(((double)cant/cubetas)>factorCarga) {
			rehash();
		}
		diccionario[cubeta].addLast(nueva);
		cant++;
		return nueva;
	}
	
	private void rehash() {
		cubetas = nextPrimo();
		Iterable<Entry<K, V>> aux = entries();
		diccionario = new ListaDoblementeEnlazada[cubetas];
		for(int i = 0; i < cubetas; i++) {
			diccionario[i] = new ListaDoblementeEnlazada<Entry<K,V>>();
		}
		cant = 0;
		try {
			for(Entry<K,V> entry : aux) {
				insert(entry.getKey(), entry.getValue());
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
	public Entry<K, V> remove(Entry<K, V> e) throws InvalidEntryException {
		if(e==null) {
			throw new InvalidEntryException("La entrada no existe");
		}
		int cubeta = hash(e.getKey());
		Iterator<Position<Entry<K,V>>> ite = diccionario[cubeta].positions().iterator();
		Entry<K,V> retorno = null;
		while(ite.hasNext()&&retorno == null) {
			Position<Entry<K,V>> actual = ite.next();
			if(actual.element().equals(e)) {
				retorno = actual.element();
				try {
					diccionario[cubeta].remove(actual);
				} catch (InvalidPositionException e1) {
					e1.printStackTrace();
				}
				cant--;
			}
		}
		return retorno;
	}

	@Override
	public Iterable<Entry<K, V>> entries() {
		ListaDoblementeEnlazada<Entry<K,V>> entradas = new ListaDoblementeEnlazada<Entry<K,V>>();
		for(int i =0; i<cubetas;i++) {
			for(Entry<K,V> actual : diccionario[i]) {
				entradas.addLast(actual);
			}
		}
		return entradas;
	}


}
