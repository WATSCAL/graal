import os
import sys

benchmarks = ['ArraySum', 'HashMap', 'HeapSort', 'QuickSort', 'SlidingWindow', 'InsertionSort']
pattern = sys.argv[1]
for b in benchmarks:
    os.system('bash run.sh bcGen.Performance.run{}Mono >{} 2>&1'.format(b, pattern.format(b + 'Mono')))
    os.system('bash run.sh bcGen.Performance.run{}Mega >{} 2>&1'.format(b, pattern.format(b + 'Mega')))
