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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class we8 extends wb1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we8(PhotoViewer photoViewer, Context context, z zVar, rqa rqaVar, FrameLayout frameLayout, trb trbVar, tl0 tl0Var, fd8 fd8Var) {
        super(context, zVar, rqaVar, frameLayout, trbVar, tl0Var, fd8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // wb1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.u1.v2();
    }

    @Override // wb1
    public final void B() {
        z();
        xe8 xe8Var = this.u1.W1;
        if (xe8Var != null) {
            xe8Var.z();
        }
    }

    @Override // wb1
    public final boolean G() {
        mg8 mg8Var = this.u1.d;
        return mg8Var != null && mg8Var.l();
    }

    public final void I() {
        PhotoViewer photoViewer = this.u1;
        mg8 mg8Var = photoViewer.d;
        D(mg8Var != null && mg8Var.l() && (photoViewer.V1.M.c() || !(photoViewer.s1 || TextUtils.isEmpty(photoViewer.d0().getText()))), true);
    }

    @Override // sb1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        w21 w21Var = photoViewer.t7;
        if (w21Var == null || w21.x != w21Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // sb1
    public final void h(xl0 xl0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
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
        int p1 = xrb.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = xrb.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.P(canvas, xl0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (qia.Z && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // sb1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // wb1, sb1
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        I();
    }

    @Override // wb1, sb1
    public final void u(float f) {
        super.u(f);
        PhotoViewer photoViewer = this.u1;
        c7 c7Var = photoViewer.f1;
        float f2 = 1.0f - f;
        c7Var.setAlpha((c7Var.getTag() != null ? 1 : 0) * f2);
        bc6 bc6Var = photoViewer.g1;
        bc6Var.setAlpha((bc6Var.getTag() != null ? 1 : 0) * f2);
        FrameLayout frameLayout = photoViewer.X7;
        frameLayout.setAlpha(f2 * (frameLayout.getTag() != null ? 1 : 0));
    }

    @Override // sb1
    public final void w() {
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        cv1 cv1Var = photoViewer.k4;
        ob1 ob1Var = this.N;
        if (cv1Var != null) {
            ob1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            ob1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // wb1, sb1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i) {
        float f;
        PhotoViewer photoViewer = this.u1;
        super.x(i - photoViewer.t2.bottom);
        w21 w21Var = w21.x;
        if (w21Var != null) {
            w21Var.l();
        }
        I();
        FrameLayout frameLayout = photoViewer.S0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.animate().translationY(-Math.max(0, (i - r1.bottom) - photoViewer.Q0.getHeight())).setDuration(250L).setInterpolator(hb.w).start();
        }
        ViewPropertyAnimator animate = photoViewer.G.animate();
        if (photoViewer.K) {
            wb1 d0 = photoViewer.d0();
            xe8 xe8Var = photoViewer.W1;
            if (d0 != xe8Var || !xe8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        wb1 d02 = photoViewer.d0();
                        xe8 xe8Var2 = photoViewer.W1;
                        if (d02 != xe8Var2 || !xe8Var2.M.c()) {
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

    @Override // sb1
    public final void y() {
        ob1 ob1Var = this.N;
        if (ob1Var != null) {
            ob1Var.setTranslationY(((-getEditTextHeight()) - hl.M(14.0f)) - this.M.l);
        }
    }
}
