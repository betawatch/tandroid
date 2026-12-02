// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
