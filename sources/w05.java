// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w05 extends bm {
    public final /* synthetic */ x05 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w05(x05 x05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = x05Var;
    }

    @Override // bm, lm
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
