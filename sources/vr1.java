// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vr1 extends xdi {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vr1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xdi
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) obj;
                ku1Var.T9 = !z;
                if (z) {
                    if (ku1Var.E9 != null) {
                        ku1Var.Sc(0.0f);
                        ku1Var.E9 = null;
                    }
                    ku1Var.F9 = false;
                    ku1Var.L9 = false;
                    os1 os1Var = ku1Var.N9;
                    if (os1Var != null) {
                        pm.r(os1Var.L);
                        os1Var.a();
                    }
                }
                ku1Var.yd();
                break;
            case 1:
                f67 f67Var = (f67) obj;
                jt1 jt1Var = f67Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = f67Var.s;
                k67 k67Var = f67Var.g0;
                if (k67Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (jt1Var.v - jt1Var.u <= rd7.w1(k67Var.x).r4.f2.f()) {
                        lte lteVar = jt1Var.W;
                        n57 a = f67Var.a(lteVar != null ? ((nb2) lteVar).getMessageObject() : null);
                        r57 r57Var = k67Var.d;
                        if (r57Var.d == null) {
                            int i = jt1Var.u;
                            r57Var.e = i;
                            int i2 = jt1Var.v;
                            r57Var.f = i2;
                            r57Var.d = bu1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(f67Var.M);
                            break;
                        }
                    } else {
                        f67Var.f();
                        break;
                    }
                }
                break;
            default:
                f98 f98Var = (f98) obj;
                b98 b98Var = f98Var.u1;
                boolean w = f98Var.o0.c0.w();
                v9b v9bVar = ((n9b) b98Var).d;
                v9bVar.m1 = w;
                v9bVar.U();
                break;
        }
    }

    @Override // xdi
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                ku1 ku1Var = (ku1) this.b;
                aVar = ((e) ku1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) ku1Var).actionBar;
                    if (aVar2.D()) {
                        ku1Var.S5(false);
                    }
                }
                ku1Var.o6();
                ku1Var.R3.j(58, 0L, null);
                break;
        }
    }
}
