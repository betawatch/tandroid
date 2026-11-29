// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yd8 extends vc1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd8(PhotoViewer photoViewer, Context context, z zVar, rpa rpaVar, FrameLayout frameLayout, wqb wqbVar, tm0 tm0Var, hc8 hc8Var) {
        super(context, zVar, rpaVar, frameLayout, wqbVar, tm0Var, hc8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // vc1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.u1.v2();
    }

    @Override // vc1
    public final void B() {
        z();
        zd8 zd8Var = this.u1.W1;
        if (zd8Var != null) {
            zd8Var.z();
        }
    }

    @Override // vc1
    public final boolean G() {
        of8 of8Var = this.u1.d;
        return of8Var != null && of8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.u1;
        of8 of8Var = photoViewer.d;
        D(of8Var != null && of8Var.l() && (photoViewer.V1.M.c() || !(photoViewer.s1 || TextUtils.isEmpty(photoViewer.d0().getText()))), true);
    }

    @Override // rc1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        v31 v31Var = photoViewer.t7;
        if (v31Var == null || v31.x != v31Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // rc1
    public final void h(xm0 xm0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Y1.getX()) + f2, ((-getY()) - photoViewer.Y1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int p1 = brb.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = brb.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.P(canvas, xm0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (rha.Z && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // rc1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // vc1, rc1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // vc1, rc1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.u1;
        c7 c7Var = photoViewer.f1;
        float f2 = 1.0f - f;
        c7Var.setAlpha((c7Var.getTag() != null ? 1 : 0) * f2);
        sb6 sb6Var = photoViewer.g1;
        sb6Var.setAlpha((sb6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.X7;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // rc1
    public final void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        zv1 zv1Var = photoViewer.k4;
        nc1 nc1Var = this.N;
        if (zv1Var != null) {
            nc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.r8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            nc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // vc1, rc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.u1;
        super.x(i - photoViewer.t2.bottom);
        v31 v31Var = v31.x;
        if (v31Var != null) {
            v31Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.S0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.Q0.getHeight())).setDuration(250L).setInterpolator(hb.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.G.animate();
        if (photoViewer.K) {
            vc1 d0 = photoViewer.d0();
            zd8 zd8Var = photoViewer.W1;
            if (d0 != zd8Var || !zd8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        vc1 d02 = photoViewer.d0();
                        zd8 zd8Var2 = photoViewer.W1;
                        if (d02 != zd8Var2 || !zd8Var2.M.c()) {
                            z = true;
                        }
                    }
                    photoViewer.z2(z);
                    return;
                }
                return;
            }
        }
        f = 0.0f;
        animate.alpha(f).start();
        if (photoViewer.Q0.getVisibility() != 0) {
        }
    }

    @Override // rc1
    public final void y() {
        nc1 nc1Var = this.N;
        if (nc1Var != null) {
            nc1Var.setTranslationY(((-getEditTextHeight()) - hm.L(14.0f)) - this.M.l);
        }
    }
}
