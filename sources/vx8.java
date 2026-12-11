// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vx8 extends he3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public vx8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // he3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // he3
    public final void N() {
        am.f3(new ok8(this, (byte) 19));
    }

    @Override // he3
    public final void P(zf9 zf9Var) {
        RectF rectF = ProfileActivity.s7;
        this.G.U3();
    }

    @Override // he3, if9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ue6(this, (byte) 26));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
