// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class zg1 extends edc {
    public static final /* synthetic */ int b = 0;

    static {
        edc.h(new zg1());
    }

    @Override // edc
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ah1 ah1Var = (ah1) view;
        CharSequence charSequence = fdcVar.m;
        CharSequence charSequence2 = fdcVar.n;
        ah1Var.setText(charSequence);
        ah1Var.r.setText(charSequence2);
    }

    @Override // edc
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ah1(context, ysbVar);
    }

    @Override // edc
    public final boolean f() {
        return false;
    }
}
