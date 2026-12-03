// default package

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
