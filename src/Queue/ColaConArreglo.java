package Queue;

	public class ColaConArreglo<E> implements Queue<E> {

		protected int cant;
		protected E[] cola;
		
		public ColaConArreglo() {
			cant=0;
			cola= (E[]) new Object [50];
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
		public E front() throws EmptyQueueException {
			if(cant==0) {
				throw new EmptyQueueException("La cola está vacía");
			}
			return cola[0];
		}

		@Override
		public void enqueue(E element) {
			cola[cant]=element;
			cant++;
		}
		
		private void arrastrar() {
			for(int i=0;i<cant-1;i++) {
				cola[i]=cola[i+1];
			}
		}

		@Override
		public E dequeue() throws EmptyQueueException {
			if(cant==0) {
				throw new EmptyQueueException("La cola está vacía");
			}
			E aux= cola[0];
			cola[0]=null;
			arrastrar();
			cant--;
			return aux;
		}
}