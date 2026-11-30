//Notes for queue
//Enqueue: Adding at the back;
data [rear] = item;
rear = rear+1 % data.length;
rear ++;

//Dequeue
item = data[front];
front = front+1 % data.length;
front++;
size--;