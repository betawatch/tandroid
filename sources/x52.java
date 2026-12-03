// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x52 extends w86 {
    public final /* synthetic */ y32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x52(y32 y32Var, Context context) {
        super(context);
        this.r = y32Var;
    }

    @Override // w86
    public final int k(int i, View view) {
        int k = super.k(i, view);
        c62 c62Var = (c62) this.r.V;
        return k - (c62Var.g0.getPaddingTop() - (c62Var.I0 - c62Var.H0));
    }

    @Override // w86
    public final int m(int i) {
        return super.m(i) << 2;
    }
}
