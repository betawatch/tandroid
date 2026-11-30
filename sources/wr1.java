// default package

import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class wr1 extends s4f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wr1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s4f
    public final void a(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                cv1Var.M9 = !z;
                if (z) {
                    if (cv1Var.x9 != null) {
                        cv1Var.Ac(0.0f);
                        cv1Var.x9 = null;
                    }
                    cv1Var.y9 = false;
                    cv1Var.E9 = false;
                    us1 us1Var = cv1Var.G9;
                    if (us1Var != null) {
                        hl.r(us1Var.I);
                        us1Var.a();
                    }
                }
                cv1Var.cd();
                break;
            case 1:
                v77 v77Var = (v77) obj;
                p77 p77Var = v77Var.e;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v77Var.s;
                b87 b87Var = v77Var.d0;
                if (b87Var.s) {
                    if (!z) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b > 0.0f) {
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
                            break;
                        }
                    } else if (p77Var.v - p77Var.u <= ef7.s1(b87Var.x).l4.W1.f()) {
                        fqb fqbVar = p77Var.W;
                        a77 a = v77Var.a(fqbVar != null ? ((fc2) fqbVar).getMessageObject() : null);
                        e77 e77Var = b87Var.d;
                        if (e77Var.d == null) {
                            int i = p77Var.u;
                            e77Var.e = i;
                            int i2 = p77Var.v;
                            e77Var.f = i2;
                            e77Var.d = ru1.b(i, i2, a);
                            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(v77Var.J);
                            break;
                        }
                    } else {
                        v77Var.f();
                        break;
                    }
                }
                break;
            default:
                t98 t98Var = (t98) obj;
                p98 p98Var = t98Var.G1;
                boolean w = t98Var.A0.W.w();
                jgb jgbVar = ((agb) p98Var).d;
                jgbVar.j1 = w;
                jgbVar.U();
                break;
        }
    }

    @Override // s4f
    public final void b() {
        a aVar;
        a aVar2;
        switch (this.a) {
            case 0:
                cv1 cv1Var = (cv1) this.b;
                aVar = ((e) cv1Var).actionBar;
                if (aVar != null) {
                    aVar2 = ((e) cv1Var).actionBar;
                    if (aVar2.y()) {
                        cv1Var.K5(false);
                    }
                }
                cv1Var.h6();
                cv1Var.N3.j(58, 0L, null);
                break;
        }
    }
}
