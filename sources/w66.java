// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w66 extends o8 {
    public final /* synthetic */ ViewGroup p;
    public final /* synthetic */ d76 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w66(d76 d76Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.q = d76Var;
        this.p = viewGroup;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.p;
        d76 d76Var = this.q;
        d76Var.w(viewGroup);
        Runnable runnable = d76Var.p;
        if (runnable != null) {
            runnable.run();
            d76Var.p = null;
        }
    }
}
