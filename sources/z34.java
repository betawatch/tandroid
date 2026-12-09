// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z34 implements Runnable {
    public final /* synthetic */ a44 a;

    public z34(a44 a44Var) {
        this.a = a44Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        i04 i04Var = new i04(this, str, (byte) 5);
        if (dy3.d(str)) {
            ebb.H3.c(njc.t0, str, new xx1((Object) linkedHashSet, (Object) i04Var, (byte) 18));
        } else {
            i04Var.run();
        }
    }
}
