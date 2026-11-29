// default package

import android.os.Looper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y96 {
    public final gg5 a;
    public volatile w96 b;

    public y96(Looper looper, Object obj, String str) {
        this.a = new gg5(looper);
        hze.i(obj, "Listener must not be null");
        hze.f(str);
        this.b = new w96(obj, str);
    }

    public final void a(x96 x96Var) {
        this.a.execute(new zt4((Object) this, (Object) x96Var, (byte) 15));
    }
}
