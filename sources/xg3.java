// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xg3 {
    public final qt5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ yg3 d;

    public xg3(yg3 yg3Var, qt5 qt5Var, boolean z) {
        this.d = yg3Var;
        this.a = qt5Var;
        HashMap hashMap = new HashMap();
        xce it = qt5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) qt5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new wg3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        v2h.q(hashMap.containsKey(uri));
        wg3 wg3Var = (wg3) hashMap.get(uri);
        wg3Var.getClass();
        wg3Var.r = SystemClock.elapsedRealtime() + j;
        yg3 yg3Var = this.d;
        us5 us5Var = yg3Var.y;
        if ((!(us5Var != null && us5Var.k && str == null) && f(str, false)) || !((uri2 = yg3Var.L) == null || uri.equals(uri2))) {
            return true;
        }
        r06 r06Var = yg3Var.H;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < r06Var.size(); i++) {
            Uri b = ((qt5) r06Var.get(i)).b();
            xg3 xg3Var = (xg3) yg3Var.d.get(b);
            xg3Var.getClass();
            if (!xg3Var.c(elapsedRealtime, b)) {
                yg3Var.L = b;
                xg3Var.d(b, yg3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final ft5 b(Uri uri) {
        HashMap hashMap = this.b;
        v2h.q(hashMap.containsKey(uri));
        wg3 wg3Var = (wg3) hashMap.get(uri);
        wg3Var.getClass();
        return wg3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        v2h.q(hashMap.containsKey(uri));
        wg3 wg3Var = (wg3) hashMap.get(uri);
        wg3Var.getClass();
        return j <= wg3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        v2h.q(hashMap.containsKey(uri));
        wg3 wg3Var = (wg3) hashMap.get(uri);
        wg3Var.getClass();
        wg3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        v2h.q(hashMap.containsKey(uri));
        wg3 wg3Var = (wg3) hashMap.get(uri);
        wg3Var.getClass();
        wg3Var.c(z ? wg3Var.a() : wg3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        qt5 qt5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                wg3 wg3Var = (wg3) it.next();
                if (!wg3Var.b.contains(qt5Var.d) && elapsedRealtime > wg3Var.r) {
                    str = (String) wg3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (wg3 wg3Var2 : hashMap.values()) {
                if (wg3Var2.b.contains(str)) {
                    wg3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = qt5Var.b();
        v2h.q(qt5Var.b.containsKey(str));
        qt5Var.d = str;
        Uri b2 = qt5Var.b();
        yg3 yg3Var = this.d;
        if (b.equals(yg3Var.L)) {
            yg3Var.h(b2, z);
        }
        wg3 wg3Var3 = (wg3) hashMap.get(b);
        wg3Var3.getClass();
        wg3 wg3Var4 = (wg3) hashMap.get(b2);
        wg3Var4.getClass();
        wg3Var4.x = wg3Var3.x;
        wg3Var3.x = false;
        return true;
    }
}
