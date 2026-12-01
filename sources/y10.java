// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y10 extends u69 {
    public final /* synthetic */ s20 E;
    public float r;
    public float s;
    public boolean w;
    public final p1 x;
    public final /* synthetic */ float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y10(s20 s20Var, Activity activity, float f) {
        super(activity);
        this.E = s20Var;
        this.y = f;
        this.x = new p1(this, (byte) 4);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (r5 != 3) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s20 s20Var = this.E;
        y10 y10Var = s20Var.A1;
        if (s20Var.I1.x || s20Var.w2 == -1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        p1 p1Var = this.x;
        if (action == 0) {
            this.w = false;
            this.r = rawX;
            this.s = rawY;
            gl.e3(p1Var, 300L);
            if (getBackground() != null) {
                getBackground().setHotspot(this.r, this.s);
            }
            setPressed(true);
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float f = rawX - this.r;
                float f2 = rawY - this.s;
                float f3 = (f2 * f2) + (f * f);
                float f4 = this.y;
                if (f3 > f4 * f4 && !this.w) {
                    gl.r(p1Var);
                    setPressed(false);
                }
            }
            return true;
        }
        if (!this.w && motionEvent.getAction() == 1 && isPressed()) {
            MediaController.z().X(false);
            y10Var.setProgress(0.0f);
            y10Var.d();
        }
        gl.r(p1Var);
        if (s20Var.y2 > 0) {
            MediaController.z().o0(true, 1.0f);
            if (MediaController.z().G()) {
                s20Var.A2 = 0L;
                s20Var.D2.run();
            }
        }
        s20Var.w2 = 0;
        setPressed(false);
        s20Var.y2 = 0;
        s20Var.x2 = -1.0f;
        return true;
    }
}
