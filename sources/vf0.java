// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf0 implements axc, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf0 b;

    public /* synthetic */ vf0(xf0 xf0Var, byte b) {
        this.a = b;
        this.b = xf0Var;
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yrc yrcVar = (yrc) obj;
        final View view = (View) obj2;
        final xf0 xf0Var = this.b;
        if (xf0Var.c.h(yrcVar)) {
            return;
        }
        int i = yrcVar.d;
        if (i == 2 || yrcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", xf0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            xf0Var.presentFragment(new wx1(bundle));
            return;
        }
        final byte b = 1;
        if (i == 1) {
            xf0Var.r = !xf0Var.r;
            xf0Var.b.j3.O(true);
            xf0Var.g0(true);
            return;
        }
        if (i == 6) {
            s71 s71Var = xf0Var.c;
            xf0Var.s = true;
            s71Var.h = true;
            xf0Var.b.j3.O(true);
            xf0Var.g0(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            s71 s71Var2 = xf0Var.c;
            xf0Var.s = false;
            s71Var2.h = false;
            xf0Var.b.j3.O(true);
            xf0Var.g0(true);
            return;
        }
        if (i == 3) {
            xf0Var.x = (byte) 0;
            xf0Var.b.j3.O(true);
            xf0Var.g0(true);
            return;
        }
        if (i == 4) {
            xf0Var.x = (byte) 1;
            xf0Var.b.j3.O(true);
            xf0Var.g0(true);
            return;
        }
        if (i == 5) {
            xf0Var.x = (byte) 2;
            xf0Var.b.j3.O(true);
            xf0Var.g0(true);
        } else {
            if (i == 8) {
                el.x(xf0Var.getParentActivity(), uo6.M0(2131752766, null), uo6.M0(2131752768, null), xf0Var.I, new cl() { // from class: wf0
                    @Override // cl
                    public final void B(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        xf0 xf0Var2 = xf0Var;
                        switch (b3) {
                            case 0:
                                xf0Var2.I = i2;
                                ((w3c) view2).w(uo6.Q(i2), true);
                                xf0Var2.g0(true);
                                break;
                            default:
                                xf0Var2.J = i2;
                                ((w3c) view2).w(uo6.Q(i2), true);
                                xf0Var2.g0(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                el.x(xf0Var.getParentActivity(), uo6.M0(2131752769, null), uo6.M0(2131752768, null), xf0Var.J, new cl() { // from class: wf0
                    @Override // cl
                    public final void B(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        xf0 xf0Var2 = xf0Var;
                        switch (b3) {
                            case 0:
                                xf0Var2.I = i2;
                                ((w3c) view2).w(uo6.Q(i2), true);
                                xf0Var2.g0(true);
                                break;
                            default:
                                xf0Var2.J = i2;
                                ((w3c) view2).w(uo6.Q(i2), true);
                                xf0Var2.g0(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !xf0Var.w;
                xf0Var.w = z;
                ((a4c) view).setChecked(z);
                xf0Var.g0(true);
            }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        xf0 xf0Var = this.b;
        switch (b) {
            case 1:
                xf0Var.j0();
                break;
            default:
                xf0Var.finishFragment();
                break;
        }
    }
}
