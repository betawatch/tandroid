// default package

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v85 extends s59 {
    public final /* synthetic */ lb5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v85(lb5 lb5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = lb5Var;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        lb5 lb5Var = this.r;
        byte b = lb5Var.z3;
        accessibilityNodeInfo.setEnabled(b == 0 || b == 1);
        if (lb5Var.z3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, xd6.M0(2131742937, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        lb5 lb5Var = this.r;
        z75 z75Var = lb5Var.q4;
        ArrayList arrayList = lb5Var.S3;
        if (motionEvent.getAction() == 0 && lb5Var.z3 == 0 && lb5Var.T2 != null) {
            hl.e3(z75Var, 300L);
            lb5Var.K3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (lb5Var.K3) {
                hl.r(z75Var);
                lb5Var.K3 = false;
            } else if (lb5Var.L3) {
                hl.r(lb5Var.p4);
                lb5Var.I1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        lb5Var.v1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(lb5Var.R3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((mc5) arrayList.get(i)).j(true);
                }
                lb5Var.L3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
