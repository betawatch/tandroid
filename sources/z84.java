// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z84 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new z84());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        a94 a94Var = (a94) view;
        a94Var.n = (yvc) zqcVar.H;
        a94Var.r = zqcVar;
        a94Var.b(zqcVar.A, false);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new a94(context, f6cVar);
    }
}
