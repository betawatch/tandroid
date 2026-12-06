// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xp {
    public static final PorterDuff.Mode b = PorterDuff.Mode.SRC_IN;
    public static xp c;
    public xk9 a;

    public static synchronized xp a() {
        xp xpVar;
        synchronized (xp.class) {
            if (c == null) {
                c();
            }
            xpVar = c;
        }
        return xpVar;
    }

    public static synchronized void c() {
        synchronized (xp.class) {
            if (c == null) {
                xp xpVar = new xp();
                c = xpVar;
                xpVar.a = xk9.d();
                c.a.l(new wp((byte) 0));
            }
        }
    }

    public final synchronized Drawable b(Context context, int i) {
        return this.a.g(context, i);
    }
}
