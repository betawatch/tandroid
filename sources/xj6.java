// default package

import android.os.Looper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xj6 {
    public final rp5 a;
    public volatile vj6 b;

    public xj6(Looper looper, Object obj, String str) {
        this.a = new rp5(looper);
        mif.i(obj, "Listener must not be null");
        mif.f(str);
        this.b = new vj6(obj, str);
    }

    public final void a(wj6 wj6Var) {
        this.a.execute(new vbe((Object) this, (Object) wj6Var, (byte) 13));
    }
}
