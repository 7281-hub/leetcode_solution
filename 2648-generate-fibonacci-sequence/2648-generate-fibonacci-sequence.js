/**
 * @return {Generator<number>}
 */
var fibGenerator = function* () {
  let prev2 = 0;
  let prev1 = 1;

  yield prev2;
  yield prev1;

  while (true) {
    const next = prev1 + prev2;
    yield next;
    prev2 = prev1;
    prev1 = next;
  }
};

/**
 * const gen = fibGenerator();
 * gen.next().value; // 0
 * gen.next().value; // 1
 */