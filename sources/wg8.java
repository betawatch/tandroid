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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wg8 extends uc1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, w wVar, cqa cqaVar, FrameLayout frameLayout, wue wueVar, nn0 nn0Var, ef8 ef8Var) {
        super(contextThemeWrapper, wVar, cqaVar, frameLayout, wueVar, nn0Var, ef8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // uc1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.m9;
        this.x1.w2();
    }

    @Override // uc1
    public final void B() {
        z();
        vg8 vg8Var = this.x1.Y1;
        if (vg8Var != null) {
            vg8Var.z();
        }
    }

    @Override // uc1
    public final boolean G() {
        ki8 ki8Var = this.x1.d;
        return ki8Var != null && ki8Var.l();
    }

    @Override // qc1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        c41 c41Var = photoViewer.A7;
        if (c41Var == null || c41.x != c41Var) {
            return photoViewer.d2(photoViewer.i0);
        }
        return false;
    }

    @Override // qc1
    public final boolean g() {
        return true;
    }

    @Override // qc1
    public final void h(rn0 rn0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int q1 = ave.q1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int q12 = ave.q1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.O(canvas, rn0Var, q1, q12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (oia.X && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // qc1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // qc1
    public final void w() {
        this.Q.setReversed(true);
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        wu1 wu1Var = photoViewer.n4;
        mc1 mc1Var = this.Q;
        if (wu1Var != null) {
            mc1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.y8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            mc1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(g2i.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // uc1, qc1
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
            uc1 c0 = photoViewer.c0();
            wg8 wg8Var = photoViewer.Z1;
            if (c0 != wg8Var || !wg8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        uc1 c02 = photoViewer.c0();
                        wg8 wg8Var2 = photoViewer.Z1;
                        if (c02 != wg8Var2 || !wg8Var2.P.c()) {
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

    @Override // qc1
    public final void y() {
        mc1 mc1Var = this.Q;
        if (mc1Var != null) {
            mc1Var.setTranslationY(getEditTextHeight());
        }
    }
}
