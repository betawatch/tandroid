// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yw8 extends ee3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public yw8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // ee3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ee3
    public final void N() {
        ul.e3(new dk8(this, (byte) 16));
    }

    @Override // ee3
    public final void P(ef9 ef9Var) {
        RectF rectF = ProfileActivity.s7;
        this.G.T3();
    }

    @Override // ee3, ne9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new ud6(this, (byte) 24));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
