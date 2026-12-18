// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vt1 extends anf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // anf
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zw1 zw1Var = (zw1) obj;
                zw1Var.Q9 = !z;
                if (z) {
                    if (zw1Var.B9 != null) {
                        zw1Var.Hc(0.0f);
                        zw1Var.B9 = null;
                    }
                    zw1Var.C9 = false;
                    zw1Var.I9 = false;
                    ru1 ru1Var = zw1Var.K9;
                    if (ru1Var != null) {
                        cm.r(ru1Var.L);
                        ru1Var.a();
                    }
                }
                zw1Var.ld();
                break;
            case 1:
                ph7 ph7Var = (ph7) obj;
                jh7 jh7Var = ph7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ph7Var.s;
                vh7 vh7Var = ph7Var.g0;
                if (vh7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (jh7Var.v - jh7Var.u <= ep7.s1(vh7Var.x).q4.X1.f()) {
                        r4c r4cVar = jh7Var.W;
                        ug7 a = ph7Var.a(r4cVar != null ? ((bf2) r4cVar).getMessageObject() : null);
                        yg7 yg7Var = vh7Var.d;
                        if (yg7Var.d == null) {
                            int i = jh7Var.u;
                            yg7Var.e = i;
                            int i2 = jh7Var.v;
                            yg7Var.f = i2;
                            yg7Var.d = ow1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(ph7Var.M);
                            break;
                        }
                    } else {
                        ph7Var.f();
                        break;
                    }
                }
                break;
            default:
                xl8 xl8Var = (xl8) obj;
                tl8 tl8Var = xl8Var.u1;
                boolean w = xl8Var.o0.c0.w();
                kub kubVar = ((bub) tl8Var).d;
                kubVar.m1 = w;
                kubVar.U();
                break;
        }
    }

    @Override // anf
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                zw1 zw1Var = (zw1) this.b;
                aVar = ((e) zw1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) zw1Var).actionBar;
                    if (aVar2.B()) {
                        zw1Var.R5(false);
                    }
                }
                zw1Var.o6();
                zw1Var.Q3.j(58, 0L, null);
                break;
        }
    }
}
