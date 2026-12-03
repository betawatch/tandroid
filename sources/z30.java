// default package

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class z30 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public z30(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = q00.f;
                break;
            default:
                this.d = b40.a;
                this.a = true;
                this.g = e40.H;
                this.b = context;
                break;
        }
    }

    public static void n(x54 x54Var) {
        z30 z30Var = new z30();
        z30Var.b = new kx2(z30Var, (byte) 0);
        z30Var.d = x54Var;
        int i = xgc.t0;
        z30Var.g = new be2(z30Var, (byte) 17);
        z30Var.f = ix2.r(i);
        z30Var.e = ds7.f(i);
        z30Var.c = new Handler(Looper.myLooper());
        if (z30Var.o(false)) {
            return;
        }
        ((ds7) z30Var.e).a((kx2) z30Var.b, ds7.N);
        ((Handler) z30Var.c).postDelayed((be2) z30Var.g, 1000L);
    }

    public final z30 a(aea aeaVar) {
        z30 z30Var;
        z30[] z30VarArr = (z30[]) this.e;
        aeaVar.getClass();
        l06 l06Var = (l06) this.c;
        cad b = z9f.b(l06Var, aeaVar);
        char c = b.a;
        l41 l41Var = (l41) this.b;
        l41Var.k(c);
        l41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = aeaVar.a();
            }
            l41Var.j();
            l41Var.l(str);
            l41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((cad) this.d) == b ? this : (z30VarArr == null || (z30Var = z30VarArr[b.ordinal()]) == null) ? new z30(l41Var, l06Var, b, z30VarArr) : z30Var;
    }

    public final ic3 b() {
        Context context = (Context) this.b;
        v2f.p(!this.a);
        this.a = true;
        if (((n17) this.d) == null) {
            this.d = new n17(new m30[0]);
        }
        j50 j50Var = (j50) this.f;
        ec3 ec3Var = (ec3) this.g;
        if (j50Var == null) {
            if (ec3Var == null) {
                this.g = new ec3(context);
            }
            if (((wk7) this.e) == null) {
                this.e = wk7.b;
            }
            c5d c5dVar = new c5d(context);
            q00 q00Var = context != null ? null : (q00) this.c;
            Context context2 = (Context) c5dVar.b;
            if (context2 == null) {
                c5dVar.e = q00Var;
            }
            ec3 ec3Var2 = (ec3) this.g;
            c5dVar.c = ec3Var2;
            c5dVar.d = (wk7) this.e;
            if (ec3Var2 == null) {
                c5dVar.c = new ec3(context2);
            }
            this.f = new j50(c5dVar);
        } else {
            v2f.p(ec3Var == null);
            v2f.p(((wk7) this.e) == null);
        }
        return new ic3(this);
    }

    public final void c(aea aeaVar, int i) {
        l41 l41Var = (l41) this.b;
        aeaVar.getClass();
        int ordinal = ((cad) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!l41Var.b) {
                l41Var.k(',');
            }
            l41Var.j();
            return;
        }
        if (ordinal == 2) {
            if (l41Var.b) {
                this.a = true;
                l41Var.j();
                return;
            }
            if (i % 2 == 0) {
                l41Var.k(',');
                l41Var.j();
            } else {
                l41Var.k(':');
                l41Var.m();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!l41Var.b) {
                l41Var.k(',');
            }
            l41Var.j();
            wld.a((l06) this.c, aeaVar);
            k(aeaVar.g(i));
            l41Var.k(':');
            l41Var.m();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            l41Var.k(',');
            l41Var.m();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((xk1) ((l41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((xk1) ((l41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(aea aeaVar, int i, long j) {
        aeaVar.getClass();
        c(aeaVar, i);
        e(j);
    }

    public final void g() {
        ((xk1) ((l41) this.b).c).c("null");
    }

    public final void h(aea aeaVar, int i, c16 c16Var, Object obj) {
        aeaVar.getClass();
        c16Var.getClass();
        aeaVar.getClass();
        c16Var.getClass();
        c(aeaVar, i);
        if (c16Var.d().c()) {
            j(c16Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(c16Var, obj);
        }
    }

    public final void i(aea aeaVar, int i, c16 c16Var, Object obj) {
        aeaVar.getClass();
        c16Var.getClass();
        c(aeaVar, i);
        j(c16Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(c16 c16Var, Object obj) {
        String str;
        c16Var.getClass();
        no3 no3Var = ((l06) this.c).a;
        int ordinal = ((yj2) no3Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                h5f e = c16Var.d().e();
                if (ov5.a(e, pjb.b) || ov5.a(e, pjb.e)) {
                    aea d = c16Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) no3Var.b;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof m06) {
                            str = ((m06) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = c16Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    c16Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new pr2();
            }
        }
        str = null;
        if (str != null) {
        }
        c16Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((l41) this.b).l(str);
    }

    public final void l(aea aeaVar) {
        aeaVar.getClass();
        cad cadVar = (cad) this.d;
        l41 l41Var = (l41) this.b;
        l41Var.b = false;
        l41Var.k(cadVar.b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (this.a) {
            return false;
        }
        if (!((ix2) this.f).h && !z) {
            return false;
        }
        ds7 ds7Var = (ds7) this.e;
        if (ds7Var != null) {
            ds7Var.n((kx2) this.b, ds7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((be2) this.g);
        }
        this.a = true;
        x54 x54Var = (x54) this.d;
        LaunchActivity launchActivity = (LaunchActivity) x54Var.b;
        Intent intent = (Intent) x54Var.c;
        String str = LaunchActivity.C1;
        launchActivity.V(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(aea aeaVar) {
        return false;
    }

    public z30(l41 l41Var, l06 l06Var, cad cadVar, z30[] z30VarArr) {
        this.b = l41Var;
        this.c = l06Var;
        this.d = cadVar;
        this.e = z30VarArr;
        int ordinal = cadVar.ordinal();
        if (z30VarArr != null) {
            z30 z30Var = z30VarArr[ordinal];
            if (z30Var == null && z30Var == this) {
                return;
            }
            z30VarArr[ordinal] = this;
        }
    }
}
