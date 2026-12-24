// default package

import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wl3 {
    public final /* synthetic */ om3 a;

    public wl3(om3 om3Var) {
        this.a = om3Var;
    }

    public final long a() {
        om3 om3Var = this.a;
        fl3 fl3Var = om3Var.H3;
        if (fl3Var == null || !(fl3Var.getFragment() instanceof scc)) {
            return 0L;
        }
        return -((scc) om3Var.H3.getFragment()).a;
    }

    public final void b() {
        om3 om3Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(om3Var.getParentActivity());
        b8a b8aVar = om3Var.D0.e0;
        boolean z = b8aVar.O;
        de deVar = alertDialog$Builder.a;
        if (z && b8aVar.O()) {
            deVar.S = wi6.M0(2131752015, null);
            b8a b8aVar2 = om3Var.D0.e0;
            ArrayList arrayList = b8aVar2.O ? b8aVar2.w0 : b8aVar2.v0;
            final byte b = 0;
            deVar.U = wi6.G(arrayList != null ? arrayList.size() : 0, "ClearSearchAlertPartial", new Object[0]);
            alertDialog$Builder.j(wi6.M0(2131752057, null), new vd(this) { // from class: vl3
                public final /* synthetic */ wl3 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar2, int i) {
                    byte b2 = b;
                    wl3 wl3Var = this.b;
                    switch (b2) {
                        case 0:
                            wl3Var.a.D0.e0.E();
                            break;
                        default:
                            om3 om3Var2 = wl3Var.a;
                            boolean O = om3Var2.D0.e0.O();
                            ul3 ul3Var = om3Var2.D0;
                            if (!O) {
                                b8a b8aVar3 = ul3Var.e0;
                                b8aVar3.k0.c();
                                b8aVar3.K.clear();
                                b8aVar3.f();
                                break;
                            } else {
                                ul3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        } else {
            deVar.S = wi6.M0(2131752012, null);
            deVar.U = wi6.M0(2131752017, null);
            final byte b2 = 1;
            alertDialog$Builder.j(wi6.M0(2131752055, null), new vd(this) { // from class: vl3
                public final /* synthetic */ wl3 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void u(de deVar2, int i) {
                    byte b22 = b2;
                    wl3 wl3Var = this.b;
                    switch (b22) {
                        case 0:
                            wl3Var.a.D0.e0.E();
                            break;
                        default:
                            om3 om3Var2 = wl3Var.a;
                            boolean O = om3Var2.D0.e0.O();
                            ul3 ul3Var = om3Var2.D0;
                            if (!O) {
                                b8a b8aVar3 = ul3Var.e0;
                                b8aVar3.k0.c();
                                b8aVar3.K.clear();
                                b8aVar3.f();
                                break;
                            } else {
                                ul3Var.e0.E();
                                break;
                            }
                    }
                }
            });
        }
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        om3Var.showDialog(deVar);
        TextView textView = (TextView) deVar.d(-1);
        if (textView != null) {
            r1c.X(textView, p0c.k7, om3Var.getResourceProvider());
        }
    }

    public final void c() {
        ul3 ul3Var = this.a.D0;
        if (ul3Var != null) {
            fh9 fh9Var = ul3Var.g0;
            int i = ul3Var.U0;
            fh9Var.b(i > 0 ? i + 1 : 0);
            ul3Var.U0 = ul3Var.e0.b();
        }
    }

    public final void d(boolean z, boolean z2) {
        om3 om3Var = this.a;
        if (om3Var.D0.c0.getVisibility() == 0) {
            z2 = true;
        }
        if (om3Var.l2 && om3Var.m2) {
            ul3 ul3Var = om3Var.D0;
            if (ul3Var.c0 != null) {
                if (z || ul3Var.e0.b() != 0) {
                    om3Var.D0.c0.e(true, z2);
                } else {
                    om3Var.D0.c0.e(false, z2);
                }
            }
        }
        if (z && om3Var.D0.e0.b() == 0) {
            ul3 ul3Var2 = om3Var.D0;
            ul3Var2.g0.a();
            ul3Var2.b0.invalidate();
            ul3Var2.U0 = 0;
        }
    }
}
