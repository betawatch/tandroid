// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class vbb extends xa8 {
    public final /* synthetic */ wbb V3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vbb(wbb wbbVar, Context context, nhb nhbVar, va8 va8Var, d73 d73Var) {
        super(context, nhbVar, va8Var, d73Var);
        this.V3 = wbbVar;
    }

    @Override // xa8
    public final boolean C0() {
        return getParent() != null && ((Integer) ((View) getParent()).getTag()).intValue() == this.V3.f.getCurrentItem();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (tl5.c) {
            tl5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tl5.c) {
            tl5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
