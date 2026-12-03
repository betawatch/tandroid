// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w20 extends FrameLayout {
    public final bf0[] a;
    public boolean b;
    public AnimatorSet c;
    public long d;
    public final /* synthetic */ g30 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w20(g30 g30Var, Activity activity) {
        super(activity);
        this.e = g30Var;
        this.a = new bf0[2];
        for (int i = 0; i < 2; i++) {
            this.a[i] = new bf0(activity);
            this.a[i].getImageReceiver().h1 = new eh((Object) this, i, (byte) 1);
            this.a[i].setRoundRadius(pl.M(4.0f));
            if (i == 1) {
                this.a[i].setVisibility(8);
            }
            addView(this.a[i], sye.c(-1.0f, -1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        g30 g30Var = this.e;
        if (action == 0) {
            if (this.a[this.b ? 1 : 0].getImageReceiver().B()) {
                g30Var.L0(true, true);
                this.d = SystemClock.elapsedRealtime();
                return true;
            }
        } else if (action != 2 && SystemClock.elapsedRealtime() - this.d >= 400) {
            g30Var.L0(false, true);
        }
        return true;
    }
}
