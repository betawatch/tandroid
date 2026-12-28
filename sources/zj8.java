// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.w;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zj8 extends id1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, w wVar, zua zuaVar, FrameLayout frameLayout, wie wieVar, tn0 tn0Var, hi8 hi8Var) {
        super(contextThemeWrapper, wVar, zuaVar, frameLayout, wieVar, tn0Var, hi8Var);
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
        yj8 yj8Var = this.x1.Y1;
        if (yj8Var != null) {
            yj8Var.z();
        }
    }

    @Override // id1
    public final boolean G() {
        nl8 nl8Var = this.x1.d;
        return nl8Var != null && nl8Var.l();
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
    public final boolean g() {
        return true;
    }

    @Override // ed1
    public final void h(xn0 xn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.w1.rewind();
        this.w1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.w1);
        PhotoViewer photoViewer = this.x1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.c2.getX()) + f2, ((-getY()) - photoViewer.c2.getY()) + f3);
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

    @Override // ed1
    public final void w() {
        this.Q.setReversed(true);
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
        this.Q.setLayoutParams(nqh.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // id1, ed1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        boolean z;
        PhotoViewer photoViewer = this.x1;
        super.x(i - photoViewer.w2.bottom);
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
                            photoViewer.A2(z);
                            return;
                        }
                    }
                    z = false;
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
            ad1Var.setTranslationY(getEditTextHeight());
        }
    }
}
