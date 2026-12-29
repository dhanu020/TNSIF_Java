package org.tnsif.cg.c2tc.seniordeveloper;

import org.tnsif.cg.c2tc.juniordev.*;

public class KIA_Internal {
	public static void main(String[] args) {
		KIA_Airbag bag=new KIA_Airbag();
		KIA_SpeedLimit limit= new KIA_SpeedLimit();
		limit.disp_speedLimit();
		bag.disp_air();
	}

}