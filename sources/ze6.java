// default package

import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ze6 {
    public final dl5 a;
    public volatile xe6 b;

    public ze6(Looper looper, Object obj, String str) {
        this.a = new dl5(looper);
        ryh.i(obj, "Listener must not be null");
        ryh.f(str);
        this.b = new xe6(obj, str);
    }

    public final void a(ye6 ye6Var) {
        this.a.execute(new trg((Object) this, (Object) ye6Var, (byte) 13));
    }
}
