// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ym4 extends View {
    public final RectF a;
    public final qi4 b;
    public long c;
    public final /* synthetic */ an4 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym4(an4 an4Var, Activity activity) {
        super(activity);
        this.d = an4Var;
        this.a = new RectF();
        this.b = new qi4(this, (byte) 5);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        an4 an4Var = this.d;
        ug8 ug8Var = an4Var.b;
        long duration = ug8Var.getDuration();
        if (duration > 0 && brb.k2 != null) {
            float a = owe.a(ug8Var.k() / duration, 0.0f, 1.0f);
            float N = hm.N(1.5f);
            RectF rectF = this.a;
            rectF.set(N, N, getWidth() - N, getHeight() - N);
            canvas.drawArc(rectF, -90.0f, a * 360.0f, false, brb.k2);
        }
        qi4 qi4Var = this.b;
        removeCallbacks(qi4Var);
        if (an4Var.N) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.c > 500) {
            this.c = elapsedRealtime;
            an4Var.u();
        }
        if (ug8Var.i()) {
            postInvalidateOnAnimation();
        } else {
            postDelayed(qi4Var, 250L);
        }
    }
}
