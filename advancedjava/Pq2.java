package advancedjava;
import java.util.PriorityQueue;
import java.util.List;
import java.util.PriorityQueue;

public class Pq2 {
public static void main(String[] args)
{
	PriorityQueue<Integer> pq= new PriorityQueue<>
			((a,b) -> {
				if(a%2!=b%2)
				{
					return (a%2) -(b%2);
				}
				return a-b;
			});
			pq.addAll(List.of(5,3,2,6,3,1));
			while(!pq.isEmpty())
			{
				System.out.println(pq.poll());
			}
}
}
