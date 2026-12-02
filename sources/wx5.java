// default package

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wx5 extends m8 {
    public final /* synthetic */ ViewGroup o;
    public final /* synthetic */ cy5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wx5(cy5 cy5Var, View view, ViewGroup viewGroup) {
        super(view, -2, -2);
        this.p = cy5Var;
        this.o = viewGroup;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        ViewGroup viewGroup = this.o;
        cy5 cy5Var = this.p;
        cy5Var.w(viewGroup);
        Runnable runnable = cy5Var.p;
        if (runnable != null) {
            runnable.run();
            cy5Var.p = null;
        }
    }
}
