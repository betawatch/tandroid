// default package

import android.app.Dialog;
import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class wu3 extends Dialog {
    public final /* synthetic */ sv0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu3(sv0 sv0Var, Context context) {
        super(context);
        this.a = sv0Var;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        ya3 ya3Var = (ya3) this.a.b;
        ((zu3) ya3Var.b).m(false);
        ((zu3) ya3Var.b).f();
    }
}
