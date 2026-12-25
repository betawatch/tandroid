// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z52 extends ci6 {
    public final /* synthetic */ a62 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z52(a62 a62Var, Context context) {
        super(context);
        this.r = a62Var;
    }

    @Override // ci6
    public final int k(int i, View view) {
        int k = super.k(i, view);
        l62 l62Var = (l62) this.r.V;
        return hd9.f(8.0f, l62Var.O.getPaddingTop() - l62Var.d.W.c, k);
    }

    @Override // ci6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
