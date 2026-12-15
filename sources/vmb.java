// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class vmb extends hk6 {
    public final /* synthetic */ wmb S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vmb(wmb wmbVar, Context context, float f) {
        super(context, f);
        this.S = wmbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        View view = this.S.c;
        if (view != null) {
            view.invalidate();
        }
    }
}
