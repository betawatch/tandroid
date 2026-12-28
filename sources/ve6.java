// default package

import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ve6 {
    public final bl5 a;
    public volatile te6 b;

    public ve6(Looper looper, Object obj, String str) {
        this.a = new bl5(looper);
        dvh.i(obj, "Listener must not be null");
        dvh.f(str);
        this.b = new te6(obj, str);
    }

    public final void a(ue6 ue6Var) {
        this.a.execute(new zng((Object) this, (Object) ue6Var, (byte) 13));
    }
}
