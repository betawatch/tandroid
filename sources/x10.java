// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class x10 extends u69 {
    public final w10 E;
    public final w10 F;
    public long G;
    public final /* synthetic */ float H;
    public final /* synthetic */ s20 I;
    public float r;
    public float s;
    public int w;
    public long x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x10(s20 s20Var, Activity activity, float f) {
        super(activity);
        this.I = s20Var;
        this.H = f;
        this.w = 0;
        this.E = new w10(this, (byte) 0);
        this.F = new w10(this, (byte) 1);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.addAction(16);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r6 != 3) goto L19;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s20 s20Var = this.I;
        x10 x10Var = s20Var.z1;
        if (s20Var.I1.x || s20Var.w2 == 1) {
            return false;
        }
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int action = motionEvent.getAction();
        w10 w10Var = this.E;
        if (action == 0) {
            this.r = rawX;
            this.s = rawY;
            this.G = System.currentTimeMillis();
            s20Var.w2 = 0;
            gl.e3(w10Var, 300L);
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
                float f4 = this.H;
                if (f3 > f4 * f4 && s20Var.w2 == 0) {
                    gl.r(w10Var);
                    setPressed(false);
                }
            }
            return true;
        }
        gl.r(w10Var);
        w10 w10Var2 = this.F;
        gl.r(w10Var2);
        if (s20Var.w2 == 0 && motionEvent.getAction() == 1 && System.currentTimeMillis() - this.G < 300) {
            MediaController.z().Y();
            x10Var.setProgress(0.0f);
            x10Var.d();
        }
        if (this.w > 0) {
            this.y = 0L;
            w10Var2.run();
            MediaController.z().e0();
        }
        s20Var.x2 = -1.0f;
        setPressed(false);
        s20Var.w2 = 0;
        this.w = 0;
        return true;
    }
}
