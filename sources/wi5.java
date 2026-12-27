// default package

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wi5 extends ti9 {
    public final /* synthetic */ nl5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi5(nl5 nl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = nl5Var;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        nl5 nl5Var = this.r;
        byte b = nl5Var.y3;
        accessibilityNodeInfo.setEnabled(b == 0 || b == 1);
        if (nl5Var.y3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, oo6.M0(2131742738, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nl5 nl5Var = this.r;
        ci5 ci5Var = nl5Var.p4;
        ArrayList arrayList = nl5Var.R3;
        if (motionEvent.getAction() == 0 && nl5Var.y3 == 0 && nl5Var.S2 != null) {
            an.i3(ci5Var, 300L);
            nl5Var.J3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (nl5Var.J3) {
                an.r(ci5Var);
                nl5Var.J3 = false;
            } else if (nl5Var.K3) {
                an.r(nl5Var.o4);
                nl5Var.D1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        nl5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(nl5Var.Q3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((nm5) arrayList.get(i)).j(true);
                }
                nl5Var.K3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
