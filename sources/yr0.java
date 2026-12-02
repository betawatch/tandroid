// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
