// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y05 extends cm {
    public final /* synthetic */ z05 N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y05(z05 z05Var, ViewGroup viewGroup, int i) {
        super(i, viewGroup);
        this.N = z05Var;
    }

    @Override // cm, mm
    public final void invalidate() {
        super.invalidate();
        Drawable drawable = this.N;
        if (drawable.getCallback() != null) {
            drawable.getCallback().invalidateDrawable(drawable);
        }
    }
}
