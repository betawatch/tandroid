// default package

import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld2 b;

    public /* synthetic */ zc2(ld2 ld2Var, byte b) {
        this.a = b;
        this.b = ld2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        switch (this.a) {
            case 0:
                fd2 fd2Var = this.b.ib;
                if (fd2Var != null) {
                    fd2Var.r();
                    break;
                }
                break;
            default:
                ld2 ld2Var = this.b;
                zc2 zc2Var = ld2Var.Mb;
                t87 t87Var = ld2Var.T5;
                if (t87Var != null && (z2 = ld2Var.z2(t87Var)) != ld2Var.k3) {
                    ld2Var.k3 = z2;
                    if (z2) {
                        t87 t87Var2 = ld2Var.T5;
                        ld2Var.T5 = null;
                        ld2Var.z3(t87Var2, ld2Var.L, ld2Var.G, ld2Var.F, ld2Var.H, false);
                    } else {
                        ol.e3(zc2Var, 1000L);
                        ld2Var.vb = true;
                        int M = ld2Var.e7 - ol.M(91.0f);
                        ld2Var.h3 = new StaticLayout(TextUtils.ellipsize(pf6.M0(2131753951, null), xtb.H2, M, TextUtils.TruncateAt.END), xtb.H2, M, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                    }
                }
                if (!ld2Var.k3) {
                    RectF rectF = ld2Var.f4;
                    ld2Var.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                    if (ld2Var.vb) {
                        ol.e3(zc2Var, 1000L);
                        break;
                    }
                } else {
                    ld2Var.invalidate();
                    ld2Var.vb = false;
                    break;
                }
                break;
        }
    }
}
