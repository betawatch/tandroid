// default package

import android.os.Looper;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
