// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class zu9 extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new zu9());
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        av9 av9Var = (av9) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        yu9 yu9Var = (yu9) zqcVar.I;
        av9Var.a = mm0Var;
        av9Var.I = yu9Var;
        av9Var.c(mm0Var);
        av9Var.h();
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        av9 av9Var = new av9(i, f6cVar, context);
        av9Var.setBackground(new qw9(j6c.u0(j6c.X5, f6cVar)));
        return av9Var;
    }

    @Override // yqc
    public final boolean f() {
        return false;
    }
}
