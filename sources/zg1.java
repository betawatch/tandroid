// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class zg1 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new zg1());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ah1 ah1Var = (ah1) view;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        ah1Var.setText(charSequence);
        ah1Var.r.setText(charSequence2);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new ah1(context, atbVar);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
