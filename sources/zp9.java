// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class zp9 extends qfc {
    public static final /* synthetic */ int b = 0;

    static {
        qfc.h(new zp9());
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r2 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockSlideshow) == false) goto L10;
     */
    @Override // qfc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        aq9 aq9Var = (aq9) view;
        kl0 kl0Var = (kl0) rfcVar.H;
        wo9 wo9Var = (wo9) rfcVar.I;
        ArrayList arrayList = aq9Var.E;
        aq9Var.a = kl0Var;
        aq9Var.O = wo9Var;
        aq9Var.c(kl0Var);
        if (kl0Var != null) {
            kl0 kl0Var2 = aq9Var.a;
            if (kl0Var2 != null) {
                TL_iv.PageBlock pageBlock = kl0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockCollage)) {
                }
            }
            if (kl0Var.g == null) {
                kl0Var.g = new y47();
            }
        }
        aq9Var.p();
        aq9Var.w.b();
        if (aq9Var.a0 >= arrayList.size()) {
            aq9Var.a0 = Math.max(0, arrayList.size() - 1);
        }
        aq9Var.b0 = 0.0f;
        aq9Var.V.e(true, aq9Var.n() ? 1.0f : 0.0f);
        aq9Var.q(false);
        aq9Var.requestLayout();
        aq9Var.invalidate();
    }

    @Override // qfc
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d;
    }

    @Override // qfc
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        aq9 aq9Var = new aq9(context, hvbVar);
        aq9Var.setBackground(new kn9(lvb.v0(lvb.d6, hvbVar)));
        return aq9Var;
    }

    @Override // qfc
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        return rfcVar.d == rfcVar2.d;
    }

    @Override // qfc
    public final boolean f() {
        return false;
    }
}
