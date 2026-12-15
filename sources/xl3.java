// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xl3 {
    public final /* synthetic */ om3 a;

    public xl3(om3 om3Var) {
        this.a = om3Var;
    }

    public final long a() {
        om3 om3Var = this.a;
        gl3 gl3Var = om3Var.H3;
        if (gl3Var == null || !(gl3Var.getFragment() instanceof bac)) {
            return 0L;
        }
        return -((bac) om3Var.H3.getFragment()).a;
    }

    public final void b() {
        om3 om3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
        d6a d6aVar = om3Var.D0.e0;
        boolean z = d6aVar.O;
        de deVar = alertDialog$Builder.a;
        if (z && d6aVar.O()) {
            deVar.S = ii6.M0(2131752018, null);
            d6a d6aVar2 = om3Var.D0.e0;
            ArrayList arrayList = d6aVar2.O ? d6aVar2.w0 : d6aVar2.v0;
            final byte b = 0;
            deVar.U = ii6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(ii6.M0(2131752060, null), new vd(this) { // from class: wl3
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
                                d6a d6aVar3 = vl3Var.e0;
                                d6aVar3.k0.c();
                                d6aVar3.K.clear();
                                d6aVar3.f();
                                break;
                            } else {
                                vl3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            deVar.S = ii6.M0(2131752015, null);
            deVar.U = ii6.M0(2131752020, null);
            final byte b2 = 1;
            alertDialog$Builder.j(ii6.M0(2131752058, null), new vd(this) { // from class: wl3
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
                                d6a d6aVar3 = vl3Var.e0;
                                d6aVar3.k0.c();
                                d6aVar3.K.clear();
                                d6aVar3.f();
                                break;
                            } else {
                                vl3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        om3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            gzb.X(textView, eyb.k7, om3Var.getResourceProvider());
        }
    }

    public final void c() {
        vl3 vl3Var = this.a.D0;
        if (vl3Var != null) {
            if9 if9Var = vl3Var.g0;
            int i = vl3Var.U0;
            if9Var.b(i > 0 ? i + 1 : 0);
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
