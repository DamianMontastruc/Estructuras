package Graph;

import java.util.*;

public class DiGrafo<V, E> implements Graph<V, E> {

    private Map<Vertex<V>, List<Edge<E>>> outgoing;
    private Map<Vertex<V>, List<Edge<E>>> incoming;
    private Map<Vertex<V>, V> vertexValues;
    private Map<Edge<E>, Pair<Vertex<V>, Vertex<V>>> edgeVertices;
    private Map<Edge<E>, E> edgeValues;

    public DiGrafo() {
        outgoing = new HashMap<>();
        incoming = new HashMap<>();
        vertexValues = new HashMap<>();
        edgeVertices = new HashMap<>();
        edgeValues = new HashMap<>();
    }

    private class Vertice implements Vertex<V> {
        private V value;
        public Vertice(V value) { this.value = value; }
        public V element() { return value; }
    }

    private class Arista implements Edge<E> {
        private E value;
        public Arista(E value) { this.value = value; }
        public E element() { return value; }
    }


    @Override
    public Iterable<Vertex<V>> vertices() {
        return vertexValues.keySet();
    }

    @Override
    public Iterable<Edge<E>> edges() {
        return edgeValues.keySet();
    }

    @Override
    public Iterable<Edge<E>> incidentEdges(Vertex<V> v) throws InvalidVertexException {
        checkVertex(v);
        return outgoing.get(v);
    }

    @Override
    public Vertex<V> opposite(Vertex<V> v, Edge<E> e) throws InvalidVertexException, InvalidEdgeException {
        checkVertex(v);
        checkEdge(e);
        Pair<Vertex<V>, Vertex<V>> endpoints = edgeVertices.get(e);
        if (endpoints.first.equals(v)) return endpoints.second;
        if (endpoints.second.equals(v)) return endpoints.first;
        throw new InvalidEdgeException("La arista no es incidente con el vértice dado.");
    }

    @Override
    public Vertex<V>[] endvertices(Edge<E> e) throws InvalidEdgeException {
        checkEdge(e);
        Pair<Vertex<V>, Vertex<V>> endpoints = edgeVertices.get(e);
        return (Vertex<V>[]) new Vertex[]{ endpoints.first, endpoints.second };
    }

    @Override
    public boolean areAdjacent(Vertex<V> v, Vertex<V> w) throws InvalidVertexException {
        checkVertex(v);
        checkVertex(w);
        for (Edge<E> e : outgoing.get(v)) {
            if (edgeVertices.get(e).second.equals(w)) return true;
        }
        return false;
    }

    @Override
    public V replace(Vertex<V> v, V x) throws InvalidVertexException {
        checkVertex(v);
        V oldValue = vertexValues.get(v);
        vertexValues.put(v, x);
        ((Vertice) v).value = x;
        return oldValue;
    }

    @Override
    public Vertex<V> insertVertex(V x) {
        Vertex<V> v = new Vertice(x);
        outgoing.put(v, new ArrayList<>());
        incoming.put(v, new ArrayList<>());
        vertexValues.put(v, x);
        return v;
    }

    @Override
    public Edge<E> insertEdge(Vertex<V> v, Vertex<V> w, E e) throws InvalidVertexException {
        checkVertex(v);
        checkVertex(w);
        Edge<E> edge = new Arista(e);
        edgeVertices.put(edge, new Pair<>(v, w));
        edgeValues.put(edge, e);
        outgoing.get(v).add(edge); 
        incoming.get(w).add(edge); 
        return edge;
    }

    @Override
    public V removeVertex(Vertex<V> v) throws InvalidVertexException {
        checkVertex(v);
        for (Edge<E> e : new ArrayList<>(outgoing.get(v))) {
            try {
				removeEdge(e);
			} catch (InvalidEdgeException e1) {
				e1.printStackTrace();
			}
        }
        for (Edge<E> e : new ArrayList<>(incoming.get(v))) {
            try {
				removeEdge(e);
			} catch (InvalidEdgeException e1) {
				e1.printStackTrace();
			}
        }
        outgoing.remove(v);
        incoming.remove(v);
        return vertexValues.remove(v);
    }

    @Override
    public E removeEdge(Edge<E> e) throws InvalidEdgeException {
        checkEdge(e);
        Pair<Vertex<V>, Vertex<V>> endpoints = edgeVertices.remove(e);
        outgoing.get(endpoints.first).remove(e);
        incoming.get(endpoints.second).remove(e);
        return edgeValues.remove(e);
    }

    private void checkVertex(Vertex<V> v) throws InvalidVertexException {
        if (!vertexValues.containsKey(v))
            throw new InvalidVertexException("Vértice inválido.");
    }

    private void checkEdge(Edge<E> e) throws InvalidEdgeException {
        if (!edgeValues.containsKey(e))
            throw new InvalidEdgeException("Arista inválida.");
    }

    private static class Pair<A, B> {
        A first;
        B second;
        Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }
    }
}
