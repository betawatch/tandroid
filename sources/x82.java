// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x82 extends wh6 {
    public final /* synthetic */ o52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x82(o52 o52Var, Context context) {
        super(context);
        this.r = o52Var;
    }

    @Override // wh6
    public final int k(int i, View view) {
        int topScrollOffset;
        int k = super.k(i, view);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.r.R;
        int paddingTop = chatAttachAlertPhotoLayout.T.getPaddingTop();
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return k - (paddingTop - topScrollOffset);
    }

    @Override // wh6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
