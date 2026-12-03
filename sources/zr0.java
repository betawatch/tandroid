// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zr0 extends ds0 {
    public final /* synthetic */ es0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr0(es0 es0Var, Context context) {
        super(es0Var, context);
        this.w = es0Var;
    }

    @Override // ds0, sc9
    public final void f() {
        super.f();
        es0 es0Var = this.w;
        if (es0Var.r.getVisibility() == 0) {
            es0Var.x.f();
        }
        t8b t8bVar = es0Var.E;
        if (t8bVar != null) {
            kbb kbbVar = this.e;
            t8bVar.e(kbbVar != null && kbbVar.C, true);
        }
    }
}
