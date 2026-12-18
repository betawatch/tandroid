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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yq8 extends yd1 {
    private final Path w1;
    public final /* synthetic */ PhotoViewer x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq8(PhotoViewer photoViewer, Context context, z zVar, l4b l4bVar, FrameLayout frameLayout, f6c f6cVar, tn0 tn0Var, hp8 hp8Var) {
        super(context, zVar, l4bVar, frameLayout, f6cVar, tn0Var, hp8Var);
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
        zq8 zq8Var = this.x1.Z1;
        if (zq8Var != null) {
            zq8Var.z();
        }
    }

    @Override // yd1
    public final boolean G() {
        ps8 ps8Var = this.x1.d;
        return ps8Var != null && ps8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.x1;
        ps8 ps8Var = photoViewer.d;
        D(ps8Var != null && ps8Var.l() && (photoViewer.Y1.P.c() || !(photoViewer.v1 || TextUtils.isEmpty(photoViewer.c0().getText()))), true);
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

    @Override // yd1, ud1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // yd1, ud1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.x1;
        e7 e7Var = photoViewer.i1;
        float f2 = 1.0f - f;
        e7Var.setAlpha((e7Var.getTag() != null ? 1 : 0) * f2);
        sl6 sl6Var = photoViewer.j1;
        sl6Var.setAlpha((sl6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.b8;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // ud1
    public final void w() {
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
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // yd1, ud1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.x1;
        super.x(i - photoViewer.w2.bottom);
        w41 w41Var = w41.x;
        if (w41Var != null) {
            w41Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.V0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.T0.getHeight())).setDuration(250L).setInterpolator(kb.w).start();
        }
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
        if (photoViewer.T0.getVisibility() != 0) {
        }
    }

    @Override // ud1
    public final void y() {
        qd1 qd1Var = this.Q;
        if (qd1Var != null) {
            qd1Var.setTranslationY(((-getEditTextHeight()) - cm.M(14.0f)) - this.P.l);
        }
    }
}
