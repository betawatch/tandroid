// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_langpack_getStrings;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wy5 extends e implements tw7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public vy5 J;
    public long K;
    public boolean L;
    public ti6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final gx3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public yvc d;
    public dy0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public k9a s;
    public cd9 w;
    public int x;
    public boolean y;

    public wy5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = znc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new gx3(this, (byte) 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z() {
        String str;
        int i;
        ti6 ti6Var;
        int i2;
        ti6 ti6Var2;
        wy5 wy5Var;
        ti6 ti6Var3 = wi6.D0().B;
        int i3 = this.c;
        String str2 = pk7.u1(i3).v3;
        if ((str2 == null || (str2.equals("en") && wi6.D0().z.getLanguage() != null && !wi6.D0().z.getLanguage().equals("en"))) && (str2 = wi6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            ti6Var = ti6Var3;
            switch (str3) {
                case "he":
                    str = "iw";
                    break;
                case "id":
                    str = "in";
                    break;
                case "in":
                    str = "id";
                    break;
                case "iw":
                    str = "he";
                    break;
                case "ji":
                    str = "yi";
                    break;
                case "jv":
                    str = "jw";
                    break;
                case "jw":
                    str = "jv";
                    break;
                case "nb":
                    str = "no";
                    break;
                case "no":
                    str = "nb";
                    break;
                case "yi":
                    str = "ji";
                    break;
                case "fil":
                    str = "tl";
                    break;
            }
            ti6Var2 = null;
            ti6 ti6Var4 = null;
            for (i2 = 0; i2 < wi6.D0().J.size(); i2++) {
                ti6 ti6Var5 = (ti6) wi6.D0().J.get(i2);
                if (ti6Var5.c.equals("en")) {
                    ti6Var2 = ti6Var5;
                }
                if (ti6Var5.c.replace("_", "-").equals(str2) || ti6Var5.c.equals(str3) || ti6Var5.c.equals(str)) {
                    ti6Var4 = ti6Var5;
                }
                if (ti6Var2 != null && ti6Var4 != null) {
                    ti6 ti6Var6 = ti6Var4;
                    if (ti6Var2 == null || ti6Var6 == null || ti6Var2 == ti6Var6) {
                        return;
                    }
                    TLMethod_langpack_getStrings tLMethod_langpack_getStrings = new TLMethod_langpack_getStrings();
                    tLMethod_langpack_getStrings.lang_pack = "android";
                    if (ti6Var6 != ti6Var) {
                        tLMethod_langpack_getStrings.lang_code = ti6Var6.c();
                        wy5Var = this;
                        wy5Var.M = ti6Var6;
                    } else {
                        wy5Var = this;
                        tLMethod_langpack_getStrings.lang_code = ti6Var2.c();
                        wy5Var.M = ti6Var2;
                    }
                    tLMethod_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_langpack_getStrings, new oz3(wy5Var, str2, (byte) 13), 8);
                    return;
                }
            }
            ti6 ti6Var62 = ti6Var4;
            if (ti6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        ti6Var = ti6Var3;
        i = i3;
        str = null;
        ti6Var2 = null;
        ti6 ti6Var42 = null;
        while (i2 < wi6.D0().J.size()) {
        }
        ti6 ti6Var622 = ti6Var42;
        if (ti6Var2 == null) {
        }
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = p0c.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(p0c.yi)});
        this.F.setColorFilter(p0c.p1(0.9f, getThemedColor(p0c.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = p0c.X5;
        view.setBackgroundColor(p0c.v0(null, i2, false));
        this.f.setTextColor(p0c.v0(null, p0c.k6, false));
        this.n.setTextColor(p0c.v0(null, p0c.Bi, false));
        w8 w8Var = this.n;
        int M = bm.M(24.0f);
        int v0 = p0c.v0(null, p0c.zi, false);
        w8Var.setBackground(p0c.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(p0c.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = p0c.v0(null, i2, false);
        if (!z) {
            Intro.a(p0c.v0(null, i2, false));
            return;
        }
        vy5 vy5Var = this.J;
        if (vy5Var != null) {
            vy5Var.postRunnable(new ya5(this, (byte) 21));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = p0c.A6;
            textView.setTextColor(p0c.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(p0c.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = o40.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, bm.M(8.666f), bm.M(115.0f), bm.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131747341, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        fd9 fd9Var = new fd9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(fd9Var, o6f.e(28, 28, 17));
        k9a k9aVar = new k9a(this, context, frameLayout, (byte) 20);
        this.s = k9aVar;
        scrollView.addView(k9aVar, o6f.x(-1, -2, 51));
        cd9 cd9Var = new cd9(R.raw.sun, bm.M(28.0f), bm.M(28.0f), true, null);
        this.w = cd9Var;
        cd9Var.h = true;
        cd9Var.a0 = true;
        cd9Var.j();
        this.w.L(p0c.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(p0c.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        fd9Var.setContentDescription(wi6.M0(p0c.B0().o() ? 2131754746 : 2131754745, null));
        fd9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new sy5(this, fd9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, o6f.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, o6f.e(xw7.d3, xw7.f2, 17));
        textureView.setSurfaceTextureListener(new uy5(this, b));
        yvc yvcVar = new yvc(context);
        this.d = yvcVar;
        yvcVar.setAdapter(new ei5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, o6f.c(-1.0f, -1));
        this.d.b(new iw(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        cdf.b(w8Var, 0.02f, 1.2f);
        this.n.setText(wi6.M0(2131744392, null));
        this.n.setGravity(17);
        this.n.setTypeface(bm.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.s.addView(this.n, o6f.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: ty5
            public final /* synthetic */ wy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                wy5 wy5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!wy5Var.E) {
                            wy5Var.E = true;
                            wy5Var.presentFragment(new cp6(), true);
                            wy5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!wy5Var.E && wy5Var.M != null) {
                            wy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            xw7.e().a(new tv0(wy5Var, deVar, b4), xw7.F4);
                            wi6.D0().d(wy5Var.M, true, false, wy5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        dy0 dy0Var = new dy0(context, this.d, 6);
        this.e = dy0Var;
        this.s.addView(dy0Var, o6f.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, o6f.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: ty5
            public final /* synthetic */ wy5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                wy5 wy5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!wy5Var.E) {
                            wy5Var.E = true;
                            wy5Var.presentFragment(new cp6(), true);
                            wy5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!wy5Var.E && wy5Var.M != null) {
                            wy5Var.E = true;
                            de deVar = new de(3, null, view.getContext());
                            deVar.j0 = false;
                            deVar.r(1000L);
                            xw7.e().a(new tv0(wy5Var, deVar, b4), xw7.F4);
                            wi6.D0().d(wy5Var.M, true, false, wy5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, o6f.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        xw7.e().b(this, xw7.G4);
        int i = this.c;
        xw7.f(i).b(this, xw7.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        wi6.D0().V0(i, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.G4 || i == xw7.K2) {
            Z();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return sdf.a(new b20(this, (byte) 8), p0c.X5, p0c.k6, p0c.J9, p0c.K9, p0c.Bi, p0c.A6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fp2.h(p0c.v0(null, p0c.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!this.O) {
            return null;
        }
        AnimatorSet duration = new AnimatorSet().setDuration(50L);
        duration.playTogether(ValueAnimator.ofFloat(new float[0]));
        return duration;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        pk7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, wi6.M0(2131747339, null), wi6.M0(2131747337, null), wi6.M0(2131747333, null), wi6.M0(2131747335, null), wi6.M0(2131747331, null)};
        this.H = new String[]{wi6.M0(2131747342, null), wi6.M0(2131747340, null), wi6.M0(2131747338, null), wi6.M0(2131747334, null), wi6.M0(2131747336, null), wi6.M0(2131747332, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        bm.r(this.Q);
        xw7.e().n(this, xw7.G4);
        xw7.f(this.c).n(this, xw7.K2);
        pk7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        bm.O3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = wi6.a0;
            yvc yvcVar = this.d;
            if (z) {
                yvcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                yvcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        bm.i2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        gx3 gx3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = p0c.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(p0c.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = p0c.p1(0.9f, getThemedColor(p0c.u8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(p0c.v0(null, p0c.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(p0c.v0(null, p0c.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(p0c.v0(null, p0c.Bi, false));
                    p0c.F1(this.n.getBackground(), p0c.v0(null, p0c.zi, false), true);
                }
                int v0 = p0c.v0(null, i, false);
                cd9 cd9Var = this.w;
                if (cd9Var != null && v0 != this.U) {
                    this.U = v0;
                    cd9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                dy0 dy0Var = this.e;
                if (dy0Var != null) {
                    dy0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(p0c.v0(null, p0c.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(p0c.v0(null, p0c.A6, false));
                        }
                    }
                }
                if (this.J == null || this.P == p0c.v0(null, p0c.X5, false)) {
                    return;
                }
                bm.r(gx3Var);
                bm.h3(gx3Var, 100L);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
