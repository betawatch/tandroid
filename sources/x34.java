// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x34 implements Runnable {
    public final /* synthetic */ y34 a;

    public x34(y34 y34Var) {
        this.a = y34Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        g04 g04Var = new g04(this, str, (byte) 5);
        if (ay3.d(str)) {
            abb.H3.c(djc.t0, str, new tx1((Object) linkedHashSet, (Object) g04Var, (byte) 18));
        } else {
            g04Var.run();
        }
    }
}
