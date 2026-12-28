// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yoa extends ClippingImageView {
    public final /* synthetic */ roa V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yoa(Context context, roa roaVar) {
        super(context);
        this.V = roaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.V.invalidate();
    }
}
