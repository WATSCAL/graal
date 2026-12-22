import os
import sys

benchmarks = ['Complex', 'Quaternion', 'Ring', 'Polynomial', 'Jet']
pattern = sys.argv[1]
for b in benchmarks:
    os.system('bash run_spire.sh spire.benchmark.reified.{}Mono >{} 2>&1'.format(b, pattern.format(b + 'Mono')))
    os.system('bash run_spire.sh spire.benchmark.reified.{}Mega >{} 2>&1'.format(b, pattern.format(b + 'Mega')))
