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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zu5 extends e implements jr7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public yu5 J;
    public long K;
    public boolean L;
    public se6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final mv3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public hnc d;
    public kx0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public rt s;
    public r69 w;
    public int x;
    public boolean y;

    public zu5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = bgc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new mv3(this, (byte) 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y() {
        String str;
        int i;
        se6 se6Var;
        int i2;
        se6 se6Var2;
        zu5 zu5Var;
        se6 se6Var3 = ve6.D0().B;
        int i3 = this.c;
        String str2 = fg7.s1(i3).t3;
        if ((str2 == null || (str2.equals("en") && ve6.D0().z.getLanguage() != null && !ve6.D0().z.getLanguage().equals("en"))) && (str2 = ve6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            se6Var = se6Var3;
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
            se6Var2 = null;
            se6 se6Var4 = null;
            for (i2 = 0; i2 < ve6.D0().J.size(); i2++) {
                se6 se6Var5 = (se6) ve6.D0().J.get(i2);
                if (se6Var5.c.equals("en")) {
                    se6Var2 = se6Var5;
                }
                if (se6Var5.c.replace("_", "-").equals(str2) || se6Var5.c.equals(str3) || se6Var5.c.equals(str)) {
                    se6Var4 = se6Var5;
                }
                if (se6Var2 != null && se6Var4 != null) {
                    se6 se6Var6 = se6Var4;
                    if (se6Var2 == null || se6Var6 == null || se6Var2 == se6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (se6Var6 != se6Var) {
                        tL_langpack_getStrings.lang_code = se6Var6.c();
                        zu5Var = this;
                        zu5Var.M = se6Var6;
                    } else {
                        zu5Var = this;
                        tL_langpack_getStrings.lang_code = se6Var2.c();
                        zu5Var.M = se6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new wx3(zu5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            se6 se6Var62 = se6Var4;
            if (se6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        se6Var = se6Var3;
        i = i3;
        str = null;
        se6Var2 = null;
        se6 se6Var42 = null;
        while (i2 < ve6.D0().J.size()) {
        }
        se6 se6Var622 = se6Var42;
        if (se6Var2 == null) {
        }
    }

    public final void Z(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = ctb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(ctb.Gi)});
        this.F.setColorFilter(ctb.p1(0.9f, getThemedColor(ctb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = ctb.d6;
        view.setBackgroundColor(ctb.w0(null, i2, false));
        this.f.setTextColor(ctb.w0(null, ctb.q6, false));
        this.n.setTextColor(ctb.w0(null, ctb.Ji, false));
        t8 t8Var = this.n;
        int M = gl.M(24.0f);
        int w0 = ctb.w0(null, ctb.Hi, false);
        t8Var.setBackground(ctb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(ctb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = ctb.w0(null, i2, false);
        if (!z) {
            Intro.a(ctb.w0(null, i2, false));
            return;
        }
        yu5 yu5Var = this.J;
        if (yu5Var != null) {
            yu5Var.postRunnable(new kc5(this, (byte) 16));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = ctb.G6;
            textView.setTextColor(ctb.w0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(ctb.w0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = m00.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, gl.M(8.666f), gl.M(115.0f), gl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ve6.M0(2131747467, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        u69 u69Var = new u69(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(u69Var, uxe.e(28, 28, 17));
        rt rtVar = new rt(this, context, frameLayout, (byte) 19);
        this.s = rtVar;
        scrollView.addView(rtVar, uxe.x(-1, -2, 51));
        r69 r69Var = new r69(R.raw.sun, gl.M(28.0f), gl.M(28.0f), true, null);
        this.w = r69Var;
        r69Var.h = true;
        r69Var.a0 = true;
        r69Var.j();
        this.w.K(ctb.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.I(ctb.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        u69Var.setContentDescription(ve6.M0(ctb.B0().o() ? 2131754746 : 2131754745, null));
        u69Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new pf3(this, u69Var, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, uxe.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, uxe.e(nr7.d3, nr7.f2, 17));
        textureView.setSurfaceTextureListener(new xu5(this, b));
        hnc hncVar = new hnc(context);
        this.d = hncVar;
        hncVar.setAdapter(new he5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, uxe.c(-1.0f, -1));
        this.d.b(new kv(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        f4f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(ve6.M0(2131744560, null));
        this.n.setGravity(17);
        this.n.setTypeface(gl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.s.addView(this.n, uxe.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: wu5
            public final /* synthetic */ zu5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                zu5 zu5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!zu5Var.E) {
                            zu5Var.E = true;
                            zu5Var.presentFragment(new yk6(), true);
                            zu5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!zu5Var.E && zu5Var.M != null) {
                            zu5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            nr7.e().a(new av0(zu5Var, hdVar, b4), nr7.A4);
                            ve6.D0().d(zu5Var.M, true, false, zu5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        kx0 kx0Var = new kx0(context, this.d, 6);
        this.e = kx0Var;
        this.s.addView(kx0Var, uxe.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, uxe.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: wu5
            public final /* synthetic */ zu5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                zu5 zu5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!zu5Var.E) {
                            zu5Var.E = true;
                            zu5Var.presentFragment(new yk6(), true);
                            zu5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!zu5Var.E && zu5Var.M != null) {
                            zu5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            nr7.e().a(new av0(zu5Var, hdVar, b4), nr7.A4);
                            ve6.D0().d(zu5Var.M, true, false, zu5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, uxe.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        nr7.e().b(this, nr7.B4);
        int i = this.c;
        nr7.f(i).b(this, nr7.I2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        ve6.D0().V0(i, true);
        Y();
        this.y = true;
        Z(false);
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.B4 || i == nr7.I2) {
            Y();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return v4f.a(new e10(this, (byte) 8), ctb.d6, ctb.q6, ctb.P9, ctb.Q9, ctb.Ji, ctb.G6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(ctb.w0(null, ctb.d6, true)) > 0.699999988079071d;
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
        fg7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, ve6.M0(2131747465, null), ve6.M0(2131747463, null), ve6.M0(2131747459, null), ve6.M0(2131747461, null), ve6.M0(2131747457, null)};
        this.H = new String[]{ve6.M0(2131747468, null), ve6.M0(2131747466, null), ve6.M0(2131747464, null), ve6.M0(2131747460, null), ve6.M0(2131747462, null), ve6.M0(2131747458, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        gl.r(this.Q);
        nr7.e().n(this, nr7.B4);
        nr7.f(this.c).n(this, nr7.I2);
        fg7.e1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gl.L3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = ve6.a0;
            hnc hncVar = this.d;
            if (z) {
                hncVar.setCurrentItem(6);
                this.x = 6;
            } else {
                hncVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        gl.f2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        mv3 mv3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = ctb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(ctb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = ctb.p1(0.9f, getThemedColor(ctb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(ctb.w0(null, ctb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(ctb.w0(null, ctb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(ctb.w0(null, ctb.Ji, false));
                    ctb.F1(this.n.getBackground(), ctb.w0(null, ctb.Hi, false), true);
                }
                int w0 = ctb.w0(null, i, false);
                r69 r69Var = this.w;
                if (r69Var != null && w0 != this.U) {
                    this.U = w0;
                    r69Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                kx0 kx0Var = this.e;
                if (kx0Var != null) {
                    kx0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(ctb.w0(null, ctb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(ctb.w0(null, ctb.G6, false));
                        }
                    }
                }
                if (this.J == null || this.P == ctb.w0(null, ctb.d6, false)) {
                    return;
                }
                gl.r(mv3Var);
                gl.e3(mv3Var, 100L);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
