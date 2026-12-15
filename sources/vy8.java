// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vy8 extends ve3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public vy8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // ve3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ve3
    public final void N() {
        bm.f3(new dl8(this, (byte) 21));
    }

    @Override // ve3
    public final void P(bh9 bh9Var) {
        RectF rectF = ProfileActivity.s7;
        this.G.U3();
    }

    @Override // ve3, kg9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new qf6(this, (byte) 27));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
