// default package

import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yk6 {
    public final nq5 a;
    public volatile wk6 b;

    public yk6(Looper looper, Object obj, String str) {
        this.a = new nq5(looper);
        t2h.i(obj, "Listener must not be null");
        t2h.f(str);
        this.b = new wk6(obj, str);
    }

    public final void a(xk6 xk6Var) {
        this.a.execute(new dwf((Object) this, (Object) xk6Var, (byte) 13));
    }
}
