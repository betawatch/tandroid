// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y10 extends FrameLayout {
    public final de0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ i20 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y10(i20 i20Var, Activity activity) {
        super(activity);
        this.e = i20Var;
        this.a = new de0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new de0(activity);
            this.a[i].getImageReceiver().h1 = new vg((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(gl.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], que.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        i20 i20Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                i20Var.R0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            i20Var.R0(false, true);
        }
        return true;
    }
}
