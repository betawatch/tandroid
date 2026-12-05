// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zr0 extends ds0 {
    public final /* synthetic */ es0 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr0(es0 es0Var, Context context) {
        super(es0Var, context);
        this.w = es0Var;
    }

    @Override // ds0, yd9
    public final void f() {
        super.f();
        es0 es0Var = this.w;
        if (es0Var.r.getVisibility() == 0) {
            es0Var.x.f();
        }
        gab gabVar = es0Var.E;
        if (gabVar != null) {
            zcb zcbVar = this.e;
            gabVar.e(zcbVar != null && zcbVar.C, true);
        }
    }
}
