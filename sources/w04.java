// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class w04 extends Dialog {
    public final /* synthetic */ hx0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w04(hx0 hx0Var, Context context) {
        super(context);
        this.a = hx0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        x04 x04Var = (x04) this.a.b;
        x04Var.a.m(false);
        x04Var.a.f();
    }
}
