// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w14 implements Runnable {
    public final /* synthetic */ x14 a;

    public w14(x14 x14Var) {
        this.a = x14Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        ey3 ey3Var = new ey3(this, str, (byte) 5);
        if (yv3.d(str)) {
            i5b.G3.c(pdc.t0, str, new ux1((Object) linkedHashSet, (Object) ey3Var, (byte) 17));
        } else {
            ey3Var.run();
        }
    }
}
