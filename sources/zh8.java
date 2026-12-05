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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zh8 extends uc1 {
    private final Path t1;
    public final /* synthetic */ PhotoViewer u1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh8(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, z zVar, bua buaVar, FrameLayout frameLayout, hvb hvbVar, rm0 rm0Var, hg8 hg8Var) {
        super(contextThemeWrapper, zVar, buaVar, frameLayout, hvbVar, rm0Var, hg8Var);
        this.u1 = photoViewer;
        this.t1 = new Path();
    }

    @Override // uc1
    public final void A() {
        Drawable[] drawableArr = PhotoViewer.e9;
        this.u1.v2();
    }

    @Override // uc1
    public final void B() {
        z();
        yh8 yh8Var = this.u1.V1;
        if (yh8Var != null) {
            yh8Var.z();
        }
    }

    @Override // uc1
    public final boolean G() {
        oj8 oj8Var = this.u1.d;
        return oj8Var != null && oj8Var.l();
    }

    @Override // qc1
    public final boolean e() {
        PhotoViewer photoViewer = this.u1;
        u31 u31Var = photoViewer.t7;
        if (u31Var == null || u31.x != u31Var) {
            return photoViewer.c2(photoViewer.f0);
        }
        return false;
    }

    @Override // qc1
    public final boolean g() {
        return true;
    }

    @Override // qc1
    public final void h(vm0 vm0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        canvas.save();
        this.t1.rewind();
        this.t1.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.t1);
        PhotoViewer photoViewer = this.u1;
        if (z2) {
            canvas.translate(((-getX()) - photoViewer.Z1.getX()) + f2, ((-getY()) - photoViewer.Z1.getY()) + f3);
        } else {
            canvas.translate(f2, f3);
        }
        int p1 = lvb.p1(1.0f, z ? -8882056 : -14277082);
        boolean z3 = false;
        int p12 = lvb.p1(1.0f, z2 ? z ? 0 : 855638016 : 1140850688);
        boolean z4 = !z;
        if (!z && z2) {
            z3 = true;
        }
        photoViewer.Q(canvas, vm0Var, p1, p12, false, z4, z3);
        canvas.restore();
    }

    @Override // android.view.View
    public final void invalidate() {
        byte b;
        if (tla.Y && ((b = this.u1.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override // qc1
    public final boolean l(float f, float f2) {
        return (this.p0 || this.u1.t4 == 0) ? false : true;
    }

    @Override // qc1
    public final void w() {
        this.N.setReversed(true);
        this.N.getAdapter().c = false;
        this.N.getAdapter().d = false;
        this.N.getAdapter().e = false;
        PhotoViewer photoViewer = this.u1;
        bw1 bw1Var = photoViewer.k4;
        mc1 mc1Var = this.N;
        if (bw1Var != null) {
            mc1Var.getAdapter().n0 = false;
            this.N.getAdapter().V(photoViewer.k4.s8);
            this.N.getAdapter().f0 = photoViewer.k4.e != null;
        } else {
            mc1Var.getAdapter().n0 = true;
            this.N.getAdapter().V(null);
            this.N.getAdapter().f0 = false;
        }
        this.N.getAdapter().g0 = false;
        this.N.setLayoutParams(j0f.e(-1, -1, 51));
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
        PhotoViewer photoViewer = this.u1;
        super.x(i - photoViewer.t2.bottom);
        ViewPropertyAnimator animate = photoViewer.G.animate();
        if (photoViewer.K) {
            uc1 d0 = photoViewer.d0();
            zh8 zh8Var = photoViewer.W1;
            if (d0 != zh8Var || !zh8Var.M.c()) {
                f = 1.0f;
                animate.alpha(f).start();
                if (photoViewer.Q0.getVisibility() != 0) {
                    if (photoViewer.K) {
                        uc1 d02 = photoViewer.d0();
                        zh8 zh8Var2 = photoViewer.W1;
                        if (d02 != zh8Var2 || !zh8Var2.M.c()) {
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
        if (photoViewer.Q0.getVisibility() != 0) {
        }
    }

    @Override // qc1
    public final void y() {
        mc1 mc1Var = this.N;
        if (mc1Var != null) {
            mc1Var.setTranslationY(getEditTextHeight());
        }
    }
}
