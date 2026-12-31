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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zz6 {
    public static t45 c;
    public final Context a;
    public final ArrayList b = new ArrayList();

    static {
        Log.isLoggable("AxMediaRouter", 3);
    }

    public zz6(Context context) {
        this.a = context;
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        une.b("The media router service must only be accessed on the application's main thread.");
    }

    public static t45 c() {
        t45 t45Var = c;
        if (t45Var != null) {
            return t45Var;
        }
        une.b("getGlobalRouter cannot be called when sGlobal is null");
        return null;
    }

    public static zz6 d(Context context) {
        if (context == null) {
            qf6.j("context must not be null");
            return null;
        }
        b();
        t45 t45Var = c;
        if (t45Var == null) {
            t45Var = new t45(context.getApplicationContext());
            c = t45Var;
        }
        ArrayList arrayList = t45Var.i;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                zz6 zz6Var = new zz6(context);
                arrayList.add(new WeakReference(zz6Var));
                return zz6Var;
            }
            zz6 zz6Var2 = (zz6) ((WeakReference) arrayList.get(size)).get();
            if (zz6Var2 == null) {
                arrayList.remove(size);
            } else if (zz6Var2.a == context) {
                return zz6Var2;
            }
        }
    }

    public static MediaSessionCompat$Token e() {
        t45 t45Var = c;
        if (t45Var == null) {
            return null;
        }
        oh2 oh2Var = t45Var.C;
        if (oh2Var != null) {
            f17 f17Var = (f17) oh2Var.b;
            if (f17Var != null) {
                return ((s07) f17Var.b).c;
            }
            return null;
        }
        f17 f17Var2 = t45Var.D;
        if (f17Var2 != null) {
            return ((s07) f17Var2.b).c;
        }
        return null;
    }

    public static xz6 f() {
        b();
        return c().e();
    }

    public static boolean g() {
        Bundle bundle;
        if (c == null) {
            return false;
        }
        b07 b07Var = c().u;
        return b07Var == null || (bundle = b07Var.e) == null || bundle.getBoolean("androidx.mediarouter.media.MediaRouterParams.ENABLE_GROUP_VOLUME_UX", true);
    }

    public static void i(b07 b07Var) {
        b();
        t45 c2 = c();
        b07 b07Var2 = c2.u;
        q45 q45Var = c2.a;
        c2.u = b07Var;
        boolean f = c2.f();
        by6 by6Var = c2.r;
        if (f) {
            if (by6Var == null) {
                by6 by6Var2 = new by6(c2.h, new ej4(c2, (byte) 5));
                c2.r = by6Var2;
                c2.a(by6Var2, true);
                c2.k();
                rg3 rg3Var = c2.c;
                ((Handler) rg3Var.d).post((js6) rg3Var.h);
            }
            if ((b07Var2 != null && b07Var2.d) != b07Var.d) {
                by6 by6Var3 = c2.r;
                by6Var3.h = c2.A;
                if (!by6Var3.b) {
                    by6Var3.b = true;
                    ((c1) by6Var3.e).sendEmptyMessage(2);
                }
            }
        } else if (by6Var != null) {
            wz6 d = c2.d(by6Var);
            if (d != null) {
                b();
                by6Var.f = null;
                by6Var.h(null);
                c2.m(d, null);
                q45Var.b(514, d);
                c2.l.remove(d);
            }
            c2.r = null;
            rg3 rg3Var2 = c2.c;
            ((Handler) rg3Var2.d).post((js6) rg3Var2.h);
        }
        q45Var.b(769, b07Var);
    }

    public static void j(int i) {
        if (i < 0 || i > 3) {
            qf6.j("Unsupported reason to unselect route");
            return;
        }
        b();
        t45 c2 = c();
        xz6 c3 = c2.c();
        if (c2.e() != c3) {
            c2.i(c3, i);
        }
    }

    public final void a(rz6 rz6Var, sz6 sz6Var, int i) {
        tz6 tz6Var;
        if (rz6Var == null) {
            qf6.j("selector must not be null");
            return;
        }
        if (sz6Var == null) {
            qf6.j("callback must not be null");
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
            } else if (((tz6) arrayList.get(i2)).b == sz6Var) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            tz6Var = new tz6(this, sz6Var);
            arrayList.add(tz6Var);
        } else {
            tz6Var = (tz6) arrayList.get(i2);
        }
        boolean z2 = true;
        if (i != tz6Var.d) {
            tz6Var.d = i;
            z = true;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if ((i & 1) != 0) {
            z = true;
        }
        tz6Var.e = elapsedRealtime;
        rz6 rz6Var2 = tz6Var.c;
        rz6Var2.a();
        rz6Var.a();
        if (rz6Var2.b.containsAll(rz6Var.b)) {
            z2 = z;
        } else {
            rz6 rz6Var3 = tz6Var.c;
            wc4 wc4Var = new wc4();
            if (rz6Var3 == null) {
                qf6.j("selector must not be null");
                return;
            }
            rz6Var3.a();
            if (!rz6Var3.b.isEmpty()) {
                wc4Var.a = new ArrayList(rz6Var3.b);
            }
            wc4Var.a(rz6Var.c());
            tz6Var.c = wc4Var.b();
        }
        if (z2) {
            c().k();
        }
    }

    public final void h(sz6 sz6Var) {
        if (sz6Var == null) {
            qf6.j("callback must not be null");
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
            } else if (((tz6) arrayList.get(i)).b == sz6Var) {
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
