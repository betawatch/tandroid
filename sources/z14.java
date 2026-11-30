// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class z14 implements Runnable {
    public final /* synthetic */ a24 a;

    public z14(a24 a24Var) {
        this.a = a24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        hy3 hy3Var = new hy3(this, str, (byte) 5);
        if (bw3.d(str)) {
            o6b.G3.c(wec.t0, str, new ux1((Object) linkedHashSet, (Object) hy3Var, (byte) 17));
        } else {
            hy3Var.run();
        }
    }
}
