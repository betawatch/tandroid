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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zc5 extends ry7 {
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public final Paint k0;
    public Boolean l0;
    public final /* synthetic */ ad5 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc5(ad5 ad5Var, Activity activity) {
        super(activity);
        this.m0 = ad5Var;
        new Paint(1);
        this.k0 = new Paint(1);
    }

    private void setLightStatusBar(int i) {
        boolean z = an.B(i) >= 0.721f;
        Boolean bool = this.l0;
        if (bool == null || bool.booleanValue() != z) {
            View view = this.m0.fragmentView;
            this.l0 = Boolean.valueOf(z);
            an.r3(view, z);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        bqd bqdVar;
        ww5 ww5Var;
        a aVar2;
        ad5 ad5Var = this.m0;
        Paint paint = ad5Var.O;
        vt0 vt0Var = ad5Var.H;
        if (!ad5Var.f) {
            boolean z = ad5Var.h;
            float f = ad5Var.n;
            if (z) {
                float f2 = f + 0.016f;
                ad5Var.n = f2;
                if (f2 > 3.0f) {
                    ad5Var.h = false;
                }
            } else {
                float f3 = f - 0.016f;
                ad5Var.n = f3;
                if (f3 < 1.0f) {
                    ad5Var.h = true;
                }
            }
        }
        ad5Var.r = (ad5Var.c.getLayoutManager() != null ? ad5Var.c.getLayoutManager().m(0) : null) == null ? 0 : Math.round(ad5Var.y0() + r3.getBottom());
        FrameLayout x0 = ad5Var.x0();
        int M = an.M(16.0f) + x0.getBottom();
        float f4 = 1.0f - ((ad5Var.r - M) / (ad5Var.N - M));
        ad5Var.w = f4;
        ad5Var.w = Utilities.i(f4, 1.0f, 0.0f);
        int M2 = an.M(16.0f) + x0.getBottom();
        int i = ad5Var.r;
        if (i < M2) {
            ad5Var.r = M2;
            i = M2;
        }
        float f5 = ad5Var.y;
        ad5Var.y = 0.0f;
        if (i < an.M(30.0f) + M2) {
            ad5Var.y = ((an.M(30.0f) + M2) - ad5Var.r) / an.M(30.0f);
        }
        if (ad5Var.L) {
            ad5Var.y = 1.0f;
            ad5Var.w = 1.0f;
        }
        if (f5 != ad5Var.y) {
            ad5Var.c.invalidate();
        }
        ad5Var.B0(ad5Var.w);
        int measuredHeight = x0.getMeasuredHeight();
        int i2 = ad5Var.r;
        int measuredHeight2 = vt0Var.getMeasuredHeight();
        nj6 nj6Var = (nj6) vt0Var.c;
        FrameLayout frameLayout = (FrameLayout) vt0Var.e;
        TextView textView = (TextView) vt0Var.b;
        FrameLayout frameLayout2 = (FrameLayout) vt0Var.d;
        float max = Math.max((((((measuredHeight - ad5Var.M) - textView.getMeasuredHeight()) / 2.0f) + ad5Var.M) - vt0Var.getTop()) - textView.getTop(), an.M(16.0f) + (i2 - ((measuredHeight2 + measuredHeight) - ad5Var.M)));
        vt0Var.setTranslationY(max);
        frameLayout2.setTranslationY(((-max) / 4.0f) + an.M(16.0f) + an.M(16.0f));
        float f6 = ad5Var.w;
        float z2 = jl4.z(1.0f, f6, 0.4f, 0.6f);
        float f7 = 1.0f - (f6 > 0.5f ? (f6 - 0.5f) / 0.5f : 0.0f);
        frameLayout2.setScaleX(z2);
        frameLayout2.setScaleY(z2);
        frameLayout2.setAlpha(f7);
        frameLayout.setAlpha(f7);
        nj6Var.setAlpha(f7);
        if (ad5Var.H0()) {
            int i3 = f7 > 0.0f ? 0 : 4;
            frameLayout2.setVisibility(i3);
            frameLayout.setVisibility(i3);
            nj6Var.setVisibility(i3);
        }
        ad5Var.e.setAlpha(1.0f - ad5Var.w);
        ad5Var.e.setTranslationY((frameLayout2.getY() + vt0Var.getY()) - an.M(30.0f));
        float M3 = an.M(72.0f) - textView.getLeft();
        float f8 = ad5Var.w;
        textView.setTranslationX(ad5Var.H0() ? 0.0f : (1.0f - c93.h.getInterpolation(1.0f - (f8 > 0.3f ? (f8 - 0.3f) / 0.7f : 0.0f))) * M3);
        if (!ad5Var.f) {
            invalidate();
        }
        ad5Var.a.d(0, (-getMeasuredWidth()) * 0.1f * ad5Var.n, 0, getMeasuredWidth(), 0.0f, getMeasuredHeight());
        if (ad5Var.Q) {
            int themedColor = ad5Var.getThemedColor(fqd.U6);
            Paint paint2 = this.k0;
            paint2.setColor(themedColor);
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint2);
        } else {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), ad5Var.a.f);
        }
        int f9 = fr2.f(f7, ad5Var.getThemedColor(fqd.d5), ad5Var.getThemedColor(ad5Var.Q ? fqd.A6 : fqd.Ck));
        aVar = ((e) ad5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) ad5Var).actionBar;
            aVar2.getBackButton().setColorFilter(f9);
        }
        textView.setTextColor(f9);
        paint.setAlpha((int) ((1.0f - f7) * 255.0f));
        ad5Var.A0(paint.getAlpha() > 0);
        int i4 = fqd.Bk;
        bqdVar = ((e) ad5Var).resourceProvider;
        setLightStatusBar(fqd.s(fqd.u0(i4, bqdVar), paint.getColor()));
        if (!ad5Var.H0()) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), x0.getMeasuredHeight(), paint);
        }
        super.dispatchDraw(canvas);
        if (f7 > 0.01f || !ad5Var.v0()) {
            return;
        }
        ww5Var = ((e) ad5Var).parentLayout;
        ((ActionBarLayout) ww5Var).o(canvas, q28.d4, x0.getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        Layout layout;
        float f;
        a aVar2;
        ad5 ad5Var = this.m0;
        if (ad5Var.H0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        aVar = ((e) ad5Var).actionBar;
        if (aVar != null) {
            aVar2 = ((e) ad5Var).actionBar;
            ImageView backButton = aVar2.getBackButton();
            if (backButton != null && backButton.getVisibility() == 0) {
                if (motionEvent.getAction() == 0) {
                    RectF rectF = an.P;
                    if (tne.c(backButton, this, rectF) && rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                        this.j0 = true;
                    }
                }
                if (this.j0) {
                    boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                    if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                        return dispatchTouchEvent;
                    }
                    this.j0 = false;
                    return dispatchTouchEvent;
                }
            }
        }
        vt0 vt0Var = ad5Var.H;
        float x = vt0Var.getX();
        FrameLayout frameLayout = (FrameLayout) vt0Var.e;
        FrameLayout frameLayout2 = (FrameLayout) vt0Var.d;
        nj6 nj6Var = (nj6) vt0Var.c;
        float x2 = nj6Var.getX() + x;
        float y = nj6Var.getY() + vt0Var.getY();
        RectF rectF2 = an.P;
        rectF2.set(x2, y, nj6Var.getMeasuredWidth() + x2, nj6Var.getMeasuredHeight() + y);
        if ((!rectF2.contains(motionEvent.getX(), motionEvent.getY()) && !this.h0) || ad5Var.c.M1 || (layout = nj6Var.getLayout()) == null) {
            f = 1.0f;
        } else {
            CharSequence text = layout.getText();
            f = 1.0f;
            if (text instanceof Spanned) {
                Spanned spanned = (Spanned) text;
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
                if (clickableSpanArr != null && clickableSpanArr.length > 0 && ad5Var.y < 1.0f) {
                    motionEvent.offsetLocation(-x2, -y);
                    if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                        this.h0 = true;
                    } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        this.h0 = false;
                    }
                    nj6Var.dispatchTouchEvent(motionEvent);
                    return true;
                }
            }
        }
        float x3 = frameLayout2.getX() + vt0Var.getX();
        float y2 = frameLayout2.getY() + vt0Var.getY();
        boolean isClickable = frameLayout2.isClickable();
        rectF2.set(x3, y2, frameLayout2.getMeasuredWidth() + x3, frameLayout2.getMeasuredHeight() + y2);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.g0) && !ad5Var.c.M1 && isClickable && ad5Var.y < f) {
            motionEvent.offsetLocation(-x3, -y2);
            if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
                this.g0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.g0 = false;
            }
            frameLayout2.dispatchTouchEvent(motionEvent);
            return true;
        }
        float x4 = frameLayout.getX() + vt0Var.getX();
        float y3 = frameLayout.getY() + vt0Var.getY();
        rectF2.set(x4, y3, frameLayout.getMeasuredWidth() + x4, frameLayout.getMeasuredHeight() + y3);
        if ((rectF2.contains(motionEvent.getX(), motionEvent.getY()) || this.i0) && !ad5Var.c.M1 && ad5Var.y < f) {
            motionEvent.offsetLocation(-x4, -y3);
            if (motionEvent.getAction() == 0) {
                this.i0 = true;
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                this.i0 = false;
            }
            frameLayout.dispatchTouchEvent(motionEvent);
            if (this.i0) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ad5 ad5Var = this.m0;
        if (view != ad5Var.z0() || ad5Var.H0()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(0, ad5Var.x0().getBottom(), getMeasuredWidth(), getMeasuredHeight());
        super.drawChild(canvas, view, j);
        canvas.restore();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // ry7, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        ww5 ww5Var;
        int i3;
        int i4;
        vh6 vh6Var;
        ww5 ww5Var2;
        ad5 ad5Var = this.m0;
        vt0 vt0Var = ad5Var.H;
        ad5Var.L = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        ww5Var = ((e) ad5Var).parentLayout;
        if (ww5Var != null) {
            ww5Var2 = ((e) ad5Var).parentLayout;
            if (((ActionBarLayout) ww5Var2).W0) {
                i3 = 0;
                ad5Var.M = i3;
                vt0Var.measure(i, 0);
                ViewGroup.LayoutParams layoutParams = ad5Var.e.getLayoutParams();
                i4 = ad5Var.I;
                if (i4 <= 0) {
                    i4 = vt0Var.getMeasuredHeight();
                }
                layoutParams.height = i4;
                vh6Var = ad5Var.J;
                if (vh6Var instanceof em4) {
                    em4 em4Var = (em4) vh6Var;
                    em4Var.M = ad5Var.x0().getMeasuredHeight();
                    em4Var.o1();
                    ((em4) ad5Var.J).S = 0;
                }
                super.onMeasure(i, i2);
                if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
                    ad5Var.E0();
                    return;
                }
                return;
            }
        }
        i3 = an.m;
        ad5Var.M = i3;
        vt0Var.measure(i, 0);
        ViewGroup.LayoutParams layoutParams2 = ad5Var.e.getLayoutParams();
        i4 = ad5Var.I;
        if (i4 <= 0) {
        }
        layoutParams2.height = i4;
        vh6Var = ad5Var.J;
        if (vh6Var instanceof em4) {
        }
        super.onMeasure(i, i2);
        if (((getMeasuredWidth() + getMeasuredHeight()) << 16) == 0) {
        }
    }
}
