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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yl8 extends ed1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl8(PhotoViewer photoViewer, Context context, z zVar, oya oyaVar, FrameLayout frameLayout, k0c k0cVar, an0 an0Var, gk8 gk8Var) {
        super(context, zVar, oyaVar, frameLayout, k0cVar, an0Var, gk8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // ed1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.f9;
        this.u1.w2();
    }

    @Override // ed1
    public final void B() {
        z();
        zl8 zl8Var = this.u1.W1;
        if (zl8Var != null) {
            zl8Var.z();
        }
    }

    @Override // ed1
    public final boolean G() {
        qn8 qn8Var = this.u1.d;
        return qn8Var != null && qn8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.u1;
        qn8 qn8Var = photoViewer.d;
        D(qn8Var != null && qn8Var.l() && (photoViewer.V1.M.c() || !(photoViewer.s1 || TextUtils.isEmpty(photoViewer.d0().getText()))), true);
    }

    @Override // ad1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        b41 b41Var = photoViewer.t7;
        if (b41Var == null || b41.x != b41Var) {
            return photoViewer.d2(photoViewer.f0);
        }
        return false;
    }

    @Override // ad1
    public final void h(en0 en0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int p1 = p0c.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = p0c.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, en0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (hqa.X && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // ad1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // ed1, ad1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // ed1, ad1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.u1;
        e7 e7Var = photoViewer.f1;
        float f2 = 1.0f - f;
        e7Var.setAlpha((e7Var.getTag() != null ? 1 : 0) * f2);
        ah6 ah6Var = photoViewer.g1;
        ah6Var.setAlpha((ah6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.Y7;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // ad1
    public final void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        zv1 zv1Var = photoViewer.k4;
        wc1 wc1Var = this.N;
        if (zv1Var != null) {
            wc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.u8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            wc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // ed1, ad1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.u1;
        super.x(i - photoViewer.t2.bottom);
        b41 b41Var = b41.x;
        if (b41Var != null) {
            b41Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.S0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.Q0.getHeight())).setDuration(250L).setInterpolator(kb.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.G.animate();
        if (photoViewer.K) {
            ed1 d0 = photoViewer.d0();
            zl8 zl8Var = photoViewer.W1;
            if (d0 != zl8Var || !zl8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        ed1 d02 = photoViewer.d0();
                        zl8 zl8Var2 = photoViewer.W1;
                        if (d02 != zl8Var2 || !zl8Var2.M.c()) {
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
        if (photoViewer.Q0.getVisibility() != 0) {
        }
    }

    @Override // ad1
    public final void y() {
        wc1 wc1Var = this.N;
        if (wc1Var != null) {
            wc1Var.setTranslationY(((-getEditTextHeight()) - bm.M(14.0f)) - this.M.l);
        }
    }
}
