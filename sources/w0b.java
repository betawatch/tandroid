// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class w0b extends FrameLayout {
    public static final /* synthetic */ int T = 0;
    public p89 H;
    public aha I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final w42 N;
    public gi5 O;
    public boolean P;
    public final Paint Q;
    public h8c R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public th3 d;
    public np9 e;
    public np9 f;
    public kza h;
    public sza n;
    public uza r;
    public iza s;
    public rza w;
    public r97 x;
    public int y;

    public w0b(Context context) {
        super(context);
        this.N = new w42();
        this.Q = new Paint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDrawPageBackground(boolean z) {
        if (this.P != z) {
            this.P = z;
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWallpaper(Drawable drawable) {
        Drawable drawable2 = this.S;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.S = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        int min = Math.min(0, this.h.getTop());
        int max = Math.max(getHeight(), this.h.getBottom());
        int M = cn.M(2.0f);
        if (this.S != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.S.setBounds(i, min, getWidth() + M, max);
            this.S.draw(canvas);
            canvas.restore();
            return;
        }
        if (this.P) {
            int u0 = l8c.u0(l8c.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            ii5 ii5Var = this.O.c;
            return ii5.i(ii5Var.a(0), ii5Var.a(1), ii5Var.G);
        }
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            this.h.getClass();
            if (RecyclerView.U(childAt) == 0) {
                return childAt.getTop();
            }
        }
        return Float.NaN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        c(canvas);
        super.dispatchDraw(canvas);
        p89 p89Var = this.H;
        if (p89Var == null || p89Var.getVisibility() != 0) {
            return;
        }
        bo9 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = cn.M(36.0f) + fastScroll.getScrollBarY();
            if (this.y == 9) {
                M += cn.M(64.0f);
            }
            int i = this.y;
            if (i == 8 || a2b.z0(i)) {
                M += cn.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.H.getMeasuredWidth()) - cn.M(16.0f);
            this.H.setPivotX(r2.getMeasuredWidth());
            this.H.setPivotY(0.0f);
            this.H.setTranslationX(measuredWidth);
            this.H.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            a2b.s1(this, null, false);
        }
    }

    public final boolean e() {
        gi5 gi5Var = this.O;
        return gi5Var != null && gi5Var.g();
    }

    public final void f(d2b d2bVar) {
        if (e()) {
            d2bVar.d0 = false;
            d2bVar.c0 = false;
            d2bVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(d2bVar);
        int i = this.s.J;
        d2bVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        d2bVar.c0 = i2 == 0;
        d2bVar.d0 = i2 == i - 1;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof d2b) {
                f((d2b) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S || super.verifyDrawable(drawable);
    }
}
