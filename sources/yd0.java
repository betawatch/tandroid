// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd0 implements oic, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ae0 b;

    public /* synthetic */ yd0(ae0 ae0Var, byte b) {
        this.a = b;
        this.b = ae0Var;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cec cecVar = (cec) obj;
        final View view = (View) obj2;
        final ae0 ae0Var = this.b;
        if (ae0Var.c.h(cecVar)) {
            return;
        }
        int i = cecVar.d;
        if (i == 2 || cecVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", ae0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            ae0Var.presentFragment(new bw1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            ae0Var.r = !ae0Var.r;
            ae0Var.b.g3.O(true);
            ae0Var.Z(true);
            return;
        }
        if (i == 6) {
            s51 s51Var = ae0Var.c;
            ae0Var.s = true;
            s51Var.h = true;
            ae0Var.b.g3.O(true);
            ae0Var.Z(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            s51 s51Var2 = ae0Var.c;
            ae0Var.s = false;
            s51Var2.h = false;
            ae0Var.b.g3.O(true);
            ae0Var.Z(true);
            return;
        }
        if (i == 3) {
            ae0Var.x = (byte) 0;
            ae0Var.b.g3.O(true);
            ae0Var.Z(true);
            return;
        }
        if (i == 4) {
            ae0Var.x = (byte) 1;
            ae0Var.b.g3.O(true);
            ae0Var.Z(true);
            return;
        }
        if (i == 5) {
            ae0Var.x = (byte) 2;
            ae0Var.b.g3.O(true);
            ae0Var.Z(true);
        } else {
            if (i == 8) {
                qj.x(ae0Var.getParentActivity(), pf6.M0(2131752796, null), pf6.M0(2131752798, null), ae0Var.F, new oj() { // from class: zd0
                    @Override // oj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        ae0 ae0Var2 = ae0Var;
                        switch (b3) {
                            case 0:
                                ae0Var2.F = i2;
                                ((qqb) view2).w(pf6.Q(i2), true);
                                ae0Var2.Z(true);
                                break;
                            default:
                                ae0Var2.G = i2;
                                ((qqb) view2).w(pf6.Q(i2), true);
                                ae0Var2.Z(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                qj.x(ae0Var.getParentActivity(), pf6.M0(2131752799, null), pf6.M0(2131752798, null), ae0Var.G, new oj() { // from class: zd0
                    @Override // oj
                    public final void y(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        ae0 ae0Var2 = ae0Var;
                        switch (b3) {
                            case 0:
                                ae0Var2.F = i2;
                                ((qqb) view2).w(pf6.Q(i2), true);
                                ae0Var2.Z(true);
                                break;
                            default:
                                ae0Var2.G = i2;
                                ((qqb) view2).w(pf6.Q(i2), true);
                                ae0Var2.Z(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !ae0Var.w;
                ae0Var.w = z;
                ((uqb) view).setChecked(z);
                ae0Var.Z(true);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ae0 ae0Var = this.b;
        switch (b) {
            case 1:
                ae0Var.c0();
                break;
            default:
                ae0Var.finishFragment();
                break;
        }
    }
}
