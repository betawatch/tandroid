// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vs4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public lu4 c;
    public final /* synthetic */ dt4 d;

    public vs4(dt4 dt4Var) {
        this.d = dt4Var;
    }

    public final void a() {
        boolean K = dt4.K(3);
        dt4 dt4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + dt4Var);
        }
        if (dt4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + dt4Var.h);
        }
        ie0 ie0Var = dt4Var.h;
        if (ie0Var != null) {
            ie0Var.r = false;
            ie0Var.d();
            ie0 ie0Var2 = dt4Var.h;
            vl4 vl4Var = new vl4(dt4Var, (byte) 9);
            ArrayList arrayList = ie0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ie0Var2.p = arrayList;
            }
            arrayList.add(vl4Var);
            dt4Var.h.e(false, true);
            dt4Var.i = true;
            dt4Var.A(true);
            dt4Var.E();
            dt4Var.i = false;
            dt4Var.h = null;
        }
    }
}
