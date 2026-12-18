// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class yv7 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new yv7());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        zv7 zv7Var = (zv7) view;
        zv7Var.a(zqcVar.d, zqcVar.A, (aqb) zqcVar.H);
        zv7Var.b(zqcVar.e, false);
        boolean z2 = zqcVar.f;
        if (zv7Var.h != z2) {
            zv7Var.h = z2;
            zv7Var.J.a(z2);
            zv7Var.invalidate();
        }
        zv7Var.setOnCheckboxClick(zqcVar.E);
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new zv7(context, f6cVar);
    }
}
