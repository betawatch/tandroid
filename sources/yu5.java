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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class yu5 extends e implements kr7 {
    public boolean E;
    public Drawable F;
    public CharSequence[] G;
    public String[] H;
    public int I;
    public xu5 J;
    public long K;
    public boolean L;
    public re6 M;
    public boolean N;
    public boolean O;
    public int P;
    public final lv3 Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public final Object a;
    public final Object b;
    public final int c;
    public lnc d;
    public kx0 e;
    public TextView f;
    public GradientDrawable h;
    public t8 n;
    public FrameLayout r;
    public rt s;
    public t69 w;
    public int x;
    public boolean y;

    public yu5() {
        super(null);
        this.a = new Object();
        this.b = new Object();
        this.c = dgc.t0;
        this.x = 0;
        this.y = false;
        this.E = false;
        this.Q = new lv3(this, (byte) 16);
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
        re6 re6Var;
        int i2;
        re6 re6Var2;
        yu5 yu5Var;
        re6 re6Var3 = ue6.D0().B;
        int i3 = this.c;
        String str2 = fg7.s1(i3).t3;
        if ((str2 == null || (str2.equals("en") && ue6.D0().z.getLanguage() != null && !ue6.D0().z.getLanguage().equals("en"))) && (str2 = ue6.D0().z.getLanguage()) == null) {
            str2 = "en";
        }
        String str3 = str2.contains("-") ? str2.split("-")[0] : str2;
        if (str3 != null) {
            str = "fil";
            i = i3;
            re6Var = re6Var3;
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
            re6Var2 = null;
            re6 re6Var4 = null;
            for (i2 = 0; i2 < ue6.D0().J.size(); i2++) {
                re6 re6Var5 = (re6) ue6.D0().J.get(i2);
                if (re6Var5.c.equals("en")) {
                    re6Var2 = re6Var5;
                }
                if (re6Var5.c.replace("_", "-").equals(str2) || re6Var5.c.equals(str3) || re6Var5.c.equals(str)) {
                    re6Var4 = re6Var5;
                }
                if (re6Var2 != null && re6Var4 != null) {
                    re6 re6Var6 = re6Var4;
                    if (re6Var2 == null || re6Var6 == null || re6Var2 == re6Var6) {
                        return;
                    }
                    TLRPC.TL_langpack_getStrings tL_langpack_getStrings = new TLRPC.TL_langpack_getStrings();
                    if (re6Var6 != re6Var) {
                        tL_langpack_getStrings.lang_code = re6Var6.c();
                        yu5Var = this;
                        yu5Var.M = re6Var6;
                    } else {
                        yu5Var = this;
                        tL_langpack_getStrings.lang_code = re6Var2.c();
                        yu5Var.M = re6Var2;
                    }
                    tL_langpack_getStrings.keys.add("ContinueOnThisLanguage");
                    ConnectionsManager.getInstance(i).sendRequest(tL_langpack_getStrings, new vx3(yu5Var, str2, (byte) 12), 8);
                    return;
                }
            }
            re6 re6Var62 = re6Var4;
            if (re6Var2 == null) {
                return;
            } else {
                return;
            }
        }
        re6Var = re6Var3;
        i = i3;
        str = null;
        re6Var2 = null;
        re6 re6Var42 = null;
        while (i2 < ue6.D0().J.size()) {
        }
        re6 re6Var622 = re6Var42;
        if (re6Var2 == null) {
        }
    }

    public final void a0(boolean z) {
        GradientDrawable gradientDrawable = this.h;
        int i = etb.Fi;
        gradientDrawable.setColors(new int[]{getThemedColor(i), getThemedColor(etb.Gi)});
        this.F.setColorFilter(etb.p1(0.9f, getThemedColor(etb.A8)), PorterDuff.Mode.MULTIPLY);
        View view = this.fragmentView;
        int i2 = etb.d6;
        view.setBackgroundColor(etb.w0(null, i2, false));
        this.f.setTextColor(etb.w0(null, etb.q6, false));
        this.n.setTextColor(etb.w0(null, etb.Ji, false));
        t8 t8Var = this.n;
        int M = gl.M(24.0f);
        int w0 = etb.w0(null, etb.Hi, false);
        t8Var.setBackground(etb.i0(M, M, M, M, 0, w0, w0));
        this.w.setColorFilter(new PorterDuffColorFilter(etb.w0(null, i, false), PorterDuff.Mode.SRC_IN));
        this.e.invalidate();
        this.P = etb.w0(null, i2, false);
        if (!z) {
            Intro.a(etb.w0(null, i2, false));
            return;
        }
        xu5 xu5Var = this.J;
        if (xu5Var != null) {
            xu5Var.postRunnable(new tb5(this, (byte) 18));
        }
        for (int i3 = 0; i3 < this.d.getChildCount(); i3++) {
            View childAt = this.d.getChildAt(i3);
            TextView textView = (TextView) childAt.findViewWithTag(this.a);
            int i4 = etb.G6;
            textView.setTextColor(etb.w0(null, i4, false));
            ((TextView) childAt.findViewWithTag(this.b)).setTextColor(etb.w0(null, i4, false));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        Drawable e = m00.e(context, R.drawable.telegram_logo);
        this.F = e;
        final byte b = 0;
        e.setBounds(0, gl.M(8.666f), gl.M(115.0f), gl.M(35.0f));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ue6.M0(2131747462, null));
        spannableStringBuilder.setSpan(new ImageSpan(this.F), 0, spannableStringBuilder.length(), 33);
        this.G[0] = spannableStringBuilder;
        this.actionBar.setAddToContainer(false);
        ScrollView scrollView = new ScrollView(context);
        final byte b2 = 1;
        scrollView.setFillViewport(true);
        w69 w69Var = new w69(context);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(w69Var, vxe.e(28, 28, 17));
        rt rtVar = new rt(this, context, frameLayout, (byte) 19);
        this.s = rtVar;
        scrollView.addView(rtVar, vxe.x(-1, -2, 51));
        t69 t69Var = new t69(R.raw.sun, gl.M(28.0f), gl.M(28.0f), true, null);
        this.w = t69Var;
        t69Var.h = true;
        t69Var.a0 = true;
        t69Var.j();
        this.w.K(etb.B0().o() ? this.w.e[0] - 1 : 0);
        this.w.I(etb.B0().o() ? this.w.e[0] - 1 : 0, false, false);
        w69Var.setContentDescription(ue6.M0(etb.B0().o() ? 2131754746 : 2131754745, null));
        w69Var.setAnimation(this.w);
        frameLayout.setOnClickListener(new pf3(this, w69Var, (byte) 27));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        this.s.addView(frameLayout2, vxe.d(-1, -2.0f, 51, 0.0f, 78.0f, 0.0f, 0.0f));
        TextureView textureView = new TextureView(context);
        this.r.addView(textureView, vxe.e(or7.d3, or7.f2, 17));
        textureView.setSurfaceTextureListener(new wu5(this, b));
        lnc lncVar = new lnc(context);
        this.d = lncVar;
        lncVar.setAdapter(new ge5(this, b2));
        this.d.setPageMargin(0);
        this.d.setOffscreenPageLimit(1);
        this.s.addView(this.d, vxe.c(-1.0f, -1));
        this.d.b(new kv(this, b2));
        this.h = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        t8 t8Var = new t8(this, context);
        this.n = t8Var;
        g4f.b(t8Var, 0.02f, 1.2f);
        this.n.setText(ue6.M0(2131744555, null));
        this.n.setGravity(17);
        this.n.setTypeface(gl.o());
        this.n.setTextSize(1, 15.0f);
        this.n.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
        this.s.addView(this.n, vxe.d(-1, 48.0f, 81, 16.0f, 0.0f, 16.0f, 76.0f));
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: vu5
            public final /* synthetic */ yu5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yu5 yu5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!yu5Var.E) {
                            yu5Var.E = true;
                            yu5Var.presentFragment(new xk6(), true);
                            yu5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!yu5Var.E && yu5Var.M != null) {
                            yu5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            or7.e().a(new av0(yu5Var, hdVar, b4), or7.A4);
                            ue6.D0().d(yu5Var.M, true, false, yu5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        kx0 kx0Var = new kx0(context, this.d, 6);
        this.e = kx0Var;
        this.s.addView(kx0Var, vxe.d(66, 5.0f, 49, 0.0f, 350.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setGravity(17);
        this.f.setTextSize(1, 16.0f);
        this.s.addView(this.f, vxe.d(-2, 30.0f, 81, 0.0f, 0.0f, 0.0f, 20.0f));
        this.f.setOnClickListener(new View.OnClickListener(this) { // from class: vu5
            public final /* synthetic */ yu5 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                yu5 yu5Var = this.b;
                byte b4 = 1;
                switch (b3) {
                    case 0:
                        if (!yu5Var.E) {
                            yu5Var.E = true;
                            yu5Var.presentFragment(new xk6(), true);
                            yu5Var.N = true;
                            break;
                        }
                        break;
                    default:
                        if (!yu5Var.E && yu5Var.M != null) {
                            yu5Var.E = true;
                            hd hdVar = new hd(3, null, view.getContext());
                            hdVar.j0 = false;
                            hdVar.q(1000L);
                            or7.e().a(new av0(yu5Var, hdVar, b4), or7.A4);
                            ue6.D0().d(yu5Var.M, true, false, yu5Var.c);
                            break;
                        }
                        break;
                }
            }
        });
        this.s.addView(frameLayout, vxe.d(64, 64.0f, 53, 0.0f, 4.0f, 4.0f, 0.0f));
        this.fragmentView = scrollView;
        or7.e().b(this, or7.B4);
        int i = this.c;
        or7.f(i).b(this, or7.I2);
        ConnectionsManager.getInstance(i).updateDcSettings();
        ue6.D0().V0(i, true);
        Z();
        this.y = true;
        a0(false);
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.B4 || i == or7.I2) {
            Z();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return w4f.a(new e10(this, (byte) 8), etb.d6, etb.q6, etb.P9, etb.Q9, etb.Ji, etb.G6);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean hasForceLightStatusBar() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return yn2.h(etb.w0(null, etb.d6, true)) > 0.699999988079071d;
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
        this.G = new CharSequence[]{null, ue6.M0(2131747460, null), ue6.M0(2131747458, null), ue6.M0(2131747454, null), ue6.M0(2131747456, null), ue6.M0(2131747452, null)};
        this.H = new String[]{ue6.M0(2131747463, null), ue6.M0(2131747461, null), ue6.M0(2131747459, null), ue6.M0(2131747455, null), ue6.M0(2131747457, null), ue6.M0(2131747453, null)};
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.N = true;
        gl.r(this.Q);
        or7.e().n(this, or7.B4);
        or7.f(this.c).n(this, or7.I2);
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
            boolean z = ue6.a0;
            lnc lncVar = this.d;
            if (z) {
                lncVar.setCurrentItem(6);
                this.x = 6;
            } else {
                lncVar.setCurrentItem(0);
                this.x = 0;
            }
            this.y = false;
        }
        gl.f2(getParentActivity());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        lv3 lv3Var = this.Q;
        try {
            if (this.fragmentView != null) {
                int i = etb.Fi;
                int themedColor = getThemedColor(i);
                int themedColor2 = getThemedColor(etb.Gi);
                GradientDrawable gradientDrawable = this.h;
                if (gradientDrawable != null && (themedColor != this.R || themedColor2 != this.S)) {
                    this.R = themedColor;
                    this.S = themedColor2;
                    gradientDrawable.setColors(new int[]{themedColor, themedColor2});
                }
                int p1 = etb.p1(0.9f, getThemedColor(etb.A8));
                Drawable drawable = this.F;
                if (drawable != null && p1 != this.T) {
                    this.T = p1;
                    drawable.setColorFilter(p1, PorterDuff.Mode.MULTIPLY);
                }
                this.fragmentView.setBackgroundColor(etb.w0(null, etb.d6, false));
                TextView textView = this.f;
                if (textView != null) {
                    textView.setTextColor(etb.w0(null, etb.q6, false));
                }
                t8 t8Var = this.n;
                if (t8Var != null) {
                    t8Var.setTextColor(etb.w0(null, etb.Ji, false));
                    etb.F1(this.n.getBackground(), etb.w0(null, etb.Hi, false), true);
                }
                int w0 = etb.w0(null, i, false);
                t69 t69Var = this.w;
                if (t69Var != null && w0 != this.U) {
                    this.U = w0;
                    t69Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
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
                            textView2.setTextColor(etb.w0(null, etb.G6, false));
                        }
                        TextView textView3 = (TextView) childAt.findViewWithTag(this.b);
                        if (textView3 != null) {
                            textView3.setTextColor(etb.w0(null, etb.G6, false));
                        }
                    }
                }
                if (this.J == null || this.P == etb.w0(null, etb.d6, false)) {
                    return;
                }
                gl.r(lv3Var);
                gl.e3(lv3Var, 100L);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
