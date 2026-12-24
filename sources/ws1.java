// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ws1 extends tef {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ws1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tef
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj;
                zv1Var.O9 = !z;
                if (z) {
                    if (zv1Var.z9 != null) {
                        zv1Var.Dc(0.0f);
                        zv1Var.z9 = null;
                    }
                    zv1Var.A9 = false;
                    zv1Var.G9 = false;
                    st1 st1Var = zv1Var.I9;
                    if (st1Var != null) {
                        bm.r(st1Var.I);
                        st1Var.a();
                    }
                }
                zv1Var.id();
                break;
            case 1:
                bd7 bd7Var = (bd7) obj;
                vc7 vc7Var = bd7Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bd7Var.s;
                hd7 hd7Var = bd7Var.d0;
                if (hd7Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (vc7Var.v - vc7Var.u <= pk7.u1(hd7Var.x).n4.c2.f()) {
                        xyb xybVar = vc7Var.W;
                        fc7 a = bd7Var.a(xybVar != null ? ((yd2) xybVar).getMessageObject() : null);
                        jc7 jc7Var = hd7Var.d;
                        if (jc7Var.d == null) {
                            int i = vc7Var.u;
                            jc7Var.e = i;
                            int i2 = vc7Var.v;
                            jc7Var.f = i2;
                            jc7Var.d = ov1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(bd7Var.J);
                            break;
                        }
                    } else {
                        bd7Var.f();
                        break;
                    }
                }
                break;
            default:
                vg8 vg8Var = (vg8) obj;
                rg8 rg8Var = vg8Var.r1;
                boolean w = vg8Var.l0.W.w();
                qob qobVar = ((hob) rg8Var).d;
                qobVar.j1 = w;
                qobVar.U();
                break;
        }
    }

    @Override // tef
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                zv1 zv1Var = (zv1) this.b;
                aVar = ((e) zv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) zv1Var).actionBar;
                    if (aVar2.C()) {
                        zv1Var.K5(false);
                    }
                }
                zv1Var.h6();
                zv1Var.O3.j(58, 0L, null);
                break;
        }
    }
}
