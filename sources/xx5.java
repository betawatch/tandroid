// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xx5 extends m8 {
    public final /* synthetic */ ViewGroup o;
    public final /* synthetic */ dy5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx5(dy5 dy5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = dy5Var;
        this.o = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        dy5 dy5Var = this.p;
        dy5Var.w(viewGroup);
        Runnable runnable = dy5Var.p;
        if (runnable != null) {
            runnable.run();
            dy5Var.p = null;
        }
    }
}
