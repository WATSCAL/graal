import numpy as np

def get_stats(filename):
  with open(filename, 'r') as f:
    lines = [l.strip() for l in f.readlines()]
  lines = [l for l in lines if len(l) > 0][-10:]
  data = []
  for i in range(10):
    line = lines[i]
    sep = line.find(':')
    assert int(line[6:sep]) == i + 91
    cur = int(line[sep+2:-2]) / 1000
    data.append(cur)
  return np.mean(data), np.std(data)

def format_table(name, variant, espresso_filename, respresso_filename):
  if name == 'HeapSort':
    name = 'PriorityQueue'
  if name is not None:
    print(r'\multirow{2}{*}{\texttt{' + name + '}} ', end='')
  espresso_time, espresso_std = get_stats(espresso_filename)
  respresso_time, respresso_std = get_stats(respresso_filename)
  print(r'& {} & ${:.1f} \pm {:.1f}$ & ${:.1f} \pm {:.1f}$ & {:.2f}$\times$ \\'.format(variant, espresso_time, espresso_std, respresso_time, respresso_std, espresso_time / respresso_time))

for b in ['ArraySum', 'HashMap', 'HeapSort', 'InsertionSort', 'QuickSort', 'SlidingWindow']:
  format_table(b, 'Monomorphic', f'master-benchmarks/{b}Mono.txt', f'dev-benchmarks/{b}Mono.txt')
  format_table(None, 'Megamorphic', f'master-benchmarks/{b}Mega.txt', f'dev-benchmarks/{b}Mega.txt')
  print(r'\midrule')

for b in ['Complex', 'Quaternion', 'Ring', 'Polynomial', 'Jet']:
  format_table(b, 'Monomorphic', f'master-benchmarks-spire/{b}Mono.txt', f'dev-benchmarks-spire/{b}Mono.txt')
  format_table(None, 'Megamorphic', f'master-benchmarks-spire/{b}Mega.txt', f'dev-benchmarks-spire/{b}Mega.txt')
  print(r'\midrule')

