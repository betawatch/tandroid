// default package

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w62 extends r7 {
    public final /* synthetic */ byte F0;
    public final /* synthetic */ ax7 G0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w62(FrameLayout frameLayout, Context context, r6 r6Var, ule uleVar, byte b) {
        super(context, r6Var, 0, 0, false, uleVar);
        this.F0 = b;
        this.G0 = (ax7) frameLayout;
    }

    @Override // r7, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.F0;
        ax7 ax7Var = this.G0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) ax7Var).R.getText());
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((dz4) ax7Var).H.getText());
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ooe) ax7Var).h.getText());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w62(ooe ooeVar, Context context, r6 r6Var) {
        super(context, r6Var, 0);
        this.F0 = (byte) 2;
        this.G0 = ooeVar;
    }
}
