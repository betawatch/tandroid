// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wr1 extends z2f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wr1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // z2f
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                cv1Var.L9 = !z;
                if (z) {
                    if (cv1Var.w9 != null) {
                        cv1Var.Ac(0.0f);
                        cv1Var.w9 = null;
                    }
                    cv1Var.x9 = false;
                    cv1Var.D9 = false;
                    us1 us1Var = cv1Var.F9;
                    if (us1Var != null) {
                        gl.r(us1Var.I);
                        us1Var.a();
                    }
                }
                cv1Var.cd();
                break;
            case 1:
                t67 t67Var = (t67) obj;
                n67 n67Var = t67Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t67Var.s;
                z67 z67Var = t67Var.d0;
                if (z67Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (n67Var.v - n67Var.u <= ce7.s1(z67Var.x).l4.V1.f()) {
                        xob xobVar = n67Var.W;
                        y57 a = t67Var.a(xobVar != null ? ((ec2) xobVar).getMessageObject() : null);
                        c67 c67Var = z67Var.d;
                        if (c67Var.d == null) {
                            int i = n67Var.u;
                            c67Var.e = i;
                            int i2 = n67Var.v;
                            c67Var.f = i2;
                            c67Var.d = ru1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(t67Var.J);
                            break;
                        }
                    } else {
                        t67Var.f();
                        break;
                    }
                }
                break;
            default:
                m88 m88Var = (m88) obj;
                i88 i88Var = m88Var.A1;
                boolean w = m88Var.u0.W.w();
                cfb cfbVar = ((teb) i88Var).d;
                cfbVar.j1 = w;
                cfbVar.U();
                break;
        }
    }

    @Override // z2f
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                cv1 cv1Var = (cv1) this.b;
                aVar = ((e) cv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) cv1Var).actionBar;
                    if (aVar2.z()) {
                        cv1Var.K5(false);
                    }
                }
                cv1Var.h6();
                cv1Var.N3.j(58, 0L, null);
                break;
        }
    }
}
