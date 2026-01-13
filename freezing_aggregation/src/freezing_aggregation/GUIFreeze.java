package freezing_aggregation;

import java.awt.Color;

import spaces.Spaces;
import sweep.GUIStateSweep;
import sweep.SimStateSweep;

public class GUIFreeze extends GUIStateSweep {

	public GUIFreeze(SimStateSweep state, int gridWidth, int gridHeight, Color backdrop, Color agentDefaultColor,
			boolean agentPortrayal) {
		super(state, gridWidth, gridHeight, backdrop, agentDefaultColor, agentPortrayal);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		GUIFreeze.initialize(Environment.class, null, GUIFreeze.class, 600, 600, Color.WHITE, Color.blue, true, Spaces.SPARSE);

	}

}
