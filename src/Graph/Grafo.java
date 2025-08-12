package Graph;

import java.util.*;

import Position.Position;
import PositionList.InvalidPositionException;
import PositionList.ListaDoblementeEnlazada;

public class Grafo<V, E> implements Graph<V, E> {
	
	ListaDoblementeEnlazada<Vertex<V>> vertices;
	ListaDoblementeEnlazada<Edge<E>> arcos;
 
    public Grafo() {
        vertices = new ListaDoblementeEnlazada<Vertex<V>>();
        arcos = new ListaDoblementeEnlazada<Edge<E>>();
    }

    @Override
    public Iterable<Vertex<V>> vertices() {
       return vertices;
    }

    @Override
    public Iterable<Edge<E>> edges() {
    	return arcos;
    }
    
    private Vertice<V,E> checkVertex(Vertex<V> v) throws InvalidVertexException{
    	if(v==null) {
    		throw new InvalidVertexException("El vértice no existe");
    	}
    	return (Vertice<V,E>)v;	
    }
    
    private Arco<V,E> checkEdge(Edge<E> e) throws InvalidEdgeException {
		if(e == null) {
			throw new InvalidEdgeException("El arco no existe");
		}
		return (Arco<V,E>) e;
	}

    @Override
    public Iterable<Edge<E>> incidentEdges(Vertex<V> v) throws InvalidVertexException {
    	Vertice<V,E> vertice = checkVertex(v);
    	ListaDoblementeEnlazada<Edge<E>> retorno = new ListaDoblementeEnlazada<Edge<E>>();
    	for(Arco<V,E> actual : vertice.getLdeAdyacencia()) {
    		retorno.addLast(actual);
    	}
    	return retorno;
    }

    @Override
    public Vertex<V> opposite(Vertex<V> v, Edge<E> e) throws InvalidVertexException, InvalidEdgeException {
		Vertice<V,E> vertice = checkVertex(v);
		Arco<V,E> arco = checkEdge(e);
		Vertice<V,E> opuesto = null;
		Iterator<Arco<V,E>> ite = vertice.getLdeAdyacencia().iterator();
		while(opuesto==null&& ite.hasNext()) {
			Arco<V,E> actual = ite.next();
			if(actual==arco) {
				if(vertice==arco.getVertice1()) {
					opuesto = arco.getVertice2();
				}
				else {
					opuesto = arco.getVertice1();
				}
			}
		}
    	return opuesto ;
    }

    @Override
    public Vertex<V>[] endvertices(Edge<E> e) throws InvalidEdgeException {
		Arco<V,E> arco = checkEdge(e);
    	Vertex<V>[] retorno = new Vertex[2];
		retorno[0] = arco.getVertice1();
		retorno[1] = arco.getVertice2();
    	return retorno;
    }

    @Override
    public boolean areAdjacent(Vertex<V> v, Vertex<V> w) throws InvalidVertexException {
		boolean son = false;
		Vertice<V,E> vertice1 = checkVertex(v);
		Vertice<V,E> vertice2 = checkVertex(w);
		Iterator<Arco<V,E>> ite = vertice1.getLdeAdyacencia().iterator();
		while(son==false&&ite.hasNext()) {
			Arco<V,E> actual = ite.next();
			try {
				if(opposite(vertice1, actual)==vertice2) {
					son=true;
				}
			} catch (InvalidVertexException | InvalidEdgeException e) {
				e.printStackTrace();
			}
		}
    	return son;
    }

    @Override
    public V replace(Vertex<V> v, V x) throws InvalidVertexException {
		Vertice<V,E> vertice = checkVertex(v);
    	V rotulo = vertice.element();
    	vertice.setElem(x);
    	return rotulo;
    }

    @Override
    public Vertex<V> insertVertex(V x) {
		Vertice<V,E> vertice = new Vertice<V,E>(x);
		vertices.addLast(vertice);
    	return vertice;  
    }

    @Override
    public Edge<E> insertEdge(Vertex<V> v, Vertex<V> w, E e) throws InvalidVertexException {
		Vertice<V,E> vertice1 = checkVertex(v);
		Vertice<V,E> vertice2 = checkVertex(w);
    	Arco<V,E> arco = new Arco<V,E>(e);
		arco.setVertice1(vertice1);
		arco.setVertice2(vertice2);
		vertice1.getLdeAdyacencia().addLast(arco);
		vertice2.getLdeAdyacencia().addLast(arco);
		arcos.addLast(arco);
    	return arco;
    }

    @Override
    public V removeVertex(Vertex<V> v) throws InvalidVertexException {
		Vertice<V,E> vertice = checkVertex(v);
		V retorno = vertice.element();
		Iterator<Edge<E>> arcos = incidentEdges(v).iterator();
		while(arcos.hasNext()) {
			Edge<E> actual = arcos.next();
			try {
				removeEdge(actual);
			} catch (InvalidEdgeException e) {
				e.printStackTrace();
			}
		}
		Iterator<Position<Vertex<V>>> ite = vertices.positions().iterator();
		boolean encontre = false;
		while(ite.hasNext()&&!encontre) {
			Position<Vertex<V>> actual = ite.next();
			if(actual.element()==v) {
				try {
					vertices.remove(actual);
					encontre = true;
				} catch (InvalidPositionException e) {
					e.printStackTrace();
				}
			}
		}
    	return retorno;
    }

    @Override
    public E removeEdge(Edge<E> e) throws InvalidEdgeException {
		Arco<V,E> arco = checkEdge(e);
		Vertice<V,E> v1 = arco.getVertice1();
		Vertice<V,E> v2 = arco.getVertice2();
		try {
			v1.getLdeAdyacencia().remove(arco.getPosArcoV1());
			v2.getLdeAdyacencia().remove(arco.getPosArcoV2());
		}
		catch (InvalidPositionException e1) {
			e1.printStackTrace();
		}
		E retorno = arco.element();
		Iterator<Position<Edge<E>>> ite = arcos.positions().iterator();
		boolean encontre = false;
		while(ite.hasNext()&&!encontre) {
			Position<Edge<E>> actual = ite.next();
			if(actual.element()==e) {
				try {
					arcos.remove(actual);
					encontre = true;
				} catch (InvalidPositionException e1) {
					e1.printStackTrace();
				}
				
			}
		}
    	return retorno;  
    }
}
