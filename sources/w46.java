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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class w46 extends e implements f38 {
    public boolean H;
    public Drawable I;
    public CharSequence[] J;
    public String[] K;
    public int L;
    public v46 M;
    public long N;
    public boolean O;
    public uo6 P;
    public boolean Q;
    public boolean R;
    public int S;
    public final z04 T;
    public int U;
    public int V;
    public int W;
    public int X;
    public final Object a;
    public final Object b;
    public final int c;
    public j5d d;
    public uz0 e;
    public TextView f;
    public GradientDrawable h;
    public w8 n;
    public FrameLayout r;
    public wga s;
    public vj9 w;
    public int x;
    public boolean y;

    public w46() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = hwc.w0;
        this.x = 0;
        this.y = false;
        this.H = false;
        this.T = new z04(this, (byte) 16);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = y50.e(context, R.drawable.telegram_logo);
        this.I = e;
        final byte b = 0;
        e.setBounds(0, cn.M(8.666f), cn.M(115.0f), cn.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xo6.M0(2131747310, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.I), 0, spannableStringBuilder.length(), 33);
        this.J[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        yj9 yj9Var = new yj9(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(yj9Var, mgf.e(28, 28, 17));
        wga wgaVar = new wga(this, context, frameLayout, (byte) 20);
        this.s = wgaVar;
        scrollView.addView(wgaVar, mgf.x(-1, -2, 51));
        vj9 vj9Var = new vj9(R.raw.sun, cn.M(28.0f), cn.M(28.0f), true, null);
        this.w = vj9Var;
        vj9Var.h = true;
        vj9Var.d0 = true;
        vj9Var.j();
        this.w.L(l8c.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.J(l8c.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        yj9Var.setContentDescription(xo6.M0(l8c.B0().o() ? 2131754746 : 2131754745, null));
        yj9Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new r46(this, yj9Var, b));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, mgf.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, mgf.e(j38.d3, j38.f2, 17));
        textureView.setSurfaceTextureListener(new t46(this, b));
        j5d j5dVar = new j5d(context);
        this.d = j5dVar;
        j5dVar.setAdapter(new tn5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, mgf.c(-1.0f, -1));
        this.d.b(new kx(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.n = w8Var;
        anf.b(w8Var, 0.02f, 1.2f);
        this.n.setText(xo6.M0(2131744361, null));
        this.n.setGravity(17);
        this.n.setTypeface(cn.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
        this.s.addView(this.n, mgf.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: s46
            public final /* synthetic */ w46 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                w46 w46Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!w46Var.H) {
                            w46Var.H = true;
                            w46Var.presentFragment(new ev6(), true);
                            w46Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!w46Var.H && w46Var.P != null) {
                            w46Var.H = true;
                            ef efVar = new ef(3, null, view.getContext());
                            efVar.m0 = false;
                            efVar.r(1000L);
                            j38.e().a(new kx0(w46Var, efVar, b4), j38.G4);
                            xo6.D0().d(w46Var.P, true, false, w46Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        uz0 uz0Var = new uz0(context, this.d, 6);
        this.e = uz0Var;
        this.s.addView(uz0Var, mgf.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, mgf.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: s46
            public final /* synthetic */ w46 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                w46 w46Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!w46Var.H) {
                            w46Var.H = true;
                            w46Var.presentFragment(new ev6(), true);
                            w46Var.Q = true;
                            break;
                        }
                        break;
                    default:
                        if (!w46Var.H && w46Var.P != null) {
                            w46Var.H = true;
                            ef efVar = new ef(3, null, view.getContext());
                            efVar.m0 = false;
                            efVar.r(1000L);
                            j38.e().a(new kx0(w46Var, efVar, b4), j38.G4);
                            xo6.D0().d(w46Var.P, true, false, w46Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, mgf.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        j38.e().b(this, j38.H4);
        int i = this.c;
        j38.f(i).b(this, j38.K2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        xo6.D0().V0(i, true);
        g0();
        this.y = true;
        h0(false);
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.H4 || i == j38.K2) {
            g0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g0() {
        String str;
        int i;
        uo6 uo6Var;
        int i2;
        uo6 uo6Var2;
        w46 w46Var;
        uo6 uo6Var3 = xo6.D0().B;
        int i3 = this.c;
        String str2 = pq7.v1(i3).y3;
        if ((str2 == null || (str2.equals("en") && xo6.D0().z.getLanguage() != null && !xo6.D0().z.getLanguage().equals("en"))) && (str2 = xo6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            uo6Var = uo6Var3;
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
            uo6Var2 = null;
            uo6 uo6Var4 = null;
            for (i2 = 0; i2 < xo6.D0().J.size(); i2++) {
                uo6 uo6Var5 = (uo6) xo6.D0().J.get(i2);
                if (uo6Var5.c.equals("en")) {
                    uo6Var2 = uo6Var5;
                }
                if (uo6Var5.c.replace("_", "-").equals(str2) || uo6Var5.c.equals(str3) || uo6Var5.c.equals(str)) {
                    uo6Var4 = uo6Var5;
                }
                if (uo6Var2 != null && uo6Var4 != null) {
                    uo6 uo6Var6 = uo6Var4;
                    if (uo6Var2 == null || uo6Var6 == null || uo6Var2 == uo6Var6) {
                        return;
                    }
                    TLMethod_langpack_getStrings tLMethod_langpack_getStrings = new TLMethod_langpack_getStrings();
                    tLMethod_langpack_getStrings.lang_pack = "android";
                    if (uo6Var6 != uo6Var) {
                        tLMethod_langpack_getStrings.lang_code = uo6Var6.c();
                        w46Var = this;
                        w46Var.P = uo6Var6;
                    } else {
                        w46Var = this;
                        tLMethod_langpack_getStrings.lang_code = uo6Var2.c();
                        w46Var.P = uo6Var2;
                    }
                    tLMethod_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_langpack_getStrings, new q34(w46Var, str2, (byte) 13), 8);
                    return;
                }
            }
            uo6 uo6Var62 = uo6Var4;
            if (uo6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        uo6Var = uo6Var3;
        i = i3;
        str = null;
        uo6Var2 = null;
        uo6 uo6Var42 = null;
        while (i2 < xo6.D0().J.size()) {
        }
        uo6 uo6Var622 = uo6Var42;
        if (uo6Var2 == null) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return qnf.a(new m30(this, (byte) 8), l8c.X5, l8c.k6, l8c.J9, l8c.K9, l8c.Bi, l8c.A6);
    }

    public final void h0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = l8c.xi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(l8c.yi)});
        this.I.setColorFilter(l8c.q1(0.9f, getThemedColor(l8c.u8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = l8c.X5;
        view.setBackgroundColor(l8c.v0(null, i2, false));
        this.f.setTextColor(l8c.v0(null, l8c.k6, false));
        this.n.setTextColor(l8c.v0(null, l8c.Bi, false));
        w8 w8Var = this.n;
        int M = cn.M(24.0f);
        int v0 = l8c.v0(null, l8c.zi, false);
        w8Var.setBackground(l8c.h0(M, M, M, M, 0, v0, v0));
        this.w.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.S = l8c.v0(null, i2, false);
        if (!z) {
            Intro.a(l8c.v0(null, i2, false));
            return;
        }
        v46 v46Var = this.M;
        if (v46Var != null) {
            v46Var.postRunnable(new rb5(this, (byte) 27));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = l8c.A6;
            textView.setTextColor(l8c.v0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(l8c.v0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return or2.h(l8c.v0(null, l8c.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        if (!this.R) {
            return null;
        }
        AnimatorSet duration = new AnimatorSet().setDuration(50L);
        duration.playTogether(ValueAnimator.ofFloat(new float[0]));
        return duration;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        pq7.f1().edit().putLong("intro_crashed_time", System.currentTimeMillis()).apply();
        this.J = new CharSequence[]{null, xo6.M0(2131747308, null), xo6.M0(2131747306, null), xo6.M0(2131747302, null), xo6.M0(2131747304, null), xo6.M0(2131747300, null)};
        this.K = new String[]{xo6.M0(2131747311, null), xo6.M0(2131747309, null), xo6.M0(2131747307, null), xo6.M0(2131747303, null), xo6.M0(2131747305, null), xo6.M0(2131747301, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Q = true;
        cn.r(this.T);
        j38.e().n(this, j38.H4);
        j38.f(this.c).n(this, j38.K2);
        pq7.f1().edit().putLong("intro_crashed_time", 0L).apply();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        cn.O3(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (this.y) {
            boolean z = xo6.a0;
            j5d j5dVar = this.d;
            if (z) {
                j5dVar.setCurrentItem(6);
                this.x = 6;
            } else {
                j5dVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        cn.i2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        z04 z04Var = this.T;
        try {
            if (this.fragmentView != null) {
                int i = l8c.xi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(l8c.yi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.U || themedColor2 != this.V)) {
                    this.U = themedColor;
                    this.V = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int q1 = l8c.q1(0.9f, getThemedColor(l8c.u8));
                Drawable drawable = this.I;
                if (drawable != null && q1 != this.W) {
                    this.W = q1;
                    drawable.setColorFilter(q1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(l8c.v0(null, l8c.X5, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(l8c.v0(null, l8c.k6, false));
                }
                w8 w8Var = this.n;
                if (w8Var != null) {
                    w8Var.setTextColor(l8c.v0(null, l8c.Bi, false));
                    l8c.G1(this.n.getBackground(), l8c.v0(null, l8c.zi, false), true);
                }
                int v0 = l8c.v0(null, i, false);
                vj9 vj9Var = this.w;
                if (vj9Var != null && v0 != this.X) {
                    this.X = v0;
                    vj9Var.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                }
                uz0 uz0Var = this.e;
                if (uz0Var != null) {
                    uz0Var.invalidate();
                }
                if (this.d != null) {
                    for (int i2 = 0; i2 < this.d.getChildCount(); i2++) {
                        View childAt = this.d.getChildAt(i2);
                        TextView textView2 = (TextView) childAt.findViewWithTag(this.a);
                        if (textView2 != null) {
                            textView2.setTextColor(l8c.v0(null, l8c.A6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(l8c.v0(null, l8c.A6, false));
                        }
                    }
                }
                if (this.M == null || this.S == l8c.v0(null, l8c.X5, false)) {
                    return;
                }
                cn.r(z04Var);
                cn.h3(z04Var, 100L);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
