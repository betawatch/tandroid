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
import org.telegram.ui.w;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yj8 extends id1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj8(PhotoViewer photoViewer, Context context, w wVar, zua zuaVar, FrameLayout frameLayout, wie wieVar, tn0 tn0Var, hi8 hi8Var) {
        super(context, wVar, zuaVar, frameLayout, wieVar, tn0Var, hi8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // id1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.x1.w2();
    }

    @Override // id1
    public final void B() {
        z();
        zj8 zj8Var = this.x1.Z1;
        if (zj8Var != null) {
            zj8Var.z();
        }
    }

    @Override // id1
    public final boolean G() {
        nl8 nl8Var = this.x1.d;
        return nl8Var != null && nl8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.x1;
        nl8 nl8Var = photoViewer.d;
        D(nl8Var != null && nl8Var.l() && (photoViewer.Y1.P.c() || !(photoViewer.v1 || TextUtils.isEmpty(photoViewer.e0().getText()))), true);
    }

    @Override // ed1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        n41 n41Var = photoViewer.w7;
        if (n41Var == null || n41.x != n41Var) {
            return photoViewer.d2(photoViewer.i0);
        }
        return false;
    }

    @Override // ed1
    public final void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.w1.rewind();
        this.w1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.w1);
        PhotoViewer photoViewer = this.x1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.b2.getX()) + f2, ((-getY()) - photoViewer.b2.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int q1 = aje.q1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int q12 = aje.q1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.P(canvas, xn0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (fna.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // ed1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // id1, ed1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // id1, ed1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.x1;
        c7 c7Var = photoViewer.i1;
        float f2 = 1.0f - f;
        c7Var.setAlpha((c7Var.getTag() != null ? 1 : 0) * f2);
        og6 og6Var = photoViewer.j1;
        og6Var.setAlpha((og6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.b8;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // ed1
    public final void w() {
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        yv1 yv1Var = photoViewer.n4;
        ad1 ad1Var = this.Q;
        if (yv1Var != null) {
            ad1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            ad1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // id1, ed1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.x1;
        super.x(i - photoViewer.w2.bottom);
        n41 n41Var = n41.x;
        if (n41Var != null) {
            n41Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.V0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.T0.getHeight())).setDuration(250L).setInterpolator(ib.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.J.animate();
        if (photoViewer.N) {
            id1 e0 = photoViewer.e0();
            zj8 zj8Var = photoViewer.Z1;
            if (e0 != zj8Var || !zj8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        id1 e02 = photoViewer.e0();
                        zj8 zj8Var2 = photoViewer.Z1;
                        if (e02 != zj8Var2 || !zj8Var2.P.c()) {
                            z = true;
                        }
                    }
                    photoViewer.A2(z);
                    return;
                }
                return;
            }
        }
        f = 0.0f;
        animate.alpha(f).start();
        if (photoViewer.T0.getVisibility() != 0) {
        }
    }

    @Override // ed1
    public final void y() {
        ad1 ad1Var = this.Q;
        if (ad1Var != null) {
            ad1Var.setTranslationY(((-getEditTextHeight()) - nm.M(14.0f)) - this.P.l);
        }
    }
}
