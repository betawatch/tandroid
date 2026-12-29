// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wx3 extends Dialog {
    public final /* synthetic */ hw0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx3(hw0 hw0Var, Context context) {
        super(context);
        this.a = hw0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        xx3 xx3Var = (xx3) this.a.b;
        xx3Var.a.m(false);
        xx3Var.a.f();
    }
}
