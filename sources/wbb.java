// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class wbb extends ya8 {
    public final /* synthetic */ xbb V3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wbb(xbb xbbVar, Context context, ohb ohbVar, wa8 wa8Var, d73 d73Var) {
        super(context, ohbVar, wa8Var, d73Var);
        this.V3 = xbbVar;
    }

    @Override // ya8
    public final boolean C0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.V3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (sl5.c) {
            sl5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (sl5.c) {
            sl5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
