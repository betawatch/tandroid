// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class x04 extends Dialog {
    public final /* synthetic */ hx0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x04(hx0 hx0Var, Context context) {
        super(context);
        this.a = hx0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        y04 y04Var = (y04) this.a.b;
        y04Var.a.m(false);
        y04Var.a.f();
    }
}
