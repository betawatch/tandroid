// default package

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf0 implements iyc, we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf0 b;

    public /* synthetic */ vf0(xf0 xf0Var, byte b) {
        this.a = b;
        this.b = xf0Var;
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        htc htcVar = (htc) obj;
        final View view = (View) obj2;
        final xf0 xf0Var = this.b;
        if (xf0Var.c.h(htcVar)) {
            return;
        }
        int i = htcVar.d;
        if (i == 2 || htcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", xf0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            xf0Var.presentFragment(new yx1(bundle));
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
            u71 u71Var = xf0Var.c;
            xf0Var.s = true;
            u71Var.h = true;
            xf0Var.b.j3.O(true);
            xf0Var.g0(true);
            return;
        }
        final byte b2 = 0;
        if (i == 7) {
            u71 u71Var2 = xf0Var.c;
            xf0Var.s = false;
            u71Var2.h = false;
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
                el.x(xf0Var.getParentActivity(), xo6.M0(2131752766, null), xo6.M0(2131752768, null), xf0Var.I, new cl() { // from class: wf0
                    @Override // cl
                    public final void B(int i2, int i3, boolean z) {
                        byte b3 = b2;
                        View view2 = view;
                        xf0 xf0Var2 = xf0Var;
                        switch (b3) {
                            case 0:
                                xf0Var2.I = i2;
                                ((c5c) view2).w(xo6.Q(i2), true);
                                xf0Var2.g0(true);
                                break;
                            default:
                                xf0Var2.J = i2;
                                ((c5c) view2).w(xo6.Q(i2), true);
                                xf0Var2.g0(true);
                                break;
                        }
                    }
                });
                return;
            }
            if (i == 9) {
                el.x(xf0Var.getParentActivity(), xo6.M0(2131752769, null), xo6.M0(2131752768, null), xf0Var.J, new cl() { // from class: wf0
                    @Override // cl
                    public final void B(int i2, int i3, boolean z) {
                        byte b3 = b;
                        View view2 = view;
                        xf0 xf0Var2 = xf0Var;
                        switch (b3) {
                            case 0:
                                xf0Var2.I = i2;
                                ((c5c) view2).w(xo6.Q(i2), true);
                                xf0Var2.g0(true);
                                break;
                            default:
                                xf0Var2.J = i2;
                                ((c5c) view2).w(xo6.Q(i2), true);
                                xf0Var2.g0(true);
                                break;
                        }
                    }
                });
            } else if (i == 10) {
                boolean z = !xf0Var.w;
                xf0Var.w = z;
                ((g5c) view).setChecked(z);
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
