mx --env jvm-ce espresso --experimental-options --engine.CompilationFailureAction=Print '--compiler.InlineOnly=~;.benchmark(' `cat ../tests/run_hint.params` $@
