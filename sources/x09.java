// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x09 implements kqc {
    public final /* synthetic */ e19 a;

    public x09(e19 e19Var) {
        this.a = e19Var;
    }

    @Override // kqc
    public final void a(int i) {
        e19 e19Var = this.a;
        int i2 = e19Var.p1;
        boolean z = i >= i2;
        if (i != i2) {
            e19Var.p1 = i;
        }
        th7 th7Var = e19Var.T0;
        if (th7Var != null) {
            d19 d19Var = e19Var.E0;
            th7Var.b(i - (d19Var != null ? d19Var.j() : 0), z);
        }
    }

    @Override // kqc
    public final void b(float f, int i, int i2) {
        vs5 vs5Var;
        e19 e19Var = this.a;
        e19Var.B(f, i);
        if (i2 == 0) {
            int k = e19Var.E0.k(i);
            if (e19Var.j1) {
                k--;
            }
            e19Var.getCurrentItemView();
            int childCount = e19Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = e19Var.getChildAt(i3);
                if (childAt instanceof lf0) {
                    d19 d19Var = e19Var.E0;
                    int k2 = d19Var.k(d19Var.d.indexOf(childAt));
                    if (e19Var.j1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((lf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.u0;
                    if (k2 >= 0 && k2 < e19Var.X0.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.u0 = true;
                                imageReceiver.w0(false);
                            }
                            vs5 vs5Var2 = (vs5) e19Var.X0.get(k2);
                            if (vs5Var2 != null) {
                                gf4 H = gf4.H(e19Var.M0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = vs5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    gf4.K.b(new g04(H, tL_fileLocationToBeDeprecated, (byte) 20));
                                }
                            }
                        } else if (z) {
                            en m = imageReceiver.m();
                            if (m != null && (vs5Var = (vs5) e19Var.X0.get(k2)) != null) {
                                m.y(vs5Var.j, false, true);
                            }
                            imageReceiver.u0 = false;
                            imageReceiver.x0();
                        }
                    }
                }
            }
        }
    }

    @Override // kqc
    public final void c(int i) {
    }
}
