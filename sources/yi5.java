// default package

import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import java.util.ArrayList;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yi5 extends tj9 {
    public final /* synthetic */ pl5 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.r = pl5Var;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
        pl5 pl5Var = this.r;
        byte b = pl5Var.y3;
        accessibilityNodeInfo.setEnabled(b == 0 || b == 1);
        if (pl5Var.y3 == 1) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qo6.M0(2131742738, null)));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        pl5 pl5Var = this.r;
        ei5 ei5Var = pl5Var.p4;
        ArrayList arrayList = pl5Var.R3;
        if (motionEvent.getAction() == 0 && pl5Var.y3 == 0 && pl5Var.S2 != null) {
            an.i3(ei5Var, 300L);
            pl5Var.J3 = true;
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (pl5Var.J3) {
                an.r(ei5Var);
                pl5Var.J3 = false;
            } else if (pl5Var.K3) {
                an.r(pl5Var.o4);
                pl5Var.D1(0, true);
                if (VoIPService.getSharedInstance() != null) {
                    VoIPService.getSharedInstance().setMicMute(true, true, false);
                    try {
                        pl5Var.u1.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                arrayList.clear();
                arrayList.addAll(pl5Var.Q3);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((pm5) arrayList.get(i)).j(true);
                }
                pl5Var.K3 = false;
                MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(obtain);
                obtain.recycle();
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
