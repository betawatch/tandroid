// default package

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v62 extends r7 {
    public final /* synthetic */ byte F0;
    public final /* synthetic */ uv7 G0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ v62(FrameLayout frameLayout, Context context, r6 r6Var, wie wieVar, byte b) {
        super(context, r6Var, 0, 0, false, wieVar);
        this.F0 = b;
        this.G0 = (uv7) frameLayout;
    }

    @Override // r7, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        byte b = this.F0;
        uv7 uv7Var = this.G0;
        switch (b) {
            case 0:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ChatAttachAlertPhotoLayout) uv7Var).R.getText());
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((cz4) uv7Var).H.getText());
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(((ple) uv7Var).h.getText());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v62(ple pleVar, Context context, r6 r6Var) {
        super(context, r6Var, 0);
        this.F0 = (byte) 2;
        this.G0 = pleVar;
    }
}
