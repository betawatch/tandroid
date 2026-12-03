// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yr0 extends cs0 {
    public final /* synthetic */ ds0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr0(ds0 ds0Var, Context context) {
        super(ds0Var, context);
        this.w = ds0Var;
    }

    @Override // cs0, sc9
    public final void f() {
        super.f();
        ds0 ds0Var = this.w;
        if (ds0Var.r.getVisibility() == 0) {
            ds0Var.x.f();
        }
        t8b t8bVar = ds0Var.E;
        if (t8bVar != null) {
            kbb kbbVar = this.e;
            t8bVar.e(kbbVar != null && kbbVar.C, true);
        }
    }
}
