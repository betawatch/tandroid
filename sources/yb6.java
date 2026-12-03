// default package

import android.os.Looper;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class yb6 {
    public final hi5 a;
    public volatile wb6 b;

    public yb6(Looper looper, Object obj, String str) {
        this.a = new hi5(looper);
        v2f.i(obj, "Listener must not be null");
        v2f.f(str);
        this.b = new wb6(obj, str);
    }

    public final void a(xb6 xb6Var) {
        this.a.execute(new pv4((Object) this, (Object) xb6Var, (byte) 15));
    }
}
