// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zr2 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new zr2());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        long j = zqcVar.C;
        ((as2) view).a((int) j, (int) (j >>> 32), zqcVar.k, zqcVar.m, zqcVar.o, zqcVar.r);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new as2(f6cVar, context, false);
    }
}
