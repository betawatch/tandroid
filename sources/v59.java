// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v59 extends pg3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public v59(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // pg3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // pg3
    public final void N() {
        cm.f3(new pr8(this, (byte) 22));
    }

    @Override // pg3
    public final void P(co9 co9Var) {
        RectF rectF = ProfileActivity.v7;
        this.G.b4();
    }

    @Override // pg3, ln9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new yk6(this, (byte) 28));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
