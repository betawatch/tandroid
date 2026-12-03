// default package

import android.os.Handler;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vc3 implements qt3 {
    public final ot3 a;
    public lt3 b;
    public boolean c;
    public final /* synthetic */ wc3 d;

    public vc3(wc3 wc3Var, ot3 ot3Var) {
        this.d = wc3Var;
        this.a = ot3Var;
    }

    @Override // qt3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        hic.X(handler, new ce2(this, (byte) 28));
    }
}
