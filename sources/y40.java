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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class y40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public y40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = l10.f;
                break;
            default:
                this.d = a50.a;
                this.a = true;
                this.g = e50.H;
                this.b = context;
                break;
        }
    }

    public static void n(sv3 sv3Var) {
        y40 y40Var = new y40();
        y40Var.b = new wv2(y40Var, (byte) 0);
        y40Var.d = sv3Var;
        int i = zhf.w0;
        y40Var.g = new p92(y40Var, (byte) 19);
        y40Var.f = uv2.r(i);
        y40Var.e = ws7.f(i);
        y40Var.c = new Handler(Looper.myLooper());
        if (y40Var.o(false)) {
            return;
        }
        ((ws7) y40Var.e).a((wv2) y40Var.b, ws7.N);
        ((Handler) y40Var.c).postDelayed((p92) y40Var.g, 1000L);
    }

    public final y40 a(hca hcaVar) {
        y40 y40Var;
        y40[] y40VarArr = (y40[]) this.e;
        hcaVar.getClass();
        c06 c06Var = (c06) this.c;
        ncg b = dfi.b(c06Var, hcaVar);
        char c = b.a;
        t41 t41Var = (t41) this.b;
        t41Var.o(c);
        t41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = hcaVar.a();
            }
            t41Var.n();
            t41Var.p(str);
            t41Var.o(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        return ((ncg) this.d) == b ? this : (y40VarArr == null || (y40Var = y40VarArr[b.ordinal()]) == null) ? new y40(t41Var, c06Var, b, y40VarArr) : y40Var;
    }

    public final db3 b() {
        Context context = (Context) this.b;
        a7i.q(!this.a);
        this.a = true;
        if (((oh2) this.d) == null) {
            this.d = new oh2(new l40[0]);
        }
        k60 k60Var = (k60) this.f;
        za3 za3Var = (za3) this.g;
        if (k60Var == null) {
            if (za3Var == null) {
                this.g = new za3(context);
            }
            if (((ojh) this.e) == null) {
                this.e = ojh.b;
            }
            r7g r7gVar = new r7g();
            r7gVar.a = context != null ? context.getApplicationContext() : null;
            r7gVar.c = ojh.b;
            if (context == null) {
                r7gVar.d = l10.f;
            }
            l10 l10Var = context == null ? (l10) this.c : null;
            Context context2 = (Context) r7gVar.a;
            if (context2 == null) {
                r7gVar.d = l10Var;
            }
            za3 za3Var2 = (za3) this.g;
            r7gVar.b = za3Var2;
            r7gVar.c = (ojh) this.e;
            if (za3Var2 == null) {
                r7gVar.b = new za3(context2);
            }
            this.f = new k60(r7gVar);
        } else {
            a7i.q(za3Var == null);
            a7i.q(((ojh) this.e) == null);
        }
        return new db3(this);
    }

    public final void c(hca hcaVar, int i) {
        t41 t41Var = (t41) this.b;
        hcaVar.getClass();
        int ordinal = ((ncg) this.d).ordinal();
        boolean z = true;
        if (ordinal == 1) {
            if (!t41Var.b) {
                t41Var.o(',');
            }
            t41Var.n();
            return;
        }
        if (ordinal == 2) {
            if (t41Var.b) {
                this.a = true;
                t41Var.n();
                return;
            }
            if (i % 2 == 0) {
                t41Var.o(',');
                t41Var.n();
            } else {
                t41Var.o(':');
                t41Var.q();
                z = false;
            }
            this.a = z;
            return;
        }
        if (ordinal != 3) {
            if (!t41Var.b) {
                t41Var.o(',');
            }
            t41Var.n();
            iog.a((c06) this.c, hcaVar);
            k(hcaVar.g(i));
            t41Var.o(':');
            t41Var.q();
            return;
        }
        if (i == 0) {
            this.a = true;
        }
        if (i == 1) {
            t41Var.o(',');
            t41Var.q();
            this.a = false;
        }
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((tk1) ((t41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((tk1) ((t41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(hca hcaVar, int i, long j) {
        hcaVar.getClass();
        c(hcaVar, i);
        e(j);
    }

    public final void g() {
        ((tk1) ((t41) this.b).c).c("null");
    }

    public final void h(hca hcaVar, int i, t06 t06Var, Object obj) {
        hcaVar.getClass();
        t06Var.getClass();
        hcaVar.getClass();
        t06Var.getClass();
        c(hcaVar, i);
        if (t06Var.d().c()) {
            j(t06Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(t06Var, obj);
        }
    }

    public final void i(hca hcaVar, int i, t06 t06Var, Object obj) {
        hcaVar.getClass();
        t06Var.getClass();
        c(hcaVar, i);
        j(t06Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(t06 t06Var, Object obj) {
        String str;
        t06Var.getClass();
        oh2 oh2Var = ((c06) this.c).a;
        int ordinal = ((si2) oh2Var.d).ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                z8i e = t06Var.d().e();
                if (lv5.a(e, pgb.b) || lv5.a(e, pgb.e)) {
                    hca d = t06Var.d();
                    d.getClass();
                    Iterator it = d.getAnnotations().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str = (String) oh2Var.c;
                            break;
                        }
                        Annotation annotation = (Annotation) it.next();
                        if (annotation instanceof d06) {
                            str = ((d06) annotation).discriminator();
                            break;
                        }
                    }
                    if (str != null) {
                        String a = t06Var.d().a();
                        this.f = str;
                        this.g = a;
                    }
                    t06Var.b(this, obj);
                }
            } else if (ordinal != 2) {
                throw new gq2();
            }
        }
        str = null;
        if (str != null) {
        }
        t06Var.b(this, obj);
    }

    public final void k(String str) {
        str.getClass();
        ((t41) this.b).p(str);
    }

    public final void l(hca hcaVar) {
        hcaVar.getClass();
        ncg ncgVar = (ncg) this.d;
        t41 t41Var = (t41) this.b;
        t41Var.b = false;
        t41Var.o(ncgVar.b);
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
        if (!((uv2) this.f).h && !z) {
            return false;
        }
        ws7 ws7Var = (ws7) this.e;
        if (ws7Var != null) {
            ws7Var.n((wv2) this.b, ws7.N);
        }
        Handler handler = (Handler) this.c;
        if (handler != null) {
            handler.removeCallbacks((p92) this.g);
        }
        this.a = true;
        sv3 sv3Var = (sv3) this.d;
        LaunchActivity launchActivity = (LaunchActivity) sv3Var.b;
        Intent intent = (Intent) sv3Var.c;
        String str = LaunchActivity.I1;
        launchActivity.W(intent, true, false, false, null, true, false);
        return true;
    }

    public final boolean p(hca hcaVar) {
        return false;
    }

    public y40(t41 t41Var, c06 c06Var, ncg ncgVar, y40[] y40VarArr) {
        this.b = t41Var;
        this.c = c06Var;
        this.d = ncgVar;
        this.e = y40VarArr;
        int ordinal = ncgVar.ordinal();
        if (y40VarArr != null) {
            y40 y40Var = y40VarArr[ordinal];
            if (y40Var == null && y40Var == this) {
                return;
            }
            y40VarArr[ordinal] = this;
        }
    }
}
