// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class yq9 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new yq9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // fgc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        zq9 zq9Var = (zq9) view;
        wl0 wl0Var = (wl0) ggcVar.H;
        vp9 vp9Var = (vp9) ggcVar.I;
        ArrayList arrayList = zq9Var.E;
        zq9Var.a = wl0Var;
        zq9Var.O = vp9Var;
        zq9Var.c(wl0Var);
        if (wl0Var != null) {
            wl0 wl0Var2 = zq9Var.a;
            if (wl0Var2 != null) {
                TL_iv.PageBlock pageBlock = wl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (wl0Var.g == null) {
                wl0Var.g = new w57();
            }
        }
        zq9Var.p();
        zq9Var.w.b();
        if (zq9Var.a0 >= arrayList.size()) {
            zq9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        zq9Var.b0 = 0.0f;
        zq9Var.V.e(true, zq9Var.n() ? 1.0f : 0.0f);
        zq9Var.q(false);
        zq9Var.requestLayout();
        zq9Var.invalidate();
    }

    @Override // fgc
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        zq9 zq9Var = new zq9(context, ewbVar);
        zq9Var.setBackground(new ho9(jwb.w0(jwb.d6, ewbVar)));
        return zq9Var;
    }

    @Override // fgc
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        return ggcVar.d == ggcVar2.d;
    }

    @Override // fgc
    public final boolean f() {
        return false;
    }
}
