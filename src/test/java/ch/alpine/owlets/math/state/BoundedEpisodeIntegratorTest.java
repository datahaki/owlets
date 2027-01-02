// code by jph
package ch.alpine.owlets.math.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ch.alpine.sophis.flow.StateSpaceModels;
import ch.alpine.sophis.flow.TimeIntegrators;
import ch.alpine.tensor.RealScalar;
import ch.alpine.tensor.Tensors;

class BoundedEpisodeIntegratorTest {
  @Test
  void testSimple() {
    BoundedEpisodeIntegrator boundedEpisodeIntegrator = new BoundedEpisodeIntegrator( //
        StateSpaceModels.SINGLE_INTEGRATOR, //
        TimeIntegrators.EULER, //
        new StateTime(Tensors.vector(1, 2), RealScalar.of(1)), //
        RealScalar.of(1));
    boundedEpisodeIntegrator.move(Tensors.vector(2, -1), RealScalar.of(3));
    StateTime stateTime = boundedEpisodeIntegrator.tail();
    assertEquals(stateTime.state(), Tensors.vector(5, 0));
    assertEquals(stateTime.time(), RealScalar.of(3));
    assertThrows(Exception.class, () -> boundedEpisodeIntegrator.move(Tensors.vector(3, 4), RealScalar.of(3)));
    assertThrows(Exception.class, () -> boundedEpisodeIntegrator.move(Tensors.vector(3, 4), RealScalar.of(2.3)));
  }

  @Test
  void testNegativeFail() {
    assertThrows(Exception.class, () -> new BoundedEpisodeIntegrator( //
        StateSpaceModels.SINGLE_INTEGRATOR, //
        TimeIntegrators.EULER, //
        new StateTime(Tensors.vector(1, 2), RealScalar.ZERO), //
        RealScalar.NEGATIVE_ONE));
  }
}
