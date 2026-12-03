// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xa9 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new xa9());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        ca7 ca7Var = (ca7) view;
        ca7Var.a((TLObject) cecVar.H, cecVar.A, true);
        ca7Var.setOnClickListener(cecVar.E);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.C == cecVar2.C;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        ca7 ca7Var = new ca7(context);
        ca7Var.setBackground(xtb.L0(false));
        return ca7Var;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.C == cecVar2.C;
    }
}
