// default package

import android.os.Looper;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xb6 {
    public final gi5 a;
    public volatile vb6 b;

    public xb6(Looper looper, Object obj, String str) {
        this.a = new gi5(looper);
        u2f.i(obj, "Listener must not be null");
        u2f.f(str);
        this.b = new vb6(obj, str);
    }

    public final void a(wb6 wb6Var) {
        this.a.execute(new ov4((Object) this, (Object) wb6Var, (byte) 15));
    }
}
