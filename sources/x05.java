// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x05 extends bm {
    public final /* synthetic */ y05 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x05(y05 y05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = y05Var;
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
