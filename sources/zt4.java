// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zt4 extends FrameLayout implements m28 {
    public pn9 H;
    public ArrayList I;
    public int J;
    public qfa a;
    public jr2 b;
    public a8b c;
    public a8b d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public ut4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return lzg.a(f, an.M(16.0f), displayMetrics.widthPixels - an.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return lzg.a(f, an.M(16.0f), displayMetrics.heightPixels - an.M(72.0f));
    }

    private List<rt4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new rt4("Theme"));
        arrayList.add(new rt4("Draw action bar shadow", new wt3((byte) 5)));
        arrayList.add(new rt4(oo6.M0(2131751570, null)));
        arrayList.add(new rt4(oo6.M0(pwa.F0 ? 2131751561 : 2131751553, null), new ut4(this, (byte) 0)));
        arrayList.add(new rt4(fqd.I.o() ? "Switch to day theme" : "Switch to dark theme", new wt3((byte) 6)));
        arrayList.add(new rt4(oo6.M0(2131751536, null), new ut4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        qfa qfaVar = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                ww5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof st4) {
                    arrayList.addAll(((st4) O).H());
                }
                ActionBarLayout actionBarLayout = ((LaunchActivity) getContext()).u0;
                if (actionBarLayout != null) {
                    arrayList.addAll(actionBarLayout.H());
                }
                ActionBarLayout actionBarLayout2 = ((LaunchActivity) getContext()).t0;
                if (actionBarLayout2 != null) {
                    arrayList.addAll(actionBarLayout2.H());
                }
            }
            arrayList.addAll(getBuiltInDebugItems());
            this.H.getAdapter().f();
        }
        final Window window = ((Activity) getContext()).getWindow();
        if (z) {
            this.w = window.getStatusBarColor();
        }
        final float translationX = qfaVar.getTranslationX();
        final float translationY = qfaVar.getTranslationY();
        a8b a8bVar = new a8b(new lt4(z ? 0.0f : 1000.0f));
        b8b k = wr1.k(1000.0f, 900.0f, 1.0f);
        k.i = z ? 1000.0f : 0.0f;
        a8bVar.m = k;
        a8bVar.b(new fz3() { // from class: vt4
            @Override // fz3
            public final void a(a8b a8bVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                zt4 zt4Var = zt4.this;
                LinearLayout linearLayout = zt4Var.x;
                linearLayout.setAlpha(f3);
                float M = an.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(an.V1(f4 - M, 0.0f, f3));
                float M2 = an.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(an.V1(f5 - M2, 0.0f, f3));
                qfa qfaVar2 = zt4Var.a;
                linearLayout.setPivotX(qfaVar2.getTranslationX() + an.M(28.0f));
                linearLayout.setPivotY(qfaVar2.getTranslationY() + an.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(an.V1(qfaVar2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(an.V1(qfaVar2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                qfaVar2.setTranslationX(an.V1(f4, (zt4Var.getWidth() / 2.0f) - an.M(28.0f), f3));
                qfaVar2.setTranslationY(an.V1(f5, (zt4Var.getHeight() / 2.0f) - an.M(28.0f), f3));
                qfaVar2.setAlpha(1.0f - f3);
                window.setStatusBarColor(fr2.f(f3, zt4Var.w, 2046820352));
                zt4Var.invalidate();
            }
        });
        a8bVar.a(new ez3() { // from class: wt4
            @Override // ez3
            public final void a(a8b a8bVar2, boolean z2, float f, float f2) {
                zt4 zt4Var = zt4.this;
                qfa qfaVar2 = zt4Var.a;
                qfaVar2.setTranslationX(translationX);
                qfaVar2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                zt4Var.x.setVisibility(8);
            }
        });
        a8bVar.h();
    }

    public final void d() {
        f3a g0 = fqd.g0(an.M(56.0f), fqd.v0(null, fqd.J9, false), fqd.v0(null, fqd.K9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        jr2 jr2Var = new jr2(mutate, g0, 0, 0);
        int M = an.M(56.0f);
        int M2 = an.M(56.0f);
        jr2Var.e = M;
        jr2Var.f = M2;
        this.b = jr2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        hrd.x(this, drawable, fqd.b5, null, mode);
        this.x.setBackground(drawable);
        hrd.X(this.y, fqd.d5, null);
        invalidate();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.w4) {
            d();
            this.H.getAdapter().f();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        LinearLayout linearLayout = this.x;
        if (view == linearLayout) {
            canvas.drawColor(Color.argb((int) (linearLayout.getAlpha() * 122.0f), 0, 0, 0));
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        SharedPreferences sharedPreferences = this.e;
        float f = sharedPreferences.getFloat("x", -1.0f);
        float f2 = sharedPreferences.getFloat("y", -1.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        qfa qfaVar = this.a;
        qfaVar.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        qfaVar.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        a8b a8bVar = new a8b(qfaVar, a8b.o, qfaVar.getTranslationX());
        b8b b8bVar = new b8b(qfaVar.getTranslationX());
        b8bVar.b(650.0f);
        b8bVar.a(0.75f);
        a8bVar.m = b8bVar;
        this.c = a8bVar;
        a8b a8bVar2 = new a8b(qfaVar, a8b.p, qfaVar.getTranslationY());
        b8b b8bVar2 = new b8b(qfaVar.getTranslationY());
        b8bVar2.b(650.0f);
        b8bVar2.a(0.75f);
        a8bVar2.m = b8bVar2;
        this.d = a8bVar2;
        q28.e().b(this, q28.w4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        qfa qfaVar = this.a;
        qfaVar.setTranslationX(a(displayMetrics, qfaVar.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        qfaVar.setTranslationY(b(displayMetrics, qfaVar.getTranslationY()));
        this.c.m.i = qfaVar.getTranslationX();
        this.d.m.i = qfaVar.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        q28.e().n(this, q28.w4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        qfa qfaVar = this.a;
        canvas.translate(qfaVar.getTranslationX(), qfaVar.getTranslationY());
        canvas.scale(qfaVar.getScaleX(), qfaVar.getScaleY(), qfaVar.getPivotX(), qfaVar.getPivotY());
        this.b.setAlpha((int) (qfaVar.getAlpha() * 255.0f));
        this.b.setBounds(qfaVar.getLeft(), qfaVar.getTop(), qfaVar.getRight(), qfaVar.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
