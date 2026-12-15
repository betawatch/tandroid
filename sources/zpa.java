// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class zpa extends ClippingImageView {
    public final /* synthetic */ qpa S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpa(Context context, qpa qpaVar) {
        super(context);
        this.S = qpaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
