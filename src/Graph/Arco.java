package Graph;

import Position.Position;

public class Arco<V, E> implements Edge <E> {
	
	private Position<Arco<V,E>> posArco, posEnListaV1, posEnListaV2;
	private E rotulo;
	private Vertice<V,E> v1, v2;
	
	public Arco(E r) {
		rotulo = r;
	}
	
	@Override
	public E element() {
		return rotulo;
	}
	
	public Position<Arco<V,E>> getPosArco() {
		return posArco;
	}
	
	public Position<Arco<V,E>> getPosArcoV1() {
		return posEnListaV1;
	}
	
	public Position<Arco<V,E>> getPosArcoV2() {
		return posEnListaV2;
	}
	
	public Vertice<V,E> getVertice1() {
		return v1;
	}
	
	public Vertice<V,E> getVertice2() {
		return v2;
	}
	
	public void setPosArco(Position<Arco<V,E>> p) {
		posArco = p;
	}
	
	public void setPosArcoV1(Position<Arco<V,E>> p) {
		posEnListaV1 = p;
	}
	
	public void setPosArcoV2(Position<Arco<V,E>> p) {
		posEnListaV2 = p;
	}
	
	public void setVertice1(Vertice<V,E> v) {
		v1 = v;
	}
	
	public void setVertice2(Vertice<V,E> v) {
		v2 = v;
	}

}