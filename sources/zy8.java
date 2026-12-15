// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zy8 extends ve3 {
    public int F = -1;
    public final /* synthetic */ ProfileActivity G;

    public zy8(ProfileActivity profileActivity) {
        this.G = profileActivity;
    }

    @Override // ve3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // ve3
    public final void N() {
        bm.f3(new gl8(this, (byte) 21));
    }

    @Override // ve3
    public final void P(eh9 eh9Var) {
        RectF rectF = ProfileActivity.s7;
        this.G.U3();
    }

    @Override // ve3, ng9
    public final void m() {
        boolean isEmpty = this.p.isEmpty();
        boolean isEmpty2 = this.r.isEmpty();
        boolean isEmpty3 = this.s.isEmpty();
        boolean isEmpty4 = this.q.isEmpty();
        if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.addUpdateListener(new sf6(this, (byte) 27));
            ofFloat.setDuration(this.e);
            ofFloat.start();
            this.F = this.G.getNotificationCenter().p(null, this.F, true);
        }
        super.m();
    }
}
