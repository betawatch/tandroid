// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yr0 extends cs0 {
    public final /* synthetic */ ds0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr0(ds0 ds0Var, Context context) {
        super(ds0Var, context);
        this.w = ds0Var;
    }

    @Override // cs0, rc9
    public final void f() {
        super.f();
        ds0 ds0Var = this.w;
        if (ds0Var.r.getVisibility() == 0) {
            ds0Var.x.f();
        }
        s8b s8bVar = ds0Var.E;
        if (s8bVar != null) {
            jbb jbbVar = this.e;
            s8bVar.e(jbbVar != null && jbbVar.C, true);
        }
    }
}
