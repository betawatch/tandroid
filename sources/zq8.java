// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zq8 extends yd1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, l4b l4bVar, FrameLayout frameLayout, f6c f6cVar, tn0 tn0Var, hp8 hp8Var) {
        super(contextThemeWrapper, zVar, l4bVar, frameLayout, f6cVar, tn0Var, hp8Var);
        this.x1 = photoViewer;
        this.w1 = new Path();
    }

    @Override // yd1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.x1.v2();
    }

    @Override // yd1
    public final void B() {
        z();
        yq8 yq8Var = this.x1.Y1;
        if (yq8Var != null) {
            yq8Var.z();
        }
    }

    @Override // yd1
    public final boolean G() {
        ps8 ps8Var = this.x1.d;
        return ps8Var != null && ps8Var.l();
    }

    @Override // ud1
    public final boolean e() {
        PhotoViewer photoViewer = this.x1;
        w41 w41Var = photoViewer.w7;
        if (w41Var == null || w41.x != w41Var) {
            return photoViewer.c2(photoViewer.i0);
        }
        return false;
    }

    @Override // ud1
    public final boolean g() {
        return true;
    }

    @Override // ud1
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
        int p1 = j6c.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = j6c.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.P(canvas, xn0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (hwa.Y && ((b = this.x1.p4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // ud1
    public final boolean l(float f, float f2) {
        return (this.s0 || this.x1.w4 == 0) ? false : true;
    }

    @Override // ud1
    public final void w() {
        this.Q.setReversed(true);
        this.Q.getAdapter().c = false;
        this.Q.getAdapter().d = false;
        this.Q.getAdapter().e = false;
        PhotoViewer photoViewer = this.x1;
        zw1 zw1Var = photoViewer.n4;
        qd1 qd1Var = this.Q;
        if (zw1Var != null) {
            qd1Var.getAdapter().q0 = false;
            this.Q.getAdapter().V(photoViewer.n4.v8);
            this.Q.getAdapter().i0 = photoViewer.n4.e != null;
        } else {
            qd1Var.getAdapter().q0 = true;
            this.Q.getAdapter().V(null);
            this.Q.getAdapter().i0 = false;
        }
        this.Q.getAdapter().j0 = false;
        this.Q.setLayoutParams(zdf.e(-1, -1, 51));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // yd1, ud1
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
            yd1 c0 = photoViewer.c0();
            zq8 zq8Var = photoViewer.Z1;
            if (c0 != zq8Var || !zq8Var.P.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.T0.getVisibility() != 0) {
                    if (photoViewer.N) {
                        yd1 c02 = photoViewer.c0();
                        zq8 zq8Var2 = photoViewer.Z1;
                        if (c02 != zq8Var2 || !zq8Var2.P.c()) {
                            z = true;
                            photoViewer.z2(z);
                            return;
                        }
                    }
                    z = false;
                    photoViewer.z2(z);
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

    @Override // ud1
    public final void y() {
        qd1 qd1Var = this.Q;
        if (qd1Var != null) {
            qd1Var.setTranslationY(getEditTextHeight());
        }
    }
}
