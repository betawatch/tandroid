// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wa9 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new wa9());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ba7 ba7Var = (ba7) view;
        ba7Var.a((TLObject) becVar.H, becVar.A, true);
        ba7Var.setOnClickListener(becVar.E);
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.C == becVar2.C;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        ba7 ba7Var = new ba7(context);
        ba7Var.setBackground(wtb.L0(false));
        return ba7Var;
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.C == becVar2.C;
    }
}
