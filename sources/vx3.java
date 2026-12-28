// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class vx3 extends Dialog {
    public final /* synthetic */ hw0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx3(hw0 hw0Var, Context context) {
        super(context);
        this.a = hw0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        wx3 wx3Var = (wx3) this.a.b;
        wx3Var.a.m(false);
        wx3Var.a.f();
    }
}
