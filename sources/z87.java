// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z87 {
    public static ob5 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public z87(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        ujd.b("The media router service must only be accessed on the application's main thread.");
    }

    public static ob5 c() {
        ob5 ob5Var = c;
        if (ob5Var != null) {
            return ob5Var;
        }
        ujd.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static z87 d(Context context) {
        if (context == null) {
            no6.j("context must not be null");
            return null;
        }
        b();
        ob5 ob5Var = c;
        if (ob5Var == null) {
            ob5Var = new ob5(context.getApplicationContext());
            c = ob5Var;
        }
        ArrayList arrayList = ob5Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                z87 z87Var = new z87(context);
                arrayList.add(new WeakReference(z87Var));
                return z87Var;
            }
            z87 z87Var2 = (z87) ((WeakReference) arrayList.get(size)).get();
            if (z87Var2 == null) {
                arrayList.remove(size);
            } else if (z87Var2.a == context) {
                return z87Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        ob5 ob5Var = c;
        if (ob5Var == null) {
            return null;
        }
        s63 s63Var = ob5Var.C;
        if (s63Var != null) {
            fa7 fa7Var = (fa7) s63Var.b;
            if (fa7Var != null) {
                return ((s97) fa7Var.b).c;
            }
            return null;
        }
        fa7 fa7Var2 = ob5Var.D;
        if (fa7Var2 != null) {
            return ((s97) fa7Var2.b).c;
        }
        return null;
    }

    public static x87 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        b97 b97Var = c().u;
        return b97Var == null || (bundle = b97Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(b97 b97Var) {
        b();
        ob5 c2 = c();
        b97 b97Var2 = c2.u;
        lb5 lb5Var = c2.a;
        c2.u = b97Var;
        boolean f = c2.f();
        a77 a77Var = c2.r;
        if (f) {
            if (a77Var == null) {
                a77 a77Var2 = new a77(c2.h, new yo4((Object) c2, (byte) 5));
                c2.r = a77Var2;
                c2.a(a77Var2, true);
                c2.k();
                el3 el3Var = c2.c;
                ((Handler) el3Var.d).post((mj7) el3Var.h);
            }
            if ((b97Var2 != null && b97Var2.d) != b97Var.d) {
                a77 a77Var3 = c2.r;
                a77Var3.h = c2.A;
                if (!a77Var3.b) {
                    a77Var3.b = true;
                    ((c1) a77Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (a77Var != null) {
            w87 d = c2.d(a77Var);
            if (d != null) {
                b();
                a77Var.f = null;
                a77Var.h(null);
                c2.m(d, null);
                lb5Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            el3 el3Var2 = c2.c;
            ((Handler) el3Var2.d).post((mj7) el3Var2.h);
        }
        lb5Var.b(769, b97Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            no6.j("Unsupported reason to unselect route");
            return;
        }
        b();
        ob5 c2 = c();
        x87 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(r87 r87Var, s87 s87Var, int i) {
        t87 t87Var;
        if (r87Var == null) {
            no6.j("selector must not be null");
            return;
        }
        if (s87Var == null) {
            no6.j("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (((t87) arrayList.get(i2)).b == s87Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            t87Var = new t87(this, s87Var);
            arrayList.add(t87Var);
        } else {
            t87Var = (t87) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != t87Var.d) {
            t87Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        t87Var.e = elapsedRealtime;
        r87 r87Var2 = t87Var.c;
        r87Var2.a();
        r87Var.a();
        if (r87Var2.b.containsAll(r87Var.b)) {
            z2 = z;
        } else {
            r87 r87Var3 = t87Var.c;
            xs4 xs4Var = new xs4();
            if (r87Var3 == null) {
                no6.j("selector must not be null");
                return;
            }
            r87Var3.a();
            if (!r87Var3.b.isEmpty()) {
                xs4Var.a = new ArrayList(r87Var3.b);
            }
            xs4Var.f(r87Var.c());
            t87Var.c = xs4Var.g();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(s87 s87Var) {
        if (s87Var == null) {
            no6.j("callback must not be null");
            return;
        }
        b();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (((t87) arrayList.get(i)).b == s87Var) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            arrayList.remove(i);
            c().k();
        }
    }
}
