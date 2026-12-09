// default package

import android.content.Context;
import org.telegram.ui.Components.ClippingImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xoa extends ClippingImageView {
    public final /* synthetic */ ooa S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xoa(Context context, ooa ooaVar) {
        super(context);
        this.S = ooaVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.S.invalidate();
    }
}
