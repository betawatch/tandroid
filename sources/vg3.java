// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vg3 implements ot5 {
    public final /* synthetic */ yg3 a;

    public vg3(yg3 yg3Var) {
        this.a = yg3Var;
    }

    @Override // ot5
    public final void a() {
        this.a.e.remove(this);
    }

    @Override // ot5
    public final boolean b(Uri uri, re reVar, boolean z) {
        yg3 yg3Var = this.a;
        HashMap hashMap = yg3Var.d;
        if (yg3Var.M == null) {
            us5 us5Var = yg3Var.y;
            boolean z2 = us5Var != null && us5Var.k;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            xg3 xg3Var = (xg3) hashMap.get(uri);
            xg3Var.getClass();
            qt5 qt5Var = xg3Var.a;
            int size = qt5Var.b.size();
            xce it = d16.q(qt5Var.b.values()).iterator();
            int i = 0;
            while (it.hasNext()) {
                if (yg3Var.e(elapsedRealtime, (Uri) it.next())) {
                    i++;
                }
            }
            int size2 = yg3Var.H.size();
            uv4 listIterator = yg3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                qt5 qt5Var2 = (qt5) listIterator.next();
                if (z2 ? yg3Var.e(elapsedRealtime, qt5Var2.b()) : yg3Var.f(qt5Var2, elapsedRealtime)) {
                    i2++;
                }
            }
            fn6 fn6Var = new fn6(z2, size, i, size2, i2);
            yg3Var.c.getClass();
            gn6 d = jgg.d(fn6Var, reVar);
            if (d != null) {
                long j = d.b;
                if (z2 && d.a == 1) {
                    us5 us5Var2 = yg3Var.y;
                    us5Var2.getClass();
                    return us5Var2.a(j);
                }
                xg3 xg3Var2 = (xg3) hashMap.get(uri);
                if (xg3Var2 != null) {
                    return xg3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
