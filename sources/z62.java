// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z62 extends yb6 {
    public final /* synthetic */ s32 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z62(s32 s32Var, Context context) {
        super(context);
        this.r = s32Var;
    }

    @Override // yb6
    public final int k(int i, View view) {
        int topScrollOffset;
        int k = super.k(i, view);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.r.R;
        int paddingTop = chatAttachAlertPhotoLayout.T.getPaddingTop();
        topScrollOffset = chatAttachAlertPhotoLayout.getTopScrollOffset();
        return k - (paddingTop - topScrollOffset);
    }

    @Override // yb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
