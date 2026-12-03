// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w45 extends gp7 {
    public final Paint A0;
    public Boolean B0;
    public final /* synthetic */ x45 C0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w45(x45 x45Var, Activity activity) {
        super(activity);
        this.C0 = x45Var;
        new Paint(1);
        this.A0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = pl.B(i) >= 0.721f;
        Boolean bool = this.B0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.C0.fragmentView;
            this.B0 = Boolean.valueOf(z);
            pl.o3(view, z);
        }
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        stb stbVar;
        so5 so5Var;
        a aVar2;
        x45 x45Var = this.C0;
        Paint paint = x45Var.L;
        bs0 bs0Var = x45Var.E;
        if (!x45Var.f) {
            boolean z = x45Var.h;
            float f = x45Var.n;
            if (z) {
                float f2 = f + 0.016f;
                x45Var.n = f2;
                if (f2 > 3.0f) {
                    x45Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                x45Var.n = f3;
                if (f3 < 1.0f) {
                    x45Var.h = true;
                }
            }
        }
        x45Var.r = (x45Var.c.getLayoutManager() != null ? x45Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(x45Var.q0() + r3.getBottom());
        FrameLayout p0 = x45Var.p0();
        int M = pl.M(16.0f) + p0.getBottom();
        float f4 = 1.0f - ((x45Var.r - M) / (x45Var.K - M));
        x45Var.w = f4;
        x45Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = pl.M(16.0f) + p0.getBottom();
        int i = x45Var.r;
        if (i < M2) {
            x45Var.r = M2;
            i = M2;
        }
        float f5 = x45Var.y;
        x45Var.y = 0.0f;
        if (i < pl.M(30.0f) + M2) {
            x45Var.y = ((pl.M(30.0f) + M2) - x45Var.r) / pl.M(30.0f);
        }
        if (x45Var.I) {
            x45Var.y = 1.0f;
            x45Var.w = 1.0f;
        }
        if (f5 != x45Var.y) {
            x45Var.c.invalidate();
        }
        x45Var.t0(x45Var.w);
        int measuredHeight = p0.getMeasuredHeight();
        int i2 = x45Var.r;
        int measuredHeight2 = bs0Var.getMeasuredHeight();
        oa6 oa6Var = (oa6) bs0Var.c;
        FrameLayout frameLayout = (FrameLayout) bs0Var.e;
        TextView textView = (TextView) bs0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) bs0Var.d;
        float max = Math.max((((((measuredHeight - x45Var.J) - textView.getMeasuredHeight()) / 2.0f) + x45Var.J) - bs0Var.getTop()) - textView.getTop(), pl.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - x45Var.J)));
        bs0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + pl.M(16.0f) + pl.M(16.0f));
        float f6 = x45Var.w;
        float z2 = en4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        oa6Var.setAlpha(f7);
        if (x45Var.z0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            oa6Var.setVisibility(i3);
        }
        x45Var.e.setAlpha(1.0f - x45Var.w);
        x45Var.e.setTranslationY((frameLayout2.getY() + bs0Var.getY()) - pl.M(30.0f));
        float M3 = pl.M(72.0f) - textView.getLeft();
        float f8 = x45Var.w;
        textView.setTranslationX(x45Var.z0() ? 0.0f : (1.0f - k63.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!x45Var.f) {
            invalidate();
        }
        x45Var.a.d(0, (-getMeasuredWidth()) * 0.1f * x45Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (x45Var.N) {
            int themedColor = x45Var.getThemedColor(wtb.a7);
            Paint paint2 = this.A0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), x45Var.a.f);
        }
        int f9 = mo2.f(f7, x45Var.getThemedColor(wtb.j5), x45Var.getThemedColor(x45Var.N ? wtb.G6 : wtb.Kk));
        aVar = ((e) x45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) x45Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        x45Var.s0(paint.getAlpha() > 0);
        int i4 = wtb.Jk;
        stbVar = ((e) x45Var).resourceProvider;
        setLightStatusBar(wtb.v(wtb.v0(i4, stbVar), paint.getColor()));
        if (!x45Var.z0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), p0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !x45Var.n0()) {
            return;
        }
        so5Var = ((e) x45Var).parentLayout;
        ((ActionBarLayout) so5Var).n(canvas, es7.d4, p0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        x45 x45Var = this.C0;
        if (x45Var.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) x45Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) x45Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = pl.P;
                    if (zoc.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.z0 = true;
                    }
                }
                if (this.z0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.z0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        bs0 bs0Var = x45Var.E;
        float x = bs0Var.getX();
        FrameLayout frameLayout = (FrameLayout) bs0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) bs0Var.d;
        oa6 oa6Var = (oa6) bs0Var.c;
        float x2 = oa6Var.getX() + x;
        float y = oa6Var.getY() + bs0Var.getY();
        RectF rectF2 = pl.P;
        rectF2.set(x2, y, oa6Var.getMeasuredWidth() + x2, oa6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.x0) || x45Var.c.J1 || (layout = oa6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && x45Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.x0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.x0 = false;
                    }
                    oa6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + bs0Var.getX();
        float y2 = frameLayout2.getY() + bs0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.w0) && !x45Var.c.J1 && isClickable && x45Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.w0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.w0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + bs0Var.getX();
        float y3 = frameLayout.getY() + bs0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.y0) && !x45Var.c.J1 && x45Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.y0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.y0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.y0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x45 x45Var = this.C0;
        if (view != x45Var.r0() || x45Var.z0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, x45Var.p0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // gp7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        so5 so5Var;
        int i3;
        int i4;
        w86 w86Var;
        so5 so5Var2;
        x45 x45Var = this.C0;
        bs0 bs0Var = x45Var.E;
        x45Var.I = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        so5Var = ((e) x45Var).parentLayout;
        if (so5Var != null) {
            so5Var2 = ((e) x45Var).parentLayout;
            if (((ActionBarLayout) so5Var2).T0) {
                i3 = 0;
                x45Var.J = i3;
                bs0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = x45Var.e.getLayoutParams();
                i4 = x45Var.F;
                if (i4 <= 0) {
                    i4 = bs0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                w86Var = x45Var.G;
                if (w86Var instanceof mg4) {
                    mg4 mg4Var = (mg4) w86Var;
                    mg4Var.M = x45Var.p0().getMeasuredHeight();
                    mg4Var.o1();
                    ((mg4) x45Var.G).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    x45Var.w0();
                    return;
                }
                return;
            }
        }
        i3 = pl.m;
        x45Var.J = i3;
        bs0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = x45Var.e.getLayoutParams();
        i4 = x45Var.F;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        w86Var = x45Var.G;
        if (w86Var instanceof mg4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
