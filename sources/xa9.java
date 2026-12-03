// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xa9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new xa9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        da7 da7Var = (da7) view;
        da7Var.a((TLObject) cecVar.H, cecVar.A, true);
        da7Var.setOnClickListener(cecVar.E);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.C == cecVar2.C;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        da7 da7Var = new da7(context);
        da7Var.setBackground(wtb.L0(false));
        return da7Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.C == cecVar2.C;
    }
}
