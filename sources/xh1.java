// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class xh1 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new xh1());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        yh1 yh1Var = (yh1) view;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        yh1Var.setText(charSequence);
        yh1Var.r.setText(charSequence2);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new yh1(context, yxbVar);
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
