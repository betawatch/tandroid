// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd0 implements dkc, nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be0 b;

    public /* synthetic */ zd0(be0 be0Var, byte b) {
        this.a = b;
        this.b = be0Var;
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        rfc rfcVar = (rfc) obj;
        final View view = (View) obj2;
        final be0 be0Var = this.b;
        if (be0Var.c.h(rfcVar)) {
            return;
        }
        int i = rfcVar.d;
        if (i == 2 || rfcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", be0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            be0Var.presentFragment(new bw1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            be0Var.r = !be0Var.r;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        if (i == 6) {
            t51 t51Var = be0Var.c;
            be0Var.s = true;
            t51Var.h = true;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            t51 t51Var2 = be0Var.c;
            be0Var.s = false;
            t51Var2.h = false;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        if (i == 3) {
            be0Var.x = (byte) 0;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        if (i == 4) {
            be0Var.x = (byte) 1;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
            return;
        }
        if (i == 5) {
            be0Var.x = (byte) 2;
            be0Var.b.g3.O(true);
            be0Var.Z(true);
        } else {
            if (i == 8) {
                rj.x(be0Var.getParentActivity(), ag6.M0(2131752796, null), ag6.M0(2131752798, null), be0Var.F, new pj() { // from class: ae0
                    @Override // pj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        be0 be0Var2 = be0Var;
                        switch (b3) {
                            case 0:
                                be0Var2.F = i2;
                                ((dsb) view2).w(ag6.Q(i2), true);
                                be0Var2.Z(true);
                                break;
                            default:
                                be0Var2.G = i2;
                                ((dsb) view2).w(ag6.Q(i2), true);
                                be0Var2.Z(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                rj.x(be0Var.getParentActivity(), ag6.M0(2131752799, null), ag6.M0(2131752798, null), be0Var.G, new pj() { // from class: ae0
                    @Override // pj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        be0 be0Var2 = be0Var;
                        switch (b3) {
                            case 0:
                                be0Var2.F = i2;
                                ((dsb) view2).w(ag6.Q(i2), true);
                                be0Var2.Z(true);
                                break;
                            default:
                                be0Var2.G = i2;
                                ((dsb) view2).w(ag6.Q(i2), true);
                                be0Var2.Z(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !be0Var.w;
                be0Var.w = z;
                ((hsb) view).setChecked(z);
                be0Var.Z(true);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        be0 be0Var = this.b;
        switch (b) {
            case 1:
                be0Var.c0();
                break;
            default:
                be0Var.finishFragment();
                break;
        }
    }
}
