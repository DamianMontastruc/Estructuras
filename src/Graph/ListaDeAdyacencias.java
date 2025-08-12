package Graph;

import Position.Position;
import PositionList.ListaDoblementeEnlazada;
import PositionList.EmptyListException;
import PositionList.InvalidPositionException;
import PositionList.PositionList;

public class ListaDeAdyacencias <V,E> implements Graph <V,E> {
	
	private PositionList<Vertice<V,E>> vertices;
	private PositionList<Arco<V,E>> arcos;
	

	public ListaDeAdyacencias () {
		vertices = new ListaDoblementeEnlazada<>();
		arcos = new ListaDoblementeEnlazada<>(); 
	}
	
	@Override
	public Iterable<Vertex<V>> vertices() {
		PositionList<Vertex<V>> aux = new ListaDoblementeEnlazada<>(); 
		for (Vertex<V> v : vertices) {
			aux.addLast(v);
		}
		return aux; 
	}

	@Override
	public Iterable<Edge<E>> edges() {
		// TODO Auto-generated method stub
		PositionList<Edge<E>> aux = new ListaDoblementeEnlazada<>(); 
		for (Edge<E> a : arcos) {
			aux.addLast(a);
		}
		return aux;
	}

	@SuppressWarnings("unchecked")
	private Vertice<V, E> checkVertex (Vertex<V> v) {
		Vertice<V, E> vertice = null; 
		try {
			vertice = (Vertice<V, E>) v; 
		}
		catch (ClassCastException e) {
			
		}
		return vertice; 
	}
	
	@SuppressWarnings("unchecked")
	private Arco<V, E> checkEdge (Edge<E> e) {
		Arco<V, E> arco = null;
		try {
			arco = (Arco<V, E>) e; 
		}
		catch (ClassCastException x) {
			
		}
		return arco; 
	}
	
	@Override
	public Iterable<Edge<E>> incidentEdges(Vertex<V> v) throws InvalidVertexException {
		// TODO Auto-generated method stub
		if (v == null) {
			throw new InvalidVertexException("Vertice no válido"); 
		}
		PositionList<Edge<E>> aux = new ListaDoblementeEnlazada<>(); 
		Vertice<V, E> vertice = checkVertex(v); 
		for (Edge<E> a : vertice.getLdeAdyacencia()) {
			aux.addLast(a);
		}
		return aux;
	}

	@Override
	public Vertex<V> opposite(Vertex<V> v, Edge<E> e) throws InvalidVertexException, InvalidEdgeException {
		// TODO Auto-generated method stub
		boolean esArco = false; 
		if (v == null) {
			throw new InvalidVertexException("Vertice no válido");
		}
		if (e == null) {
			throw new InvalidEdgeException("Vertice no válido"); 
		}
		Vertex<V> opuesto = null; 
		Arco<V, E> arco = checkEdge(e); 
		if (arco.getVertice1() == v) {
			opuesto = arco.getVertice2();
			esArco = true; 
		}
		if (arco.getVertice2() == v) {
			opuesto = arco.getVertice1();
			esArco = true; 
		}
		if (esArco == false) {
			throw new InvalidEdgeException("Vertice no válido");
		}
		return opuesto;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Vertex<V>[] endvertices(Edge<E> e) throws InvalidEdgeException {
		// TODO Auto-generated method stub
		if (e == null) {
			throw new InvalidEdgeException("Vertice no válido");
		}
		Arco<V, E> arco = checkEdge(e); 
		Vertex<V>[] vertices = new Vertex[2]; 
		vertices [0] = arco.getVertice1();
		vertices [1] = arco.getVertice2();
		return vertices;
	}

	@Override
	public boolean areAdjacent(Vertex<V> v, Vertex<V> w) throws InvalidVertexException {
		// TODO Auto-generated method stub
		if (v == null || w == null) {
			throw new InvalidVertexException("Vertice no válido"); 
		}
		boolean sonAd = false; 
		Vertice<V, E> v1 = checkVertex(v); 
		Vertice<V, E> v2 = checkVertex(w);
		for (Arco<V, E> e : v1.getLdeAdyacencia()) {
			if (e.getVertice1() == v2) {
				return true;  
			}
			if (e.getVertice2() == v2) {
				return true; 
			}
		}
		return sonAd; 
	}

	@Override
	public V replace(Vertex<V> v, V x) throws InvalidVertexException {
		// TODO Auto-generated method stub
		if (v == null) {
			throw new InvalidVertexException("Vertice no válido"); 
		}
		Vertice<V, E> vertice = checkVertex(v); 
		V rotulo = vertice.element(); 
		vertice.setElem(x);
		return rotulo;
	}

	@Override
	public Vertex<V> insertVertex(V x) {
		// TODO Auto-generated method stub
		Vertex<V> vertice = new Vertice<> (x); 
		vertices.addLast(checkVertex(vertice));
		try {
			checkVertex(vertice).setPosVertice(vertices.last());
		} catch (EmptyListException e) {
		}
		return vertice;
	}

	@Override
	public Edge<E> insertEdge(Vertex<V> v, Vertex<V> w, E e) throws InvalidVertexException {
		// TODO Auto-generated method stub
		if (v == null || w == null) {
			throw new InvalidVertexException("Vertice no válido"); 
		}
		Vertice<V, E> v1 = checkVertex(v); 
		Vertice<V, E> v2 = checkVertex(w);
		Edge<E> edge = new Arco<>(e);
		Arco<V, E> arco = checkEdge(edge);
		arcos.addLast(arco);
		arco.setVertice1(v1);
		arco.setVertice2(v2);
		v1.setAdyacente(arco);
		v2.setAdyacente(arco);
		try {
			arco.setPosArcoV1(v1.getLdeAdyacencia().last());
			arco.setPosArcoV2(v2.getLdeAdyacencia().last());
			arco.setPosArco(arcos.last());
		} catch (EmptyListException e1) {}
		return edge;
	}

	@Override
	public V removeVertex(Vertex<V> v) throws InvalidVertexException {
		// TODO Auto-generated method stub
		if (v == null) {
			throw new InvalidVertexException("Vertice no válido"); 
		}
		Vertice<V, E> vertice = checkVertex(v); 
		V rotulo = vertice.element();
		try {
			for (Position<Arco<V, E>> arco : vertice.getLdeAdyacencia().positions()) {
				arcos.remove(arco);
				Vertex<V> opuesto = opposite(vertice, arco.element());
				checkVertex(opuesto).getLdeAdyacencia().remove(arco);
			}
			vertices.remove(vertice.getPosVertice()); 
		}
		catch (InvalidPositionException | InvalidEdgeException x) {}
		return rotulo;
	}

	@Override
	public E removeEdge(Edge<E> e) throws InvalidEdgeException {
		// TODO Auto-generated method stub
		if (e == null) {
			throw new InvalidEdgeException("Vertice no válido"); 
		}
		Arco<V, E> arco = checkEdge(e); 
		E elemento = arco.element();
		Vertice<V, E> v1, v2;
		v1 = arco.getVertice1();
		v2 = arco.getVertice2();
		try {
			v1.getLdeAdyacencia().remove(arco.getPosArcoV1());
			v2.getLdeAdyacencia().remove(arco.getPosArcoV2());
			arcos.remove(arco.getPosArco());
		}
		catch (InvalidPositionException x) {	
		}
		return elemento; 
	}
}