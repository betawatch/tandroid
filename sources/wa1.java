// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wa1 extends wxa {
    public final /* synthetic */ ra1 p0;
    public final /* synthetic */ xa1 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa1(xa1 xa1Var, Context context, ra1 ra1Var) {
        super(0, null, context);
        this.q0 = xa1Var;
        this.p0 = ra1Var;
    }

    @Override // wxa
    public final void a() {
        ab1 ab1Var = this.q0.n;
        ra1 ra1Var = this.p0;
        ab1Var.b((ga1) ra1Var.getTag(), ra1Var);
    }
}
