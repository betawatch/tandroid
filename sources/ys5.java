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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ys5 extends e implements ap7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public xs5 J;
    public long K;
    public boolean L;
    public qc6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final i04 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public wkc d;
    public zw0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public st s;
    public j49 w;
    public int x;
    public boolean y;

    public ys5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = pdc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new i04(this, (byte) 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X() {
        String str;
        int i;
        qc6 qc6Var;
        int i2;
        qc6 qc6Var2;
        ys5 ys5Var;
        qc6 qc6Var3 = sc6.D0().B;
        int i3 = this.c;
        String str2 = ce7.s1(i3).t3;
        if ((str2 == null || (str2.equals("en") && sc6.D0().z.getLanguage() != null && !sc6.D0().z.getLanguage().equals("en"))) && (str2 = sc6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            qc6Var = qc6Var3;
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
            qc6Var2 = null;
            qc6 qc6Var4 = null;
            for (i2 = 0; i2 < sc6.D0().J.size(); i2++) {
                qc6 qc6Var5 = (qc6) sc6.D0().J.get(i2);
                if (qc6Var5.c.equals("en")) {
                    qc6Var2 = qc6Var5;
                }
                if (qc6Var5.c.replace("_", "-").equals(str2) || qc6Var5.c.equals(str3) || qc6Var5.c.equals(str)) {
                    qc6Var4 = qc6Var5;
                }
                if (qc6Var2 != null && qc6Var4 != null) {
                    qc6 qc6Var6 = qc6Var4;
                    if (qc6Var2 == null || qc6Var6 == null || qc6Var2 == qc6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (qc6Var6 != qc6Var) {
                        tL_langpack_getStrings.lang_code = qc6Var6.c();
                        ys5Var = this;
                        ys5Var.M = qc6Var6;
                    } else {
                        ys5Var = this;
                        tL_langpack_getStrings.lang_code = qc6Var2.c();
                        ys5Var.M = qc6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new vw3(ys5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            qc6 qc6Var62 = qc6Var4;
            if (qc6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        qc6Var = qc6Var3;
        i = i3;
        str = null;
        qc6Var2 = null;
        qc6 qc6Var42 = null;
        while (i2 < sc6.D0().J.size()) {
        }
        qc6 qc6Var622 = qc6Var42;
        if (qc6Var2 == null) {
        }
    }

    public final void Y(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = pqb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(pqb.Gi)});
        this.F.setColorFilter(pqb.p1(0.9f, getThemedColor(pqb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = pqb.d6;
        view.setBackgroundColor(pqb.w0(null, i2, false));
        this.f.setTextColor(pqb.w0(null, pqb.q6, false));
        this.n.setTextColor(pqb.w0(null, pqb.Ji, false));
        t8 t8Var = this.n;
        int M = gl.M(24.0f);
        int w0 = pqb.w0(null, pqb.Hi, false);
        t8Var.setBackground(pqb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(pqb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = pqb.w0(null, i2, false);
        if (!z) {
            Intro.a(pqb.w0(null, i2, false));
            return;
        }
        xs5 xs5Var = this.J;
        if (xs5Var != null) {
            xs5Var.postRunnable(new ib5(this, (byte) 13));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = pqb.G6;
            textView.setTextColor(pqb.w0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(pqb.w0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = b00.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, gl.M(8.666f), gl.M(115.0f), gl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131747467, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        m49 m49Var = new m49(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(m49Var, que.e(28, 28, 17));
        st stVar = new st(this, context, frameLayout, (byte) 19);
        this.s = stVar;
        scrollView.addView(stVar, que.x(-1, -2, 51));
        j49 j49Var = new j49(R.raw.sun, gl.M(28.0f), gl.M(28.0f), true, null);
        this.w = j49Var;
        j49Var.h = true;
        j49Var.a0 = true;
        j49Var.j();
        this.w.K(pqb.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.I(pqb.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        m49Var.setContentDescription(sc6.M0(pqb.B0().o() ? 2131754746 : 2131754745, null));
        m49Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new se3(this, m49Var, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, que.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, que.e(ep7.d3, ep7.f2, 17));
        textureView.setSurfaceTextureListener(new ws5(this, b));
        wkc wkcVar = new wkc(context);
        this.d = wkcVar;
        wkcVar.setAdapter(new ec5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, que.c(-1.0f, -1));
        this.d.b(new lv(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        g1f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(sc6.M0(2131744560, null));
        this.n.setGravity(17);
        this.n.setTypeface(gl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.s.addView(this.n, que.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: vs5
            public final /* synthetic */ ys5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                ys5 ys5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!ys5Var.E) {
                            ys5Var.E = true;
                            ys5Var.presentFragment(new vi6(), true);
                            ys5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!ys5Var.E && ys5Var.M != null) {
                            ys5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            ep7.e().a(new ou0(ys5Var, hdVar, b4), ep7.A4);
                            sc6.D0().d(ys5Var.M, true, false, ys5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        zw0 zw0Var = new zw0(context, this.d, 6);
        this.e = zw0Var;
        this.s.addView(zw0Var, que.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, que.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: vs5
            public final /* synthetic */ ys5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                ys5 ys5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!ys5Var.E) {
                            ys5Var.E = true;
                            ys5Var.presentFragment(new vi6(), true);
                            ys5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!ys5Var.E && ys5Var.M != null) {
                            ys5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            ep7.e().a(new ou0(ys5Var, hdVar, b4), ep7.A4);
                            sc6.D0().d(ys5Var.M, true, false, ys5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, que.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        ep7.e().b(this, ep7.B4);
        int i = this.c;
        ep7.f(i).b(this, ep7.J2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        sc6.D0().V0(i, true);
        X();
        this.y = true;
        Y(false);
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.B4 || i == ep7.J2) {
            X();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return x1f.a(new t00(this, (byte) 8), pqb.d6, pqb.q6, pqb.P9, pqb.Q9, pqb.Ji, pqb.G6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(pqb.w0(null, pqb.d6, true)) > 0.699999988079071d;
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
        ce7.e1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.G = new CharSequence[]{null, sc6.M0(2131747465, null), sc6.M0(2131747463, null), sc6.M0(2131747459, null), sc6.M0(2131747461, null), sc6.M0(2131747457, null)};
        this.H = new String[]{sc6.M0(2131747468, null), sc6.M0(2131747466, null), sc6.M0(2131747464, null), sc6.M0(2131747460, null), sc6.M0(2131747462, null), sc6.M0(2131747458, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        gl.r(this.Q);
        ep7.e().n(this, ep7.B4);
        ep7.f(this.c).n(this, ep7.J2);
        ce7.e1().edit().putLong("intro_crashed_time", 0L).apply();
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
            boolean z = sc6.a0;
            wkc wkcVar = this.d;
            if (z) {
                wkcVar.setCurrentItem(6);
                this.x = 6;
            } else {
                wkcVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        gl.f2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        i04 i04Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = pqb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(pqb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = pqb.p1(0.9f, getThemedColor(pqb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(pqb.w0(null, pqb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(pqb.w0(null, pqb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(pqb.w0(null, pqb.Ji, false));
                    pqb.F1(this.n.getBackground(), pqb.w0(null, pqb.Hi, false), true);
                }
                int w0 = pqb.w0(null, i, false);
                j49 j49Var = this.w;
                if (j49Var != null && w0 != this.U) {
                    this.U = w0;
                    j49Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
                }
                zw0 zw0Var = this.e;
                if (zw0Var != null) {
                    zw0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(pqb.w0(null, pqb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(pqb.w0(null, pqb.G6, false));
                        }
                    }
                }
                if (this.J == null || this.P == pqb.w0(null, pqb.d6, false)) {
                    return;
                }
                gl.r(i04Var);
                gl.e3(i04Var, 100L);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
