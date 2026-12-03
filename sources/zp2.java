// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zp2 extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new zp2());
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        long j = cecVar.C;
        ((aq2) view).a((int) j, (int) (j >>> 32), cecVar.k, cecVar.m, cecVar.o, cecVar.r);
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new aq2(stbVar, context, false);
    }
}
