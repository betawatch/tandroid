// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class x52 extends dc6 {
    public final /* synthetic */ x32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x52(x32 x32Var, Context context) {
        super(context);
        this.r = x32Var;
    }

    @Override // dc6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c62 c62Var = (c62) this.r.V;
        return k - (c62Var.g0.getPaddingTop() - (c62Var.I0 - c62Var.H0));
    }

    @Override // dc6
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
