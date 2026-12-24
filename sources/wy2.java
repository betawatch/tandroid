// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wy2 extends o8 {
    public final /* synthetic */ bz2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy2(bz2 bz2Var, ViewGroup viewGroup) {
        super(viewGroup, -2, -2);
        this.p = bz2Var;
    }

    @Override // o8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        fz2 fz2Var = this.p.a;
        fz2Var.k = null;
        fz2Var.K = false;
        if (fz2Var.R) {
            fz2Var.b();
        }
    }
}
