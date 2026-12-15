// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xl3 {
    public final /* synthetic */ om3 a;

    public xl3(om3 om3Var) {
        this.a = om3Var;
    }

    public final long a() {
        om3 om3Var = this.a;
        gl3 gl3Var = om3Var.H3;
        if (gl3Var == null || !(gl3Var.getFragment() instanceof dac)) {
            return 0L;
        }
        return -((dac) om3Var.H3.getFragment()).a;
    }

    public final void b() {
        om3 om3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
        f6a f6aVar = om3Var.D0.e0;
        boolean z = f6aVar.O;
        de deVar = alertDialog$Builder.a;
        if (z && f6aVar.O()) {
            deVar.S = ki6.M0(2131752018, null);
            f6a f6aVar2 = om3Var.D0.e0;
            ArrayList arrayList = f6aVar2.O ? f6aVar2.w0 : f6aVar2.v0;
            final byte b = 0;
            deVar.U = ki6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(ki6.M0(2131752060, null), new vd(this) { // from class: wl3
                public final /* synthetic */ xl3 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar2, int i) {
                    byte b2 = b;
                    xl3 xl3Var = this.b;
                    switch (b2) {
                        case 0:
                            xl3Var.a.D0.e0.E();
                            break;
                        default:
                            om3 om3Var2 = xl3Var.a;
                            boolean O = om3Var2.D0.e0.O();
                            vl3 vl3Var = om3Var2.D0;
                            if (!O) {
                                f6a f6aVar3 = vl3Var.e0;
                                f6aVar3.k0.c();
                                f6aVar3.K.clear();
                                f6aVar3.f();
                                break;
                            } else {
                                vl3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            deVar.S = ki6.M0(2131752015, null);
            deVar.U = ki6.M0(2131752020, null);
            final byte b2 = 1;
            alertDialog$Builder.j(ki6.M0(2131752058, null), new vd(this) { // from class: wl3
                public final /* synthetic */ xl3 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar2, int i) {
                    byte b22 = b2;
                    xl3 xl3Var = this.b;
                    switch (b22) {
                        case 0:
                            xl3Var.a.D0.e0.E();
                            break;
                        default:
                            om3 om3Var2 = xl3Var.a;
                            boolean O = om3Var2.D0.e0.O();
                            vl3 vl3Var = om3Var2.D0;
                            if (!O) {
                                f6a f6aVar3 = vl3Var.e0;
                                f6aVar3.k0.c();
                                f6aVar3.K.clear();
                                f6aVar3.f();
                                break;
                            } else {
                                vl3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        om3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            izb.X(textView, gyb.k7, om3Var.getResourceProvider());
        }
    }

    public final void c() {
        vl3 vl3Var = this.a.D0;
        if (vl3Var != null) {
            kf9 kf9Var = vl3Var.g0;
            int i = vl3Var.U0;
            kf9Var.b(i > 0 ? i + 1 : 0);
            vl3Var.U0 = vl3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        om3 om3Var = this.a;
        if (om3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (om3Var.l2 && om3Var.m2) {
            vl3 vl3Var = om3Var.D0;
            if (vl3Var.c0 != null) {
                if (z || vl3Var.e0.b() != 0) {
                    om3Var.D0.c0.e(true, z2);
                } else {
                    om3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && om3Var.D0.e0.b() == 0) {
            vl3 vl3Var2 = om3Var.D0;
            vl3Var2.g0.a();
            vl3Var2.b0.invalidate();
            vl3Var2.U0 = 0;
        }
    }
}
