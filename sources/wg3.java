// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wg3 implements qt5 {
    public final /* synthetic */ zg3 a;

    public wg3(zg3 zg3Var) {
        this.a = zg3Var;
    }

    @Override // qt5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // qt5
    public final boolean b(Uri uri, re reVar, boolean z) {
        zg3 zg3Var = this.a;
        HashMap hashMap = zg3Var.d;
        if (zg3Var.M == null) {
            ws5 ws5Var = zg3Var.y;
            boolean z2 = ws5Var != null && ws5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            yg3 yg3Var = (yg3) hashMap.get(uri);
            yg3Var.getClass();
            st5 st5Var = yg3Var.a;
            int size = st5Var.b.size();
            jee it = f16.q(st5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (zg3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = zg3Var.H.size();
            vv4 listIterator = zg3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                st5 st5Var2 = (st5) listIterator.next();
                if (z2 ? zg3Var.e(elapsedRealtime, st5Var2.b()) : zg3Var.f(st5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            hn6 hn6Var = new hn6(z2, size, i, size2, i2);
            zg3Var.c.getClass();
            in6 d = yhg.d(hn6Var, reVar);
            if (d != null) {
                long j = d.b;
                if (z2 && d.a == 1) {
                    ws5 ws5Var2 = zg3Var.y;
                    ws5Var2.getClass();
                    return ws5Var2.a(j);
                }
                yg3 yg3Var2 = (yg3) hashMap.get(uri);
                if (yg3Var2 != null) {
                    return yg3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
