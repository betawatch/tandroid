// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
