// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class xh1 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new xh1());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        yh1 yh1Var = (yh1) view;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        yh1Var.setText(charSequence);
        yh1Var.r.setText(charSequence2);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new yh1(context, aybVar);
    }

    @Override // hic
    public final boolean f() {
        return false;
    }
}
