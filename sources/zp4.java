// default package

import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zp4 extends kh3 {
    @Override // kh3
    public final void D(qo9 qo9Var) {
        View view = qo9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(qo9Var);
        animate.setDuration(this.d).alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new x32(this, qo9Var, animate, view, (byte) 3)).start();
    }

    @Override // kh3
    public final long K(long j, long j2, long j3) {
        return 0L;
    }

    @Override // kh3
    public final long L() {
        return 0L;
    }

    @Override // zn9
    public final long h() {
        return 220L;
    }

    @Override // zn9
    public final long j() {
        return 220L;
    }

    @Override // kh3, h4b
    public final void p(qo9 qo9Var) {
        super.p(qo9Var);
        View view = qo9Var.a;
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
    }
}
