// default package

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w24 implements Runnable {
    public final /* synthetic */ x24 a;

    public w24(x24 x24Var) {
        this.a = x24Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String str = this.a.w;
        i14 i14Var = new i14(this, str, (byte) 4);
        if (zw3.d(str)) {
            t7b.G3.c(bgc.t0, str, new gy1((Object) linkedHashSet, (Object) i14Var, (byte) 17));
        } else {
            i14Var.run();
        }
    }
}
