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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xl4 extends FrameLayout implements fq7 {
    public a89 H;
    public ArrayList I;
    public int J;
    public ey9 a;
    public mm2 b;
    public eoa c;
    public eoa d;
    public SharedPreferences e;
    public boolean f;
    public boolean h;
    public boolean n;
    public sl4 r;
    public boolean s;
    public int w;
    public LinearLayout x;
    public TextView y;

    public static float a(DisplayMetrics displayMetrics, float f) {
        return s3i.a(f, pm.M(16.0f), displayMetrics.widthPixels - pm.M(72.0f));
    }

    public static float b(DisplayMetrics displayMetrics, float f) {
        return s3i.a(f, pm.M(16.0f), displayMetrics.heightPixels - pm.M(72.0f));
    }

    private List<pl4> getBuiltInDebugItems() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new pl4("Theme"));
        arrayList.add(new pl4("Draw action bar shadow", new yn3((byte) 5)));
        arrayList.add(new pl4(md6.M0(2131751570, null)));
        arrayList.add(new pl4(md6.M0(yda.F0 ? 2131751561 : 2131751553, null), new sl4(this, (byte) 0)));
        arrayList.add(new pl4(eve.I.o() ? "Switch to day theme" : "Switch to dark theme", new yn3((byte) 6)));
        arrayList.add(new pl4(md6.M0(2131751536, null), new sl4(this, (byte) 1)));
        return arrayList;
    }

    public final void c(final boolean z) {
        ey9 ey9Var = this.a;
        ArrayList arrayList = this.I;
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            this.x.setVisibility(0);
            arrayList.clear();
            if (getContext() instanceof LaunchActivity) {
                hm5 O = ((LaunchActivity) getContext()).O();
                if (O instanceof ql4) {
                    arrayList.addAll(((ql4) O).H());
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
        final float translationX = ey9Var.getTranslationX();
        final float translationY = ey9Var.getTranslationY();
        eoa eoaVar = new eoa(new jl4(z ? 0.0f : 1000.0f));
        foa k = op1.k(1000.0f, 900.0f, 1.0f);
        k.i = z ? 1000.0f : 0.0f;
        eoaVar.m = k;
        eoaVar.b(new gt3() { // from class: tl4
            @Override // gt3
            public final void a(eoa eoaVar2, float f, float f2) {
                float f3 = f / 1000.0f;
                xl4 xl4Var = xl4.this;
                LinearLayout linearLayout = xl4Var.x;
                linearLayout.setAlpha(f3);
                float M = pm.M(8.0f);
                float f4 = translationX;
                linearLayout.setTranslationX(pm.V1(f4 - M, 0.0f, f3));
                float M2 = pm.M(8.0f);
                float f5 = translationY;
                linearLayout.setTranslationY(pm.V1(f5 - M2, 0.0f, f3));
                ey9 ey9Var2 = xl4Var.a;
                linearLayout.setPivotX(ey9Var2.getTranslationX() + pm.M(28.0f));
                linearLayout.setPivotY(ey9Var2.getTranslationY() + pm.M(28.0f));
                if (linearLayout.getWidth() != 0) {
                    linearLayout.setScaleX(pm.V1(ey9Var2.getWidth() / linearLayout.getWidth(), 1.0f, f3));
                }
                if (linearLayout.getHeight() != 0) {
                    linearLayout.setScaleY(pm.V1(ey9Var2.getHeight() / linearLayout.getHeight(), 1.0f, f3));
                }
                ey9Var2.setTranslationX(pm.V1(f4, (xl4Var.getWidth() / 2.0f) - pm.M(28.0f), f3));
                ey9Var2.setTranslationY(pm.V1(f5, (xl4Var.getHeight() / 2.0f) - pm.M(28.0f), f3));
                ey9Var2.setAlpha(1.0f - f3);
                window.setStatusBarColor(im2.f(f3, xl4Var.w, 2046820352));
                xl4Var.invalidate();
            }
        });
        eoaVar.a(new ft3() { // from class: ul4
            @Override // ft3
            public final void a(eoa eoaVar2, boolean z2, float f, float f2) {
                xl4 xl4Var = xl4.this;
                ey9 ey9Var2 = xl4Var.a;
                ey9Var2.setTranslationX(translationX);
                ey9Var2.setTranslationY(translationY);
                if (z) {
                    return;
                }
                xl4Var.x.setVisibility(8);
            }
        });
        eoaVar.h();
    }

    public final void d() {
        km9 g0 = eve.g0(pm.M(56.0f), eve.v0(null, eve.J9, false), eve.v0(null, eve.K9, false));
        Drawable mutate = getResources().getDrawable(R.drawable.floating_shadow).mutate();
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        mutate.setColorFilter(new PorterDuffColorFilter(-16777216, mode));
        mm2 mm2Var = new mm2(mutate, g0, 0, 0);
        int M = pm.M(56.0f);
        int M2 = pm.M(56.0f);
        mm2Var.e = M;
        mm2Var.f = M2;
        this.b = mm2Var;
        Drawable drawable = getResources().getDrawable(R.drawable.popup_fixed_alert3);
        fwe.x(this, drawable, eve.b5, null, mode);
        this.x.setBackground(drawable);
        fwe.X(this.y, eve.d5, null);
        invalidate();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.w4) {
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
        ey9 ey9Var = this.a;
        ey9Var.setTranslationX((f == -1.0f || f >= ((float) displayMetrics.widthPixels) / 2.0f) ? a(displayMetrics, 2.1474836E9f) : a(displayMetrics, -2.1474836E9f));
        ey9Var.setTranslationY(f2 == -1.0f ? b(displayMetrics, 2.1474836E9f) : b(displayMetrics, f2));
        eoa eoaVar = new eoa(ey9Var, eoa.o, ey9Var.getTranslationX());
        foa foaVar = new foa(ey9Var.getTranslationX());
        foaVar.b(650.0f);
        foaVar.a(0.75f);
        eoaVar.m = foaVar;
        this.c = eoaVar;
        eoa eoaVar2 = new eoa(ey9Var, eoa.p, ey9Var.getTranslationY());
        foa foaVar2 = new foa(ey9Var.getTranslationY());
        foaVar2.b(650.0f);
        foaVar2.a(0.75f);
        eoaVar2.m = foaVar2;
        this.d = eoaVar2;
        jq7.e().b(this, jq7.w4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.c.d();
        this.d.d();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        ey9 ey9Var = this.a;
        ey9Var.setTranslationX(a(displayMetrics, ey9Var.getTranslationX() >= ((float) displayMetrics.widthPixels) / 2.0f ? 2.1474836E9f : -2.1474836E9f));
        ey9Var.setTranslationY(b(displayMetrics, ey9Var.getTranslationY()));
        this.c.m.i = ey9Var.getTranslationX();
        this.d.m.i = ey9Var.getTranslationY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.d();
        this.d.d();
        jq7.e().n(this, jq7.w4);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        ey9 ey9Var = this.a;
        canvas.translate(ey9Var.getTranslationX(), ey9Var.getTranslationY());
        canvas.scale(ey9Var.getScaleX(), ey9Var.getScaleY(), ey9Var.getPivotX(), ey9Var.getPivotY());
        this.b.setAlpha((int) (ey9Var.getAlpha() * 255.0f));
        this.b.setBounds(ey9Var.getLeft(), ey9Var.getTop(), ey9Var.getRight(), ey9Var.getBottom());
        this.b.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.s;
    }
}
