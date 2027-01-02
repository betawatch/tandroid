// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vz9 extends z0a {
    public final /* synthetic */ View U;
    public final /* synthetic */ kxc V;
    public final /* synthetic */ hm6 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz9(hm6 hm6Var, Context context, t0a t0aVar, View view, n0a n0aVar, ave aveVar, View view2, kxc kxcVar) {
        super((d1a) hm6Var.f, context, t0aVar, view, n0aVar, aveVar);
        this.W = hm6Var;
        this.U = view2;
        this.V = kxcVar;
    }

    @Override // z0a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        ((d1a) this.W.f).b1 = null;
    }
}
