// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xk4 extends je3 {
    @Override // je3
    public final void D(ig9 ig9Var) {
        View view = ig9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ig9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new k22(this, ig9Var, animate, view, (byte) 3)).start();
    }

    @Override // je3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // je3
    public final long L() {
        return 0L;
    }

    @Override // rf9
    public final long h() {
        return 220L;
    }

    @Override // rf9
    public final long j() {
        return 220L;
    }

    @Override // je3, oua
    public final void p(ig9 ig9Var) {
        super.p(ig9Var);
        View view = ig9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
