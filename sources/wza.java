// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class wza extends FrameLayout {
    public static final /* synthetic */ int T = 0;
    public s79 H;
    public yka I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final u42 N;
    public ci5 O;
    public boolean P;
    public final Paint Q;
    public z6c R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public rh3 d;
    public no9 e;
    public no9 f;
    public kya h;
    public sya n;
    public uya r;
    public iya s;
    public rya w;
    public c97 x;
    public int y;

    public wza(Context context) {
        super(context);
        this.N = new u42();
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
            int u0 = d7c.u0(d7c.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            ei5 ei5Var = this.O.c;
            return ei5.i(ei5Var.a(0), ei5Var.a(1), ei5Var.G);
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
        s79 s79Var = this.H;
        if (s79Var == null || s79Var.getVisibility() != 0) {
            return;
        }
        bn9 fastScroll = this.h.getFastScroll();
        if (fastScroll != null) {
            float M = cn.M(36.0f) + fastScroll.getScrollBarY();
            if (this.y == 9) {
                M += cn.M(64.0f);
            }
            int i = this.y;
            if (i == 8 || a1b.z0(i)) {
                M += cn.M(42.0f);
            }
            float measuredWidth = (getMeasuredWidth() - this.H.getMeasuredWidth()) - cn.M(16.0f);
            this.H.setPivotX(r2.getMeasuredWidth());
            this.H.setPivotY(0.0f);
            this.H.setTranslationX(measuredWidth);
            this.H.setTranslationY(M);
        }
        if (fastScroll.getProgress() > 0.85f) {
            a1b.s1(this, null, false);
        }
    }

    public final boolean e() {
        ci5 ci5Var = this.O;
        return ci5Var != null && ci5Var.g();
    }

    public final void f(d1b d1bVar) {
        if (e()) {
            d1bVar.d0 = false;
            d1bVar.c0 = false;
            d1bVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(d1bVar);
        int i = this.s.J;
        d1bVar.e0 = U >= 0 && U < i;
        int i2 = U % i;
        d1bVar.c0 = i2 == 0;
        d1bVar.d0 = i2 == i - 1;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof d1b) {
                f((d1b) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.S || super.verifyDrawable(drawable);
    }
}
