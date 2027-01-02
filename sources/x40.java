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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class x40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public x40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = k10.f;
                break;
            default:
                this.d = z40.a;
                this.a = true;
                this.g = d50.H;
                this.b = context;
                break;
        }
    }

    public static void n(ju3 ju3Var) {
        x40 x40Var = new x40();
        x40Var.b = new yu2(x40Var, (byte) 0);
        x40Var.d = ju3Var;
        int i = yhf.w0;
        x40Var.g = new w82(x40Var, (byte) 19);
        x40Var.f = wu2.r(i);
        x40Var.e = jq7.f(i);
        x40Var.c = new Handler(Looper.myLooper());
        if (x40Var.o(false)) {
            return;
        }
        ((jq7) x40Var.e).a((yu2) x40Var.b, jq7.N);
        ((Handler) x40Var.c).postDelayed((w82) x40Var.g, 1000L);
    }

    public final x40 a(u7a u7aVar) {
        x40 x40Var;
        x40[] x40VarArr = (x40[]) this.e;
        u7aVar.getClass();
        ay5 ay5Var = (ay5) this.c;
        kcg b = bgi.b(ay5Var, u7aVar);
        char c = b.a;
        n41 n41Var = (n41) this.b;
        n41Var.u(c);
        n41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = u7aVar.a();
            }
            n41Var.t();
            n41Var.v(str);
            n41Var.u(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((kcg) this.d) == b ? this : (x40VarArr == null || (x40Var = x40VarArr[b.ordinal()]) == null) ? new x40(n41Var, ay5Var, b, x40VarArr) : x40Var;
    }

    public final y93 b() {
        Context context = (Context) this.b;
        d7i.q(!this.a);
        this.a = true;
        if (((qg2) this.d) == null) {
            this.d = new qg2(new k40[0]);
        }
        j60 j60Var = (j60) this.f;
        u93 u93Var = (u93) this.g;
        if (j60Var == null) {
            if (u93Var == null) {
                this.g = new u93(context);
            }
            if (((hjh) this.e) == null) {
                this.e = hjh.b;
            }
            m7g m7gVar = new m7g(context);
            k10 k10Var = context != null ? null : (k10) this.c;
            Context context2 = (Context) m7gVar.b;
            if (context2 == null) {
                m7gVar.e = k10Var;
            }
            u93 u93Var2 = (u93) this.g;
            m7gVar.c = u93Var2;
            m7gVar.d = (hjh) this.e;
            if (u93Var2 == null) {
                m7gVar.c = new u93(context2);
            }
            this.f = new j60(m7gVar);
        } else {
            d7i.q(u93Var == null);
            d7i.q(((hjh) this.e) == null);
        }
        return new y93(this);
    }

    public final void c(u7a u7aVar, int i) {
        n41 n41Var = (n41) this.b;
        u7aVar.getClass();
        int ordinal = ((kcg) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!n41Var.b) {
                n41Var.u(',');
            }
            n41Var.t();
            return;
        }
        if (ordinal == 2) {
            if (n41Var.b) {
                this.a = true;
                n41Var.t();
                return;
            }
            if (i % 2 == 0) {
                n41Var.u(',');
                n41Var.t();
            } else {
                n41Var.u(':');
                n41Var.A();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!n41Var.b) {
                n41Var.u(',');
            }
            n41Var.t();
            cog.a((ay5) this.c, u7aVar);
            k(u7aVar.g(i));
            n41Var.u(':');
            n41Var.A();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            n41Var.u(',');
            n41Var.A();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((mk1) ((n41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((mk1) ((n41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(u7a u7aVar, int i, long j) {
        u7aVar.getClass();
        c(u7aVar, i);
        e(j);
    }

    public final void g() {
        ((mk1) ((n41) this.b).c).c("null");
    }

    public final void h(u7a u7aVar, int i, ry5 ry5Var, Object obj) {
        u7aVar.getClass();
        ry5Var.getClass();
        u7aVar.getClass();
        ry5Var.getClass();
        c(u7aVar, i);
        if (ry5Var.d().c()) {
            j(ry5Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(ry5Var, obj);
        }
    }

    public final void i(u7a u7aVar, int i, ry5 ry5Var, Object obj) {
        u7aVar.getClass();
        ry5Var.getClass();
        c(u7aVar, i);
        j(ry5Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(ry5 ry5Var, Object obj) {
        String str;
        ry5Var.getClass();
        qg2 qg2Var = ((ay5) this.c).a;
        int ordinal = ((wh2) qg2Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                lai e = ry5Var.d().e();
                if (mt5.a(e, hbb.b) || mt5.a(e, hbb.e)) {
                    u7a d = ry5Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) qg2Var.c;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof by5) {
                            str = ((by5) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = ry5Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    ry5Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new kp2();
            }
        }
        str = null;
        if (str != null) {
        }
        ry5Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((n41) this.b).v(str);
    }

    public final void l(u7a u7aVar) {
        u7aVar.getClass();
        kcg kcgVar = (kcg) this.d;
        n41 n41Var = (n41) this.b;
        n41Var.b = false;
        n41Var.u(kcgVar.b);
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
        if (!((wu2) this.f).h && !z) {
            return false;
        }
        jq7 jq7Var = (jq7) this.e;
        if (jq7Var != null) {
            jq7Var.n((yu2) this.b, jq7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((w82) this.g);
        }
        this.a = true;
        ju3 ju3Var = (ju3) this.d;
        LaunchActivity launchActivity = (LaunchActivity) ju3Var.b;
        Intent intent = (Intent) ju3Var.c;
        String str = LaunchActivity.I1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(u7a u7aVar) {
        return false;
    }

    public x40(n41 n41Var, ay5 ay5Var, kcg kcgVar, x40[] x40VarArr) {
        this.b = n41Var;
        this.c = ay5Var;
        this.d = kcgVar;
        this.e = x40VarArr;
        int ordinal = kcgVar.ordinal();
        if (x40VarArr != null) {
            x40 x40Var = x40VarArr[ordinal];
            if (x40Var == null && x40Var == this) {
                return;
            }
            x40VarArr[ordinal] = this;
        }
    }
}
