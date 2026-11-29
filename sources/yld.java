// default package

import android.os.Looper;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yld {
    public static final hg6 i = new hg6("SessionTransController", null);
    public final me1 a;
    public uca f;
    public va1 g;
    public ada h;
    public final Set b = DesugarCollections.synchronizedSet(new HashSet());
    public byte e = 0;
    public final tb9 c = new tb9(Looper.getMainLooper(), (byte) 3);
    public final kld d = new kld(this, 0);

    public yld(me1 me1Var) {
        this.a = me1Var;
    }

    public final nc9 a() {
        uca ucaVar = this.f;
        hg6 hg6Var = i;
        if (ucaVar == null) {
            hg6Var.b("skip transferring as SessionManager is null", new Object[0]);
            return null;
        }
        ne1 c = ucaVar.c();
        if (c == null) {
            hg6Var.b("skip transferring as CastSession is null", new Object[0]);
            return null;
        }
        hze.e("Must be called from the main thread.");
        return c.j;
    }

    public final void b(int i2) {
        va1 va1Var = this.g;
        if (va1Var != null) {
            va1Var.d = true;
            xa1 xa1Var = va1Var.b;
            if (xa1Var != null && xa1Var.b.cancel(true)) {
                va1Var.a = null;
                va1Var.b = null;
                va1Var.c = null;
            }
        }
        i.b("notify failed transfer with type = %d, reason = %d", Integer.valueOf(this.e), Integer.valueOf(i2));
        Iterator it = new HashSet(this.b).iterator();
        while (it.hasNext()) {
            yue yueVar = (yue) it.next();
            byte b = this.e;
            switch (yueVar.a) {
                case 0:
                    e0f.j.b("onTransferFailed with type = %d and reason = %d", Integer.valueOf(b), Integer.valueOf(i2));
                    e0f e0fVar = (e0f) yueVar.b;
                    e0fVar.c();
                    wbf b2 = e0fVar.c.b(e0fVar.g);
                    kbf m = lbf.m(b2.d());
                    m.c();
                    lbf.v((lbf) m.b, b);
                    m.c();
                    lbf.w((lbf) m.b, i2);
                    b2.e((lbf) m.a());
                    e0fVar.a.a((ybf) b2.a(), op7.H3);
                    e0fVar.i = false;
                    break;
                default:
                    ah8 ah8Var = new ah8(11);
                    ah8Var.b = Integer.valueOf(i2);
                    hn2 hn2Var = (hn2) yueVar.b;
                    ah8Var.c = Boolean.valueOf(((red) hn2Var.c).c == 2);
                    hn2.K(hn2Var, new wpf(ah8Var));
                    break;
            }
        }
        c();
    }

    public final void c() {
        this.c.removeCallbacks(this.d);
        this.e = (byte) 0;
        this.h = null;
    }
}
