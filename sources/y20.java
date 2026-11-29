// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y20 extends FrameLayout {
    public final df0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ i30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(i30 i30Var, Activity activity) {
        super(activity);
        this.e = i30Var;
        this.a = new df0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new df0(activity);
            this.a[i].getImageReceiver().h1 = new wh((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(hm.L(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], dve.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        i30 i30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                i30Var.R0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            i30Var.R0(false, true);
        }
        return true;
    }
}
