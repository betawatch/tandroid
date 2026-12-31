// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wzf extends mgf implements ss7 {
    public static Typeface h1;
    public tr1 A0;
    public rzf B0;
    public LinearLayout D0;
    public xo E0;
    public xo F0;
    public g0g G0;
    public View H;
    public mzf H0;
    public c4a I;
    public float I0;
    public boolean J;
    public float J0;
    public nve K0;
    public float L0;
    public k61 M0;
    public k61 N0;
    public b O0;
    public q75 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public vyf V;
    public ValueAnimator V0;
    public gzf W;
    public FrameLayout X;
    public woa X0;
    public TextView Y;
    public l49 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public jzf e;
    public TextView e0;
    public boolean e1;
    public hzf f;
    public vbb f0;
    public w03 f1;
    public boolean g0;
    public cpa g1;
    public int h;
    public aa6 i0;
    public hzf j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public kzf n;
    public boolean o0;
    public trf p0;
    public FrameLayout q0;
    public int r;
    public o2g r0;
    public boolean s;
    public y1g s0;
    public float u0;
    public ValueAnimator v0;
    public vyf w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final o6a w = new o6a(this, 22);
    public final gv3 x = new gv3(this, 3);
    public final Rect K = new Rect();
    public final Matrix L = new Matrix();
    public final Matrix M = new Matrix();
    public final Matrix N = new Matrix();
    public final float[] O = new float[8];
    public final float[] P = new float[8];
    public final float[] Q = new float[8];
    public final int[] R = new int[2];
    public final int[] S = new int[2];
    public final int[] T = new int[2];
    public final int[] U = new int[2];
    public final hyf h0 = new hyf(this, 5);
    public int n0 = 0;
    public String t0 = "";
    public final pgf[] C0 = new pgf[2];
    public final hyf R0 = new hyf(this, 6);
    public final hyf W0 = new hyf(this, 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static boolean D0(String str) {
        if (str != null) {
            return "t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str);
        }
        return false;
    }

    public static boolean E0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && D0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && z1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [urf, xyf] */
    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, tjf tjfVar, rjf rjfVar, byte[] bArr, jg2 jg2Var, wue wueVar) {
        wud wudVar;
        ep7[] ep7VarArr;
        View[] viewArr;
        rjf rjfVar2;
        LinearLayout r0;
        if (context == null) {
            return;
        }
        dcd dcdVar = wallettransaction.peer;
        if (((dcdVar instanceof jcd) || (dcdVar instanceof gcd)) && (wudVar = wallettransaction.nft) != null) {
            fwc fwcVar = wudVar.gift;
            if (fwcVar instanceof nxc) {
                nxc nxcVar = (nxc) fwcVar;
                zxa zxaVar = new zxa(context, i, 0L, wueVar, null);
                zxaVar.j3 = wallettransaction;
                nz7 c = nz7.c(wallettransaction);
                zxaVar.Z1.setStatusPill(c != null ? c.e() : null);
                zxaVar.p2(nxcVar.slug, nxcVar, null);
                zxaVar.show();
                return;
            }
        }
        ep7[] ep7VarArr2 = new ep7[1];
        View[] viewArr2 = new View[1];
        b J = c.F(i).J();
        ArrayList arrayList = new ArrayList(J.c);
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (arrayList.get(i2) == wallettransaction || c.D0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (tjfVar == null && jg2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? xyfVar = new xyf(context, wueVar, arrayList, J, i, rect, viewArr);
            xyfVar.setPosition(i2);
            ep7VarArr = ep7VarArr2;
            xyfVar.setAdapter(new yyf(arrayList, context, wueVar, rect, i, ep7VarArr2));
            rjfVar2 = rjfVar;
            r0 = xyfVar;
        } else {
            ep7VarArr = ep7VarArr2;
            viewArr = viewArr2;
            rjfVar2 = rjfVar;
            r0 = r0(context, i, wallettransaction, tjfVar, rjfVar, bArr, jg2Var, wueVar, ep7VarArr, false);
        }
        ep7[] ep7VarArr3 = ep7VarArr;
        zyf zyfVar = new zyf(context, r0, wueVar, r0, viewArr, context);
        ep7VarArr3[0] = zyfVar;
        if ((r0 instanceof urf) && rjfVar2 != null) {
            zyfVar.n(new psf(rjfVar2, wallettransaction, (byte) 13));
        }
        ep7VarArr3[0].r0(tjfVar != null);
        ep7 ep7Var = ep7VarArr3[0];
        ep7Var.U0 = false;
        ep7Var.show();
    }

    public static void X0(Context context, wue wueVar) {
        sy0 g = dd8.g(1, wueVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(16.0f);
        int i = ave.b5;
        Drawable Z = ave.Z(M, ave.u0(i, wueVar));
        xve M2 = bwe.M(i);
        frameLayout.setBackground(Z);
        bwe.j(frameLayout, Z, M2, null, wueVar);
        frameLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, g2i.c(-2.0f, -1));
        linearLayout.addView(new b1g(ws7.p2, context, false), g2i.t(ws7.p2, ws7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131742502, null));
        bwe.X(textView, ave.d5, wueVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(pm.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(rf6.M0(2131742501, null));
        int i2 = ave.t6;
        bwe.X(l, i2, wueVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(pm.M(1.0f), 1.0f);
        linearLayout.addView(l, g2i.t(-1, -2, 1, 0, 0, 0, 24));
        ozf ozfVar = new ozf(context, wueVar);
        ozfVar.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        ozfVar.a(R.drawable.wallet_learn_instant, rf6.M0(2131742404, null), rf6.M0(2131742403, null));
        linearLayout.addView(ozfVar, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ozf ozfVar2 = new ozf(context, wueVar);
        ozfVar2.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        ozfVar2.a(R.drawable.wallet_learn_fees, rf6.M0(2131742473, null), rf6.M0(2131742472, null));
        linearLayout.addView(ozfVar2, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        ozf ozfVar3 = new ozf(context, wueVar);
        ozfVar3.setPadding(pm.M(0.0f), pm.M(8.0f), pm.M(0.0f), pm.M(8.0f));
        ozfVar3.a(R.drawable.wallet_learn_verified, rf6.M0(2131742589, null), rf6.M0(2131742588, null));
        linearLayout.addView(ozfVar3, g2i.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        k61 i3 = loa.i(24, wueVar, context, true);
        i3.setText(rf6.M0(2131742506, null));
        linearLayout.addView(i3, g2i.t(-1, 48, 1, 0, 0, 0, 0));
        u8i.b(i3, 0.02f, 1.1f);
        aa6 aa6Var = new aa6(context, null);
        bwe.X(aa6Var, i2, wueVar);
        aa6Var.setTextSize(1, 13.0f);
        aa6Var.setGravity(17);
        aa6Var.setText(j1(rf6.M0(2131742329, null), ave.Rc, wueVar, new ch1(context, (byte) 26)));
        linearLayout.addView(aa6Var, g2i.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        g.Q = frameLayout;
        sy0[] sy0VarArr = {g};
        sy0VarArr[0].n0(true);
        sy0VarArr[0].D();
        i3.setOnClickListener(new i5(sy0VarArr, (byte) 8));
        sy0VarArr[0].show();
    }

    public static void Y0(int i, wue wueVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, wueVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final yy8 yy8Var, final wue wueVar) {
        final sy0 sy0Var = new sy0(1, wueVar, context, false);
        sy0Var.o0(-12207881);
        sy0Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new vzf());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, g2i.f(-2.0f, -1, 55, pm.M(12.0f), pm.M(30.0f), pm.M(12.0f), pm.M(12.0f) + pm.n));
        uzf uzfVar = new uzf(context, str);
        if (!z) {
            uzfVar.b.setText(rf6.M0(2131746031, null));
        }
        linearLayout.addView(uzfVar, g2i.r(ws7.K4, ws7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(rf6.M0(2131742426, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(pm.M(1.0f), 1.0f);
        linearLayout.addView(textView, g2i.t(-1, -2, 1, 24, 0, 24, 20));
        final k61 k61Var = new k61(null, context, true);
        k61Var.setRoundRadius(24);
        k61Var.setColor(-1);
        k61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new fn2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131742587, null));
        } else {
            fn2 fn2Var = new fn2(R.drawable.mini_gram_24, 0);
            fn2Var.c(pm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(fn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) rf6.M0(2131742402, null));
        }
        k61Var.setText(spannableStringBuilder);
        linearLayout.addView(k61Var, g2i.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            k61Var.setVisibility(yy8Var != null ? 0 : 8);
        }
        View m = of4.m(context, R.drawable.ic_close_white);
        m.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        m.setContentDescription(rf6.M0(2131751964, null));
        u8i.a(m);
        frameLayout.addView(m, g2i.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        sy0Var.Q = frameLayout;
        sy0Var.w = true;
        sy0Var.w0 = false;
        sy0Var.x0 = false;
        sy0Var.E(-12207881);
        m.setOnClickListener(new mi(sy0Var, (byte) 6));
        uzfVar.f = new av2(str, (byte) 10);
        sy0Var.show();
        sy0Var.t0(-12207881);
        pm.t3(sy0Var, -12207881, false, null);
        pm.n3(sy0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && sy0Var.getWindow() != null) {
            sy0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        k61Var.setOnClickListener(new View.OnClickListener() { // from class: jyf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                sy0 sy0Var2 = sy0Var;
                if (!z2) {
                    sy0Var2.dismiss();
                    yy8Var.run();
                    return;
                }
                k61 k61Var2 = k61Var;
                if (k61Var2.U) {
                    return;
                }
                k61Var2.setLoading(true);
                oyf oyfVar = new oyf(k61Var2, sy0Var2, wueVar, (byte) 0);
                int i2 = i;
                c F = c.F(i2);
                F.H0(new i0f(i2, oyfVar, F, (byte) 6));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, wue wueVar, Runnable runnable) {
        int i2;
        int i3;
        int indexOf = str.indexOf("**");
        int indexOf2 = str.indexOf("**", indexOf + 1);
        String replace = str.replace("**", "");
        if (indexOf < 0 || indexOf2 < 0 || (i3 = indexOf2 - indexOf) <= 2) {
            indexOf = -1;
            i2 = 0;
        } else {
            i2 = i3 - 2;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(replace);
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new gh1(i, wueVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0548  */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout r0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, tjf tjfVar, rjf rjfVar, byte[] bArr, jg2 jg2Var, wue wueVar, ep7[] ep7VarArr, boolean z) {
        String A;
        String str;
        azf azfVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        SpannableString[] spannableStringArr;
        mqe mqeVar;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        bzf bzfVar;
        int i3;
        dzf dzfVar;
        final ep7[] ep7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final wue wueVar2 = wueVar;
        boolean z2 = tjfVar != null;
        final ?? j = dd8.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, g2i.o(-1, 56));
        int i4 = ave.A6;
        ave.u0(i4, wueVar2);
        int i5 = ave.c6;
        int u0 = ave.u0(i5, wueVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView3, i4, wueVar2, mode);
        rq9 d0 = ave.d0(u0, 1, -1);
        xve M = bwe.M(i5);
        imageView3.setBackground(d0);
        bwe.j(imageView3, d0, null, M, wueVar2);
        imageView3.setContentDescription(rf6.M0(2131751964, null));
        frameLayout.addView(imageView3, g2i.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        bwe.s(imageView4, i4, wueVar2, mode);
        rq9 d02 = ave.d0(u0, 1, -1);
        xve M2 = bwe.M(i5);
        imageView4.setBackground(d02);
        bwe.j(imageView4, d02, null, M2, wueVar2);
        imageView4.setContentDescription(rf6.M0(2131754834, null));
        imageView4.setVisibility(tjfVar != null ? 8 : 0);
        frameLayout.addView(imageView4, g2i.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, g2i.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        b1g b1gVar = new b1g(ws7.E1, context, z);
        b1gVar.setTag(b1g.class);
        linearLayout2.addView(b1gVar, g2i.t(ws7.E1, ws7.E1, 1, 0, 0, 0, -8));
        azf azfVar2 = new azf(context);
        azfVar2.setSingleLine(true);
        azfVar2.setGravity(17);
        azfVar2.setIncludeFontPadding(false);
        azfVar2.setTextSize(1, 40.0f);
        azfVar2.setTypeface(pm.o());
        linearLayout2.addView(azfVar2, g2i.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = ave.t6;
        bwe.X(textView2, i6, wueVar2);
        linearLayout2.addView(textView2, g2i.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(ave.J(pm.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, g2i.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, g2i.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(rf6.M0(2131742486, null));
            of4.x(textView3, i4, wueVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, g2i.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            wud wudVar = wallettransaction.nft;
            wf0 wf0Var = new wf0(context);
            wf0Var.setRoundRadius(pm.M(12.0f));
            wf0Var.setContentDescription(wudVar.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            bwe.x(wf0Var, mutate, i6, wueVar2, mode);
            tq5 c = wl2.c(wudVar, false);
            if (c != null) {
                wf0Var.n(c, "120_120", mutate, wudVar);
            } else {
                wf0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(wf0Var, g2i.r(ws7.E1, ws7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(wudVar.name) ? rf6.M0(2131742582, null) : wudVar.name);
            of4.x(textView4, i4, wueVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, g2i.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            dcd dcdVar = wallettransaction.peer;
            if (dcdVar == null) {
                str = null;
                if (tjfVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            ysa ysaVar = new ysa(wueVar2, context, false);
                            ysaVar.r = false;
                            ysaVar.setTextSize(1, 15.0f);
                            bwe.X(ysaVar, i4, wueVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i7 = 0;
                            for (int i8 = 25; i7 < i8; i8 = 25) {
                                sb.append("a");
                                i7++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            qte qteVar = new qte();
                            qteVar.a |= 256;
                            spannableString.setSpan(new rte(qteVar, 0), 0, spannableString.length(), 33);
                            ysaVar.setText(spannableString);
                            c77 c77Var = new c77(0, false, false, null);
                            c77Var.x = false;
                            c77Var.w = Integer.valueOf(ave.u0(ave.Sl, wueVar2));
                            ysaVar.setBackground(c77Var);
                            ysaVar.setPadding(pm.M(19.0f), pm.M(6.0f), pm.M(15.0f), pm.M(11.0f));
                            linearLayout2.addView(ysaVar, g2i.t(-2, -2, 1, 32, 15, 32, 0));
                            u8i.a(ysaVar);
                            i2 = 1;
                            azfVar = azfVar2;
                            textView = textView2;
                            imageView = imageView4;
                            wueVar2 = wueVar;
                            ysaVar.setOnClickListener(new x63(new boolean[]{false}, ep7VarArr, wueVar, ysaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            mqe mqeVar2 = new mqe(context, wueVar2);
                            j.addView(mqeVar2, g2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (tjfVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = pm.M(22.0f);
                                int M4 = pm.M(22.0f);
                                int i9 = ave.U6;
                                ShapeDrawable a0 = ave.a0(M3, M4, ave.u0(i9, wueVar2));
                                xve M5 = bwe.M(i9);
                                frameLayout3.setBackground(a0);
                                bwe.j(frameLayout3, a0, M5, null, wueVar2);
                                final psf psfVar = new psf(textViewArr2, spannableStringArr2, (byte) 14);
                                final Runnable[] runnableArr = new Runnable[1];
                                wue wueVar3 = wueVar2;
                                spannableStringArr = spannableStringArr2;
                                final ul0 ul0Var = new ul0(runnableArr, textViewArr2, i, wueVar3, wallettransaction, strArr2, zArr2, bArr);
                                mqeVar = mqeVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                bzf bzfVar2 = new bzf(context, wueVar3);
                                bzfVar2.setHint(rf6.M0(2131742445, null));
                                bzfVar2.setText(strArr2[0]);
                                bzfVar2.setPadding(pm.M(16.0f), pm.M(f), pm.M(64.0f), pm.M(12.0f));
                                int i10 = ave.A6;
                                bwe.X(bzfVar2, i10, wueVar3);
                                xve K = bwe.K(0.65f, i10);
                                bwe.n(bzfVar2, 1, K.a, -1, 2, K.d, wueVar);
                                wueVar2 = wueVar;
                                bzfVar2.setMaxLines(4);
                                frameLayout3.addView(bzfVar2, g2i.d(-1, -2.0f, ws7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                bzfVar2.addTextChangedListener(new czf(strArr2, psfVar, runnableArr, ul0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = j;
                                    bzfVar = bzfVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    u8i.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, g2i.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    bwe.s(imageView6, zArr2[0] ? ave.xi : ave.t6, wueVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = ave.c6;
                                    strArr = strArr2;
                                    rq9 d03 = ave.d0(ave.u0(i11, wueVar2), 1, -1);
                                    xve M6 = bwe.M(i11);
                                    imageView6.setBackground(d03);
                                    bwe.j(imageView6, d03, null, M6, wueVar2);
                                    final wj5[] wj5VarArr = new wj5[1];
                                    bzfVar = bzfVar2;
                                    imageView2 = imageView3;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: qyf
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new w91(imageView6, new AtomicBoolean(), zArr3, wueVar2, (byte) 1));
                                            duration.setInterpolator(t43.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            wj5[] wj5VarArr2 = wj5VarArr;
                                            wj5 wj5Var = wj5VarArr2[0];
                                            if (wj5Var != null) {
                                                wj5Var.f(true);
                                                wj5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                wj5 wj5Var2 = new wj5(context, 3);
                                                wj5VarArr2[0] = wj5Var2;
                                                wj5Var2.t();
                                                wj5Var2.setPadding(pm.M(10.0f), 0, pm.M(10.0f), 0);
                                                wj5Var2.v(rf6.M0(zArr3[0] ? 2131742433 : 2131742427, null));
                                                wj5Var2.setTranslationY(-(pm.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                wj5Var2.q(1.0f, -pm.M(26.0f));
                                                wj5Var2.s(20.0f);
                                                wj5Var2.u(pm.M(12.0f), pm.M(4.0f), ave.q1(0.25f, -16777216));
                                                frameLayout5.addView(wj5Var2, g2i.e(-1, ws7.d3, 87));
                                                wj5Var2.y();
                                                wj5Var2.u0 = new pi(wj5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            psfVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            ul0 ul0Var2 = ul0Var;
                                            pm.r(ul0Var2);
                                            pm.i3(ul0Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = j;
                                    viewGroup = frameLayout3;
                                    wueVar2 = wueVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, g2i.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, g2i.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                spannableStringArr = spannableStringArr2;
                                mqeVar = mqeVar2;
                                linearLayout = j;
                                strArr = strArr2;
                                zArr = zArr2;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                bzfVar = null;
                            }
                            k61 i12 = loa.i(24, wueVar2, context, true);
                            i12.setText(rf6.M0(2131747363, null));
                            linearLayout.addView(i12, g2i.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            nj5 nj5Var = new nj5(linearLayout, azfVar, textView, ep7VarArr, wueVar2, i, mqeVar, tjfVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new psf(nj5Var, wallettransactionArr, (byte) 15));
                            nj5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                dzfVar = null;
                            } else {
                                i3 = i;
                                dzf dzfVar2 = new dzf(i3, wallettransactionArr, nj5Var);
                                if (wallettransaction2.preview) {
                                    c F = c.F(i3);
                                    String str2 = wallettransaction2.id;
                                    av6 av6Var = new av6((Object) wallettransaction2, (Object) nj5Var, (Object) wallettransactionArr, (byte) 21);
                                    HashMap hashMap = F.O;
                                    b bVar = F.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i13 = 0;
                                        while (i13 < size) {
                                            Object obj = arrayList.get(i13);
                                            i13++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                av6Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        av6Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        yne yneVar = new yne();
                                        yneVar.id = new ArrayList<>();
                                        yneVar.id.add(str2);
                                        ConnectionsManager.getInstance(F.a).sendRequestTyped(yneVar, new mc(b), new p((Object) F, (Object) av6Var, (Object) str2, (byte) 15));
                                    }
                                }
                                dzfVar = dzfVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new ezf(nj5Var, wallettransactionArr, dzfVar, i3, rjfVar, ep7VarArr, strArr3, zArr3));
                            if (tjfVar != null) {
                                wud wudVar2 = wallettransaction2.nft;
                                i12.setText(rf6.V(null, null, 2131742406, wudVar2 != null ? TextUtils.isEmpty(wudVar2.name) ? rf6.M0(2131742582, null) : wallettransaction2.nft.name : c.y(Math.abs(wallettransaction2.amount), false)));
                                ep7VarArr2 = ep7VarArr;
                                i12.setOnClickListener(new lb5(i12, bzfVar, tjfVar, strArr3, zArr3, ep7VarArr2, wueVar, (byte) 2));
                            } else {
                                ep7VarArr2 = ep7VarArr;
                                if (jg2Var != null) {
                                    i12.setText(rf6.M0(2131742446, null));
                                    i12.setOnClickListener(new kpe(jg2Var, ep7VarArr2, (byte) 20));
                                } else {
                                    i12.setOnClickListener(new View.OnClickListener() { // from class: pyf
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            ep7[] ep7VarArr3 = ep7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    ep7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    ep7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: pyf
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    ep7[] ep7VarArr3 = ep7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            ep7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            ep7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new bg(ep7VarArr2, wueVar, i, imageView7, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        ysa ysaVar2 = new ysa(context);
                        ysaVar2.setTextSize(1, 15.0f);
                        bwe.X(ysaVar2, i4, wueVar2);
                        f = 11.0f;
                        ysaVar2.setText(wx3.m(wallettransaction.comment, ysaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        ysaVar2.setTextIsSelectable(true);
                        c77 c77Var2 = new c77(0, false, false, null);
                        c77Var2.x = false;
                        c77Var2.w = Integer.valueOf(ave.u0(ave.Sl, wueVar2));
                        ysaVar2.setBackground(c77Var2);
                        ysaVar2.setPadding(pm.M(19.0f), pm.M(9.0f), pm.M(15.0f), pm.M(8.0f));
                        linearLayout2.addView(ysaVar2, g2i.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    azfVar = azfVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    azfVar = azfVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                mqe mqeVar22 = new mqe(context, wueVar2);
                j.addView(mqeVar22, g2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (tjfVar != null) {
                }
                k61 i122 = loa.i(24, wueVar2, context, true);
                i122.setText(rf6.M0(2131747363, null));
                linearLayout.addView(i122, g2i.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b3 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                nj5 nj5Var2 = new nj5(linearLayout, azfVar, textView, ep7VarArr, wueVar2, i, mqeVar, tjfVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new psf(nj5Var2, wallettransactionArr2, (byte) 15));
                nj5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new ezf(nj5Var2, wallettransactionArr2, dzfVar, i3, rjfVar, ep7VarArr, strArr32, zArr32));
                if (tjfVar != null) {
                }
                final byte b22 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: pyf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        ep7[] ep7VarArr3 = ep7VarArr2;
                        switch (b222) {
                            case 0:
                                ep7VarArr3[0].dismiss();
                                break;
                            default:
                                ep7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new bg(ep7VarArr2, wueVar, i, imageView72, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            A = dcdVar.address;
        } else {
            A = c.F(i).A();
        }
        str = A;
        if (tjfVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        mqe mqeVar222 = new mqe(context, wueVar2);
        j.addView(mqeVar222, g2i.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (tjfVar != null) {
        }
        k61 i1222 = loa.i(24, wueVar2, context, true);
        i1222.setText(rf6.M0(2131747363, null));
        linearLayout.addView(i1222, g2i.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b32 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        nj5 nj5Var22 = new nj5(linearLayout, azfVar, textView, ep7VarArr, wueVar2, i, mqeVar, tjfVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new psf(nj5Var22, wallettransactionArr22, (byte) 15));
        nj5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new ezf(nj5Var22, wallettransactionArr22, dzfVar, i3, rjfVar, ep7VarArr, strArr322, zArr322));
        if (tjfVar != null) {
        }
        final byte b222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: pyf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                ep7[] ep7VarArr3 = ep7VarArr2;
                switch (b2222) {
                    case 0:
                        ep7VarArr3[0].dismiss();
                        break;
                    default:
                        ep7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new bg(ep7VarArr2, wueVar, i, imageView722, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static void r1(pgf pgfVar, boolean z) {
        boolean canScrollVertically = pgfVar.canScrollVertically(-1);
        pgfVar.j3.O(z);
        pgfVar.e0();
        if (canScrollVertically) {
            return;
        }
        pgfVar.i3.g1(0, 0);
    }

    public static String u0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence v0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return rf6.M0(2131742296, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                spannableStringBuilder.append(i % 16 == 0 ? '\n' : ' ');
                spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i));
            if (i % 4 == 3) {
                spannableStringBuilder.length();
            }
        }
        spannableStringBuilder.setSpan(new q1((Object) str, runnable, (byte) 9), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder w0(int i, long j, wue wueVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        fn2 fn2Var = new fn2(R.drawable.wallet_gram_small, 2);
        fn2Var.d = false;
        fn2Var.c(pm.M(16.0f));
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new nq4(ave.t6, wueVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Uri y1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (D0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static Typeface z0(Context context) {
        Typeface typeface = h1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface r1 = pm.r1("fonts/rmono.ttf");
            h1 = r1;
            return r1;
        }
        ol.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        h1 = build;
        return build;
    }

    public static String z1(Uri uri) {
        if (!D0(uri.getHost())) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() != 1) {
            return null;
        }
        String str = pathSegments.get(0);
        if ("sendgrams".equalsIgnoreCase(str) || !str.matches("[a-zA-Z][a-zA-Z0-9_]{3,31}")) {
            return null;
        }
        return str;
    }

    public final boolean A0() {
        vyf vyfVar;
        if (this.z0 || (vyfVar = this.w0) == null || !vyfVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.w0.getParent();
        za zaVar = this.a;
        return parent == zaVar.i3.m(zaVar.j3.H.size() - 1);
    }

    public final boolean B0() {
        View m;
        za zaVar = this.a;
        return zaVar != null && (m = zaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean C0() {
        vyf vyfVar = this.w0;
        return vyfVar != null && this.a != null && (vyfVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F0(Context context, woa woaVar, View view) {
        c F = c.F(this.currentAccount);
        final wx5 L = wx5.L(this, view);
        L.d0(0.0f, -pm.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        wx5 M = L.M();
        M.b(R.drawable.ic_ab_back, rf6.M0(2131742599, null), new po1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        ouf oufVar = new ouf((Object) this, (Object) linearLayout, (Object) F, (Object) L, (byte) 4);
        M.r(scrollView, g2i.o(-1, ws7.U5));
        L.b(R.drawable.wallet_globe, rf6.M0(2131742554, null), new gmf(oufVar, L, M, (byte) 10), false);
        c8 B = L.B();
        b53 b53Var = F.h;
        String i = b53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new je6(pm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final ouf oufVar2 = new ouf((Object) F, (Object) new boolean[]{b53Var.f() != null}, (Object) B, (Object) oufVar, (byte) 5);
        this.b1.add(oufVar2);
        oufVar.run();
        L.b(R.drawable.wallet_lock, rf6.M0(2131747189, null), new Runnable(this) { // from class: nyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                wx5 wx5Var = L;
                wzf wzfVar = this.b;
                wzfVar.getClass();
                switch (b3) {
                    case 0:
                        wx5Var.v();
                        wzfVar.presentFragment(PasscodeActivity.u0());
                        break;
                    case 1:
                        wx5Var.v();
                        wzfVar.presentFragment(new j2g());
                        break;
                    case 2:
                        wx5Var.v();
                        wzfVar.presentFragment(new t51((byte) 1));
                        break;
                    default:
                        wx5Var.v();
                        wzf.X0(wzfVar.getParentActivity(), wzfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, rf6.M0(2131742485, null), new Runnable(this) { // from class: nyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                wx5 wx5Var = L;
                wzf wzfVar = this.b;
                wzfVar.getClass();
                switch (b3) {
                    case 0:
                        wx5Var.v();
                        wzfVar.presentFragment(PasscodeActivity.u0());
                        break;
                    case 1:
                        wx5Var.v();
                        wzfVar.presentFragment(new j2g());
                        break;
                    case 2:
                        wx5Var.v();
                        wzfVar.presentFragment(new t51((byte) 1));
                        break;
                    default:
                        wx5Var.v();
                        wzf.X0(wzfVar.getParentActivity(), wzfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, rf6.M0(2131742562, null), new Runnable(this) { // from class: nyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                wx5 wx5Var = L;
                wzf wzfVar = this.b;
                wzfVar.getClass();
                switch (b32) {
                    case 0:
                        wx5Var.v();
                        wzfVar.presentFragment(PasscodeActivity.u0());
                        break;
                    case 1:
                        wx5Var.v();
                        wzfVar.presentFragment(new j2g());
                        break;
                    case 2:
                        wx5Var.v();
                        wzfVar.presentFragment(new t51((byte) 1));
                        break;
                    default:
                        wx5Var.v();
                        wzf.X0(wzfVar.getParentActivity(), wzfVar.getResourceProvider());
                        break;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, rf6.M0(2131742269, null), new Runnable(this) { // from class: nyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                wx5 wx5Var = L;
                wzf wzfVar = this.b;
                wzfVar.getClass();
                switch (b32) {
                    case 0:
                        wx5Var.v();
                        wzfVar.presentFragment(PasscodeActivity.u0());
                        break;
                    case 1:
                        wx5Var.v();
                        wzfVar.presentFragment(new j2g());
                        break;
                    case 2:
                        wx5Var.v();
                        wzfVar.presentFragment(new t51((byte) 1));
                        break;
                    default:
                        wx5Var.v();
                        wzf.X0(wzfVar.getParentActivity(), wzfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        yoa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(pm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                poa poaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                yoa menuOverlay = poaVar.getMenuOverlay();
                if (menuOverlay != null && woaVar.getParent() == poaVar.d) {
                    menuOverlay.h(poaVar, woaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new hy0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: myf
                        public final /* synthetic */ wzf b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            ouf oufVar3 = oufVar2;
                            wzf wzfVar = this.b;
                            switch (b5) {
                                case 0:
                                    wzfVar.b1.remove(oufVar3);
                                    break;
                                default:
                                    wzfVar.b1.remove(oufVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: myf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                ouf oufVar3 = oufVar2;
                wzf wzfVar = this.b;
                switch (b5) {
                    case 0:
                        wzfVar.b1.remove(oufVar3);
                        break;
                    default:
                        wzfVar.b1.remove(oufVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        j4h.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        avd d = h85.e(this.currentAccount).d();
        if (d == null || d.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            g85 g85Var = new g85();
            g85Var.action = zbd.b;
            wallettransaction.peer = g85Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = d.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            V0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        String str;
        int i;
        avd d = h85.e(this.currentAccount).d();
        if (d == null || d.staked <= 0) {
            vei.i(getParentActivity(), this.currentAccount, getResourceProvider(), new hyf(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        wue resourceProvider = getResourceProvider();
        hyf hyfVar = new hyf(this, (byte) 10);
        hyf hyfVar2 = new hyf(this, (byte) 11);
        avd d2 = h85.e(i2).d();
        if (d2 == null) {
            return;
        }
        sy0 j = qp8.j(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout h = vei.h(2131742332, resourceProvider, parentActivity);
        frameLayout.addView(h, g2i.c(-2.0f, -1));
        mqe mqeVar = new mqe(parentActivity, resourceProvider);
        mqeVar.g(rf6.M0(2131742349, null), vei.j(i2, vei.f(vei.d(d2.staked), false), d2.staked, false, resourceProvider), null, null);
        if (TLObject.hasFlag(d2.flags, 16)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(vei.f(vei.e(d2.earned_total, true), false));
            if (d2.earned_total > 0) {
                spannableStringBuilder.setSpan(new nq4(ave.dk, resourceProvider), 1, spannableStringBuilder.length(), 33);
            }
            mqeVar.g(rf6.M0(2131742355, null), vei.j(i2, spannableStringBuilder, d2.earned_total, false, resourceProvider), null, null);
        }
        mqeVar.g(rf6.M0(2131742352, null), rf6.a0(null, null, 2131742361, vei.b(d2.apr)), null, null);
        if (TLObject.hasFlag(d2.flags, 4) && d2.daily_profit > 0) {
            String M0 = rf6.M0(2131742354, null);
            long j2 = d2.daily_profit;
            mqeVar.g(M0, vei.j(i2, vei.f(vei.e(j2, false), false), j2, true, resourceProvider), null, null);
        }
        if (TLObject.hasFlag(d2.flags, 8) && d2.monthly_profit > 0) {
            String M02 = rf6.M0(2131742353, null);
            long j3 = d2.monthly_profit;
            mqeVar.g(M02, vei.j(i2, vei.f(vei.e(j3, false), false), j3, true, resourceProvider), null, null);
        }
        h.addView(mqeVar, g2i.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (d2.halted) {
            i = 2131742368;
        } else {
            if (!d2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    bwe.X(textView, ave.t6, resourceProvider);
                    textView.setText(str);
                    h.addView(textView, g2i.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (d2.halted) {
                    LinearLayout n = of4.n(parentActivity, 0);
                    h.addView(n, g2i.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    k61 k61Var = new k61(resourceProvider, parentActivity, true);
                    byte b = 24;
                    k61Var.setRoundRadius(24);
                    int i3 = ave.fk;
                    k61Var.setColor(ave.u0(i3, resourceProvider));
                    k61Var.i(vei.k(ave.u0(i3, resourceProvider), rf6.M0(2131742337, null), false), false, true);
                    k61Var.setOnClickListener(new kpe(j, hyfVar, (byte) 23));
                    n.addView(k61Var, g2i.m(1.0f, 0, 48, 0, d2.deposits_closed ? 0 : 5, 0));
                    if (!d2.deposits_closed) {
                        k61 k61Var2 = new k61(resourceProvider, parentActivity, true);
                        k61Var2.setRoundRadius(24);
                        k61Var2.i(vei.k(ave.u0(ave.xi, resourceProvider), rf6.M0(2131742344, null), true), false, true);
                        k61Var2.setOnClickListener(new kpe(j, hyfVar2, b));
                        n.addView(k61Var2, g2i.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    h.setPadding(h.getPaddingLeft(), h.getPaddingTop(), h.getPaddingRight(), pm.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                bwe.s(imageView, ave.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i4 = ave.c6;
                rq9 d0 = ave.d0(ave.u0(i4, resourceProvider), 1, -1);
                xve M = bwe.M(i4);
                imageView.setBackground(d0);
                bwe.j(imageView, d0, null, M, resourceProvider);
                imageView.setContentDescription(rf6.M0(2131751964, null));
                imageView.setOnClickListener(new mi(j, (byte) 8));
                frameLayout.addView(imageView, g2i.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                j.Q = frameLayout;
                j.show();
            }
            i = 2131742379;
        }
        str = rf6.M0(i, null);
        if (str != null) {
        }
        if (d2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        bwe.s(imageView2, ave.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i42 = ave.c6;
        rq9 d02 = ave.d0(ave.u0(i42, resourceProvider), 1, -1);
        xve M2 = bwe.M(i42);
        imageView2.setBackground(d02);
        bwe.j(imageView2, d02, null, M2, resourceProvider);
        imageView2.setContentDescription(rf6.M0(2131751964, null));
        imageView2.setOnClickListener(new mi(j, (byte) 8));
        frameLayout.addView(imageView2, g2i.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
        j.Q = frameLayout;
        j.show();
    }

    public final void K0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void L0() {
        Y0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void M0() {
        c F = c.F(this.currentAccount);
        k61 k61Var = this.N0;
        if (k61Var.U) {
            return;
        }
        k61Var.setLoading(true);
        boolean z = false;
        F.H0(new db1((Object) F, (Object) new li9(this, F, (byte) 29), z, z, (byte) 3));
    }

    public final void N0(String str, c cVar, wx5 wx5Var, LinearLayout linearLayout, mub mubVar) {
        if (mubVar == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setText(mubVar.currency);
        c8Var.setSubtext(!TextUtils.isEmpty(mubVar.translatedTitle) ? mubVar.translatedTitle : mubVar.title);
        boolean equals = TextUtils.equals(str, mubVar.currency);
        c8Var.b.setPadding(0, 0, pm.M(equals ? 42.0f : 0.0f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new v05(cVar, mubVar, wx5Var, (byte) 25));
        linearLayout.addView(c8Var, g2i.o(ws7.d3, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, wx5 wx5Var) {
        mub mubVar;
        wzf wzfVar;
        ArrayList<mub> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        dqd f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                zm4 zm4Var = new zm4(getParentActivity(), getResourceProvider());
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(31);
                linearLayout2.addView(zm4Var, g2i.o(ws7.d3, -2));
            }
            return;
        }
        b53 b53Var = cVar2.h;
        b53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        dqd f2 = b53Var.f();
        mub mubVar2 = null;
        if (f2 == null || (arrayList = f2.rates) == null) {
            mubVar = null;
        } else {
            int size = arrayList.size();
            mubVar = null;
            int i2 = 0;
            while (i2 < size) {
                mub mubVar3 = arrayList.get(i2);
                i2++;
                mub mubVar4 = mubVar3;
                if (mubVar4 != null) {
                    if (TextUtils.equals(mubVar4.currency, "USD")) {
                        mubVar2 = mubVar4;
                    } else if (TextUtils.equals(mubVar4.currency, "EUR")) {
                        mubVar = mubVar4;
                    }
                }
            }
        }
        if (mubVar2 == null) {
            mubVar2 = b53.e();
        }
        arrayList2.add(mubVar2);
        if (mubVar != null) {
            arrayList2.add(mubVar);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(b53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    b53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            b53.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            b53.a(linkedHashSet, (String) gg7.w1(b53Var.a).r4.g0.g);
            b53.c(linkedHashSet, rf6.D0().y);
            b53.c(linkedHashSet, rf6.D0().z);
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<mub> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            mub mubVar5 = arrayList3.get(i3);
                            i3++;
                            mub mubVar6 = mubVar5;
                            if (mubVar6 != null && TextUtils.equals(mubVar6.currency, str)) {
                                arrayList2.add(mubVar6);
                                break;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            mub mubVar7 = (mub) arrayList2.get(i4);
            if (mubVar7 != null && hashSet.add(mubVar7.currency)) {
                N0(g, cVar2, wx5Var, linearLayout2, mubVar7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            wzfVar = this;
        } else {
            wzfVar = this;
            linearLayout2.addView(new l8(getParentActivity(), wzfVar.resourceProvider), g2i.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            mub mubVar8 = f.rates.get(i5);
            if (mubVar8 != null && !hashSet.contains(mubVar8.currency)) {
                wzfVar.N0(g, cVar, wx5Var, linearLayout2, mubVar8);
            }
            i5++;
            wzfVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            gg7.w1(i).e2().A(z1, null, new xr0(i, (Object) new lyf(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new p96((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
                return;
            }
            pm.h3(new hyf(this, (byte) 18));
        }
    }

    public final /* synthetic */ Integer Q0() {
        int bottom = this.simpleActionBar.getBottom();
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            bottom = Math.max(bottom, (int) (frameLayout.getY() + this.q0.getHeight()));
        }
        return Integer.valueOf(bottom);
    }

    public final void R0(String str) {
        Activity parentActivity = getParentActivity();
        int i = this.currentAccount;
        wue resourceProvider = getResourceProvider();
        Pattern pattern = bjf.a;
        wif wifVar = new wif(parentActivity, str, resourceProvider, true, i);
        o6e o6eVar = new o6e();
        w0c w0cVar = new w0c();
        w0cVar.username = str;
        o6eVar.collectible = w0cVar;
        ConnectionsManager.getInstance(i).sendRequest(o6eVar, new h65(wifVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        pgf pgfVar = this.C0[0];
        if (pgfVar == null || !pgfVar.K || (bVar = this.O0) == null || bVar.l || bVar.i || pgfVar.i3.M0() < pgfVar.j3.H.size() - 3) {
            return;
        }
        this.O0.i();
    }

    public final CharSequence T0(int i) {
        xo xoVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                xoVar = this.E0;
                f = 100.0f;
            } else {
                xoVar = this.F0;
                f = 50.0f;
            }
            je6 je6Var = new je6(pm.M(f), xoVar);
            je6Var.a(ave.q1(0.45f, -1), ave.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(je6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (h85.e(this.currentAccount).j()) {
            os2.v(null, 2131742336, j41.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new t3g(z));
        }
    }

    public final void W0(wud wudVar) {
        fwc fwcVar = wudVar.gift;
        String str = null;
        if (fwcVar instanceof nxc) {
            nxc nxcVar = (nxc) fwcVar;
            zxa zxaVar = new zxa(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            zxaVar.g3 = wudVar;
            if (this.s0 != null) {
                zxaVar.h3 = new qqf(this, nxcVar, wudVar);
                zxaVar.i3 = new k49(this, wudVar, false, (byte) 20);
            }
            zxaVar.p2(nxcVar.slug, nxcVar, null);
            showDialog(zxaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        wue resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = bjf.l(zhf.w0, wudVar);
            byte b = 2;
            boolean z = false;
            if (l != null) {
                int i = zhf.w0;
                wif wifVar = new wif(parentActivity, l, resourceProvider, z, i);
                o6e o6eVar = new o6e();
                w0c w0cVar = new w0c();
                w0cVar.username = l;
                o6eVar.collectible = w0cVar;
                ConnectionsManager.getInstance(i).sendRequest(o6eVar, new h65(wifVar, b));
                return;
            }
            int i2 = ave.U6;
            int u0 = ave.u0(i2, resourceProvider);
            int i3 = ave.A6;
            ave.u0(i3, resourceProvider);
            x71 x71Var = new x71(parentActivity, z, 1, resourceProvider, (byte) 3);
            x71Var.d0 = i2;
            x71Var.o0(u0);
            x71Var.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(pm.M(12.0f), pm.M(28.0f), pm.M(12.0f), pm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            wf0 wf0Var = new wf0(parentActivity);
            wf0Var.setRoundRadius(pm.M(12.0f));
            wf0Var.setContentDescription(wudVar.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i4 = ave.t6;
            bwe.x(wf0Var, mutate, i4, resourceProvider, PorterDuff.Mode.SRC_IN);
            tq5 c = wl2.c(wudVar, false);
            if (c != null) {
                wf0Var.n(c, "120_120", mutate, wudVar);
            } else {
                wf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(wf0Var, g2i.r(ws7.E1, ws7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(wudVar.name) ? rf6.M0(2131742582, null) : wudVar.name);
            of4.x(textView, i3, resourceProvider, 1, 17.0f);
            int i5 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, g2i.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(wudVar.description);
            bwe.X(textView2, i4, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(wudVar.description) ? 8 : 0);
            linearLayout.addView(textView2, g2i.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, g2i.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i6 = 0;
            while (i6 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i5);
                int M = pm.M(16.0f);
                int i7 = ave.X5;
                int u02 = ave.u0(i7, resourceProvider);
                int i8 = ave.c6;
                int u03 = ave.u0(i8, resourceProvider);
                rq9 h0 = ave.h0(M, M, M, M, u02, u03, u03);
                xve M2 = bwe.M(i7);
                xve M3 = bwe.M(i8);
                linearLayout3.setBackground(h0);
                bwe.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = rf6.M0(i6 == 0 ? 2131742304 : 2131742408, str);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i6 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i9 = ave.A6;
                bwe.s(imageView, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, g2i.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                of4.x(textView3, i9, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, g2i.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, g2i.m(1.0f, 0, -1, i6 == 0 ? 0 : 4, i6 == 0 ? 4 : 0, 0));
                i6++;
                f = f2;
                i5 = 17;
                str = null;
            }
            ArrayList<vud> arrayList = wudVar.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                mqe mqeVar = new mqe(parentActivity, resourceProvider);
                int M4 = pm.M(10.0f);
                int i10 = ave.X5;
                ShapeDrawable Z = ave.Z(M4, ave.u0(i10, resourceProvider));
                xve M5 = bwe.M(i10);
                mqeVar.setBackground(Z);
                bwe.j(mqeVar, Z, M5, null, resourceProvider);
                ArrayList<vud> arrayList2 = wudVar.attributes;
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    vud vudVar = arrayList2.get(i11);
                    i11++;
                    vud vudVar2 = vudVar;
                    mqeVar.g(vudVar2.trait_type, vudVar2.value, null, null);
                }
                linearLayout.addView(mqeVar, g2i.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            k61 k61Var = new k61(resourceProvider, parentActivity, true);
            k61Var.setRoundRadius(24);
            k61Var.setText(rf6.M0(2131742468, null));
            linearLayout.addView(k61Var, g2i.o(-1, 48));
            x71Var.Q = scrollView;
            x71Var.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new kpe(x71Var, wudVar, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new p4f(parentActivity, (byte) 5));
            k61Var.setOnClickListener(new p4f(x71Var, (byte) 6));
            x71Var.show();
            x71Var.E(u0);
            pm.t3(x71Var, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() == null || this.Y0 != null || this.X0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.Y0 = l49.k(this, this.X0, new vb((byte) 14), new lyf(this, (byte) 3), new hyf(this, (byte) 14));
        }
    }

    public final void b1(boolean z) {
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        }
        if (this.A0 == null || this.q0 == null) {
            return;
        }
        if (!z) {
            this.r0.b(false);
            this.A0.setPosition(0);
        }
        u1();
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        boolean z2 = this.w0.isAttachedToWindow() && this.w0.isLaidOut();
        if (z) {
            this.A0.l(false);
        }
        if (!z2 || this.u0 == f) {
            c1(f);
            this.A0.l(false);
        } else {
            this.q0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
            this.v0 = ofFloat;
            ofFloat.setDuration(250L);
            this.v0.setInterpolator(t43.h);
            this.v0.addUpdateListener(new kyf(this, (byte) 0));
            this.v0.addListener(new v7(this, f, (byte) 8));
            this.v0.start();
        }
        if (this.a == null || this.z0 == d1()) {
            return;
        }
        q1(false);
    }

    public final void c1(float f) {
        this.u0 = f;
        this.q0.setAlpha(f);
        t1();
        int round = Math.round(pm.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        y1g y1gVar = this.s0;
        return (y1gVar == null || !y1gVar.t0) && super.canBeginSlide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        i1();
        rzf rzfVar = this.B0;
        if (rzfVar != null) {
            rzfVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        pgf[] pgfVarArr = this.C0;
        final byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        pgfVarArr[0] = null;
        byte b2 = 1;
        pgfVarArr[1] = null;
        q75 q75Var = this.P0;
        boolean z = (q75Var == null || q75Var.a.isEmpty()) ? false : true;
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        } else if (this.Q0) {
            this.n0 = 1;
        }
        y1g y1gVar = this.s0;
        if (y1gVar != null) {
            y1gVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        szf szfVar = new szf(this, context);
        szfVar.addView(createView, g2i.c(-1.0f, -1));
        this.fragmentView = szfVar;
        bwe.h(ave.U6, getResourceProvider(), szfVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        voa E = this.simpleActionBar.E();
        final byte b3 = 2;
        woa a = E.a(2, R.drawable.scan_qr);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: eyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                wzf wzfVar = this.b;
                switch (b4) {
                    case 0:
                        wzfVar.a1();
                        break;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        break;
                    case 2:
                        wzfVar.K0();
                        break;
                    case 3:
                        wzfVar.L0();
                        break;
                    default:
                        wzfVar.M0();
                        break;
                }
            }
        });
        woa a2 = E.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new v05(this, context, a2, (byte) 26));
        vyf vyfVar = new vyf(this, context, b2);
        this.V = vyfVar;
        vyfVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(4.0f));
        gzf gzfVar = new gzf(this, context);
        this.W = gzfVar;
        gzfVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new hyf(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(rf6.M0(2131742271, null));
        this.X = s0(this.Y, new hyf(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = s0(textView2, new hyf(this, objArr5 == true ? 1 : 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = s0(textView3, new hyf(this, b2));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = s0(textView4, new hyf(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.f0 = new vbb(context, getResourceProvider(), new hyf(this, b4), new hyf(this, b5));
        this.V.addView(this.W, g2i.c(-2.0f, -1));
        aa6 aa6Var = new aa6(context, null);
        this.i0 = aa6Var;
        this.k0 = false;
        aa6Var.setAlpha(0.0f);
        aa6 aa6Var2 = this.i0;
        int i = ave.t6;
        bwe.X(aa6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(rf6.M0(2131742329, null), ave.Rc, this.resourceProvider, new ch1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, g2i.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        hzf hzfVar = new hzf(this, context, objArr4 == true ? 1 : 0);
        this.j0 = hzfVar;
        hzfVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = ave.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = ave.c6;
        rq9 X = ave.X(themedColor, ave.s(themedColor2, getThemedColor(i3)), 16, 16);
        xve M = bwe.M(i2);
        xve p = bwe.p(i2, i3);
        wue resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        bwe.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, g2i.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = pm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new izf());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.m0.addView(imageView, g2i.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        bwe.X(textView5, ave.k7, this.resourceProvider);
        os2.q(16.0f, 1, 2131742429, textView5, null);
        this.m0.addView(textView5, g2i.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.m0.setOnClickListener(new View.OnClickListener(this) { // from class: eyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                wzf wzfVar = this.b;
                switch (b42) {
                    case 0:
                        wzfVar.a1();
                        break;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        break;
                    case 2:
                        wzfVar.K0();
                        break;
                    case 3:
                        wzfVar.L0();
                        break;
                    default:
                        wzfVar.M0();
                        break;
                }
            }
        });
        u8i.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, g2i.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, g2i.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        c4a c4aVar = new c4a(this, context);
        this.I = c4aVar;
        c4aVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        jzf jzfVar = new jzf(this, context);
        this.e = jzfVar;
        jzfVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: eyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                wzf wzfVar = this.b;
                switch (b42) {
                    case 0:
                        wzfVar.a1();
                        break;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        break;
                    case 2:
                        wzfVar.K0();
                        break;
                    case 3:
                        wzfVar.L0();
                        break;
                    default:
                        wzfVar.M0();
                        break;
                }
            }
        });
        this.a.H2.b.add(this.x);
        hzf hzfVar2 = new hzf(this, context, (byte) 1);
        this.f = hzfVar2;
        hzfVar2.setImportantForAccessibility(2);
        kzf kzfVar = new kzf(this, context);
        this.n = kzfVar;
        kzfVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, g2i.c(-2.0f, -1));
        szfVar.addView(this.n, g2i.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(iif.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        byte b7 = 23;
        nve nveVar = new nve(b7, context, this);
        this.K0 = nveVar;
        nveVar.setOrientation(0);
        this.K0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(12.0f));
        k61 k61Var = new k61(this.resourceProvider, context, true);
        k61Var.setRoundRadius(24);
        this.M0 = k61Var;
        k61Var.setText(rf6.M0(2131742611, null));
        this.K0.addView(this.M0, g2i.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: eyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                wzf wzfVar = this.b;
                switch (b42) {
                    case 0:
                        wzfVar.a1();
                        break;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        break;
                    case 2:
                        wzfVar.K0();
                        break;
                    case 3:
                        wzfVar.L0();
                        break;
                    default:
                        wzfVar.M0();
                        break;
                }
            }
        });
        k61 k61Var2 = new k61(this.resourceProvider, context, true);
        k61Var2.setRoundRadius(24);
        this.N0 = k61Var2;
        k61Var2.setText(rf6.M0(2131742407, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: eyf
            public final /* synthetic */ wzf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                wzf wzfVar = this.b;
                switch (b42) {
                    case 0:
                        wzfVar.a1();
                        break;
                    case 1:
                        wzfVar.presentFragment(new nef(6, null));
                        break;
                    case 2:
                        wzfVar.K0();
                        break;
                    case 3:
                        wzfVar.L0();
                        break;
                    default:
                        wzfVar.M0();
                        break;
                }
            }
        });
        this.K0.addView(this.N0, g2i.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        y1g y1gVar2 = new y1g(this, this.e, new xc9(this, szfVar, objArr3 == true ? 1 : 0, (byte) 20), null);
        this.s0 = y1gVar2;
        szfVar.addView(y1gVar2, g2i.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new vyf(this, context, objArr2 == true ? 1 : 0);
        byte b8 = 12;
        tr1 tr1Var = new tr1(this, context, this.resourceProvider, b8);
        this.A0 = tr1Var;
        tr1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new to0(b8, context, this));
        this.glassEngine.c(this.A0);
        trf k = this.A0.k(-2, true);
        this.p0 = k;
        k.i(i, ave.A6, i, i3, i2);
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        hn0 m = u3h.m(this.resourceProvider);
        trf trfVar = this.p0;
        cn0 c = baseSimpleGlass.c.c(trfVar, null, false);
        c.q(m);
        c.s(pm.M(20.0f));
        trfVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(pm.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        o2g o2gVar = new o2g(context, this.p0, this.resourceProvider, new lyf(this, objArr == true ? 1 : 0), new lyf(this, (byte) 1), new lyf(this, b3));
        this.r0 = o2gVar;
        o2gVar.setClipChildren(false);
        o2g o2gVar2 = this.r0;
        cn0 c2 = baseSimpleGlass.c.c(o2gVar2, null, false);
        c2.q(m);
        c2.s(pm.M(20.0f));
        o2gVar2.y = c2;
        o2gVar2.invalidate();
        this.q0.addView(this.r0, g2i.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        y1g y1gVar3 = this.s0;
        viewGroup.addView(frameLayout4, y1gVar3 != null ? viewGroup.indexOfChild(y1gVar3) : viewGroup.getChildCount(), g2i.e(-1, 40, 48));
        b1(this.o0);
        q75 q75Var2 = this.P0;
        if (q75Var2 != null) {
            this.s0.a0(q75Var2);
        }
        this.a.l(new pma(this, b7));
        kgf kgfVar = this.a.j3;
        kgfVar.r = false;
        kgfVar.O(false);
        rzf rzfVar2 = new rzf(this);
        this.B0 = rzfVar2;
        rzfVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new hyf(this, (byte) 15));
        this.a.post(new hyf(this, (byte) 16));
        return this.fragmentView;
    }

    public final boolean d1() {
        b bVar;
        if (this.o0 || (bVar = this.O0) == null || !bVar.c.isEmpty()) {
            return false;
        }
        b bVar2 = this.O0;
        return !bVar2.l && bVar2.i;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        kgf kgfVar;
        if (i2 == this.currentAccount) {
            if (i == ws7.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == ws7.E3) {
                x1();
                return;
            }
            if (i == ws7.k4) {
                v1();
                return;
            }
            byte b = 0;
            if (i == ws7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof led) {
                        this.d1 = true;
                        this.e1 = ((led) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 == null || (kgfVar = zaVar2.j3) == null) {
                            return;
                        }
                        kgfVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new twd(), new mc(b), new j2b(this, (byte) 15));
                return;
            }
            if (i != ws7.j4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.O0;
            if (obj2 != bVar || (zaVar = this.a) == null || zaVar.j3 == null) {
                return;
            }
            if (bVar.b.isEmpty()) {
                b bVar2 = this.O0;
                if (!bVar2.i) {
                    bVar2.i();
                }
            }
            q1(true);
        }
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(aff.m(this.V));
        this.h = arrayList.size();
        hzf hzfVar = this.f;
        aff affVar = new aff(-4);
        affVar.c = hzfVar;
        affVar.A = -1;
        affVar.e = true;
        arrayList.add(affVar);
        arrayList.add(aff.m(this.K0));
        boolean z = this.f0 != null && e1();
        this.g0 = z;
        if (z) {
            h85 e = h85.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(aff.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = rf6.M0(2131742404, null);
            String M02 = rf6.M0(2131742403, null);
            int i = nzf.b;
            aff M = aff.M(nzf.class);
            M.k = R.drawable.wallet_learn_instant;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = rf6.M0(2131742473, null);
            String M04 = rf6.M0(2131742472, null);
            aff M2 = aff.M(nzf.class);
            M2.k = R.drawable.wallet_learn_fees;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = rf6.M0(2131742589, null);
            String M06 = rf6.M0(2131742588, null);
            aff M3 = aff.M(nzf.class);
            M3.k = R.drawable.wallet_learn_verified;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(aff.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(aff.k(this.l0));
            }
            arrayList.add(aff.r(this.w0, true));
        }
        aa6 aa6Var = this.i0;
        if (aa6Var != null) {
            this.k0 = false;
            aa6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final boolean e1() {
        avd d = h85.e(this.currentAccount).d();
        if (d == null) {
            return false;
        }
        if (d.staked <= 0) {
            return (d.halted || d.deposits_closed) ? false : true;
        }
        return true;
    }

    @Override // mgf
    public final CharSequence f0() {
        return rf6.M0(2131742326, null);
    }

    public final void f1(long j) {
        if (this.a != null) {
            o2g o2gVar = this.r0;
            if (o2gVar != null) {
                o2gVar.a();
            }
            if (this.U0 <= 0.0f && B0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, t43.h);
                    return;
                }
                return;
            }
            this.a.I0();
            p0(true);
            hyf hyfVar = this.W0;
            pm.r(hyfVar);
            if (j > 0) {
                pm.i3(hyfVar, j + 260);
            }
        }
    }

    public final void g1(wx5 wx5Var, View view) {
        yoa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null) {
            wx5Var.c0();
            return;
        }
        simpleMenuOverlay.setOutlineProvider(null);
        simpleMenuOverlay.setTranslationZ(pm.M(20.0f));
        cpa cpaVar = this.g1;
        if (cpaVar == null || cpaVar.H != simpleMenuOverlay) {
            cpaVar = new cpa(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new qh0(this, (byte) 7));
            float O = pm.O(3.33f);
            float M = pm.M(4.0f);
            float M2 = pm.M(11.0f);
            cpaVar.J = O;
            cpaVar.K = M;
            cpaVar.L = M2;
            this.g1 = cpaVar;
        }
        yoa yoaVar = cpaVar.H;
        if (!yoaVar.L) {
            if (yoaVar.g(cpaVar)) {
                yoaVar.a(false);
            }
            cpaVar.M = view;
            if (!cpaVar.f) {
                cpaVar.e = view;
            }
            ViewGroup viewGroup = wx5Var.H;
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), TLObject.FLAG_31), 0);
            int M3 = pm.M(6.0f) + viewGroup.getMeasuredHeight();
            yoaVar.c(((View) yoaVar.getParent()).getHeight());
            yoaVar.b(view);
            float f = yoaVar.r0;
            float[] fArr = yoaVar.t0;
            float height = f - (fArr[1] + view.getHeight());
            cpaVar.N = height < ((float) M3) && fArr[1] - ((float) yoaVar.q0) > height;
            wx5Var.G0 = yoaVar;
            wx5Var.H0 = cpaVar;
            wx5Var.c0();
        }
        View view2 = this.fragmentView;
        if (view2 instanceof szf) {
            szf szfVar = (szf) view2;
            szfVar.R();
            szfVar.c0 = wx5Var;
            szfVar.d0 = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1() {
        this.Q0 = false;
        o2g o2gVar = this.r0;
        if (o2gVar != null) {
            o2gVar.b(false);
        }
        this.n0 = 0;
        tr1 tr1Var = this.A0;
        if (tr1Var != null) {
            tr1Var.setPosition(0);
        }
    }

    @Override // mgf
    public final void i0(aff affVar, View view) {
        q75 q75Var;
        Object obj = affVar.H;
        if (obj instanceof wud) {
            W0((wud) obj);
            return;
        }
        if (affVar.d == -10001 && (q75Var = this.P0) != null) {
            q75Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) affVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void i1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        jzf jzfVar = this.e;
        if (jzfVar != null) {
            jzfVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // mgf
    public final boolean j0(aff affVar, View view) {
        wud wudVar;
        final String l;
        y1g y1gVar;
        final byte b = 1;
        if ((view instanceof o1g) && (y1gVar = this.s0) != null) {
            y1gVar.T((o1g) view);
            return true;
        }
        final byte b2 = 0;
        if (view instanceof wl2) {
            Object obj = affVar.H;
            if ((obj instanceof wud) && (l = bjf.l(this.currentAccount, (wudVar = (wud) obj))) != null) {
                final String q = zo6.q(gg7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                wx5 K = wx5.K(this, view);
                K.b(R.drawable.msg_mention, rf6.M0(2131750432, null), new Runnable(this) { // from class: ryf
                    public final /* synthetic */ wzf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        String str = l;
                        wzf wzfVar = this.b;
                        switch (b3) {
                            case 0:
                                wzfVar.R0(str);
                                break;
                            case 1:
                                pm.g(str);
                                j41.b0(wzfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = wzfVar.getParentActivity();
                                wue resourceProvider = wzfVar.getResourceProvider();
                                String str2 = l;
                                wzfVar.showDialog(new bia(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_link, rf6.M0(2131751685, null), new Runnable(this) { // from class: ryf
                    public final /* synthetic */ wzf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        String str = q;
                        wzf wzfVar = this.b;
                        switch (b3) {
                            case 0:
                                wzfVar.R0(str);
                                break;
                            case 1:
                                pm.g(str);
                                j41.b0(wzfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = wzfVar.getParentActivity();
                                wue resourceProvider = wzfVar.getResourceProvider();
                                String str2 = q;
                                wzfVar.showDialog(new bia(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                final byte b3 = 2;
                K.b(R.drawable.msg_share, rf6.M0(2131744982, null), new Runnable(this) { // from class: ryf
                    public final /* synthetic */ wzf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        String str = q;
                        wzf wzfVar = this.b;
                        switch (b32) {
                            case 0:
                                wzfVar.R0(str);
                                break;
                            case 1:
                                pm.g(str);
                                j41.b0(wzfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = wzfVar.getParentActivity();
                                wue resourceProvider = wzfVar.getResourceProvider();
                                String str2 = q;
                                wzfVar.showDialog(new bia(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.menu_transfer, rf6.M0(2131742304, null), new psf(this, wudVar, (byte) 16), false);
                g1(K, view);
                return true;
            }
        }
        return false;
    }

    public final void k1() {
        c F = c.F(this.currentAccount);
        x1();
        this.N0.setEnabled(F.R() && F.e());
        if (!F.R()) {
            this.E0.setText(T0(0));
            this.F0.setText(T0(1));
            this.e.k(0L, 0L);
            return;
        }
        h85.e(this.currentAccount).k(false);
        v1();
        q75 q75Var = this.P0;
        if (q75Var != null && !q75Var.h && !q75Var.i && q75Var.m == null) {
            q75Var.f();
        }
        String A = F.A();
        if (TextUtils.isEmpty(A)) {
            return;
        }
        this.e.setCardNumber(u0(A.toUpperCase()));
    }

    public final void l1() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.K;
        if (rect.isEmpty() || !this.H.isAttachedToWindow()) {
            return;
        }
        jzf jzfVar = this.e;
        c4a c4aVar = this.I;
        Matrix matrix = this.L;
        if (jzfVar.g(c4aVar, matrix)) {
            float width = rect.width();
            float height = rect.height();
            int i = 0;
            while (true) {
                fArr = this.O;
                fArr2 = this.P;
                float f = 0.0f;
                if (i >= 4) {
                    break;
                }
                float f2 = (i == 1 || i == 2) ? width : 0.0f;
                if (i >= 2) {
                    f = height;
                }
                int i2 = i << 1;
                fArr[i2] = f2;
                int i3 = i2 + 1;
                fArr[i3] = f;
                fArr2[i2] = rect.left + f2;
                fArr2[i3] = rect.top + f;
                i++;
            }
            matrix.mapPoints(fArr2);
            c4a c4aVar2 = this.I;
            int[] iArr = this.S;
            c4aVar2.getLocationInWindow(iArr);
            View view = this.H;
            int[] iArr2 = this.R;
            view.getLocationInWindow(iArr2);
            this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float f4 = vp1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float V1 = pm.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                float[] fArr3 = this.Q;
                fArr3[i5] = V1;
                int i6 = i5 + 1;
                fArr3[i6] = pm.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
            }
            Matrix matrix2 = this.N;
            boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
            Matrix matrix3 = this.M;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.I.invalidate();
            }
            jzf jzfVar2 = this.e;
            Matrix matrix4 = jzfVar2.c;
            Matrix matrix5 = jzfVar2.e;
            Matrix matrix6 = jzfVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!jzfVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    jzfVar2.n = true;
                    jzfVar2.R.invalidate();
                }
            }
            float V12 = pm.V1(1.0f, 1.0952381f, this.I0);
            this.F0.setPivotX(0.0f);
            this.F0.setPivotY(0.0f);
            this.F0.setScaleX(V12);
            this.F0.setScaleY(V12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void m1() {
        c4a c4aVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.D0 == null || this.H == null || (c4aVar = this.I) == null || this.simpleActionBar == null) {
            return;
        }
        c4aVar.bringToFront();
        View m = this.a.i3.m(this.h);
        float i = m == null ? this.a.i3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.J0 = i;
        float f2 = this.U0;
        boolean z = f2 > 0.0f || this.T0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.T0) * i;
        }
        float M = pm.M(z ? 15.0f : 20.0f);
        FrameLayout frameLayout = this.q0;
        if (frameLayout != null) {
            frameLayout.setTranslationZ(M);
        }
        View view = this.S0;
        if (view != null) {
            view.setTranslationZ(M);
        }
        this.I0 = i;
        p1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + pm.M(24.0f)) * this.I0 : 0.0f;
        float V1 = pm.V1(1.0f, 0.8f, this.I0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(V1);
        this.e.setScaleY(V1);
        this.e.setAlpha(1.0f - Utilities.l(pm.B1(i, 0.75f, 1.0f)));
        this.e.setVisibility((z || (m != null && i < 1.0f && m.getBottom() > this.a.getPaddingTop() && m.getTop() < this.a.getHeight() - this.a.getPaddingBottom())) ? 0 : 4);
        int[] iArr = this.U;
        int[] iArr2 = this.T;
        if (m != null) {
            this.a.getLocationInWindow(iArr2);
            this.n.getLocationInWindow(iArr);
            r16 = 1;
            this.e.setTranslationX(((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]));
            this.e.setTranslationY(this.f.getY() + m.getY() + (iArr2[1] - iArr[1]) + max);
        } else {
            r16 = 1;
        }
        if (z) {
            boolean z2 = this.U0 == 0.0f ? r16 : false;
            float f3 = this.T0;
            if (z2) {
                min = 0.3f * f3;
                f = 0.6f;
            } else {
                min = Math.min(1.0f, 1.8f * f3) * 0.06f;
                f = 0.84f;
            }
            float f4 = min + f;
            this.simpleActionBar.getLocationInWindow(iArr2);
            this.n.getLocationInWindow(iArr);
            float M2 = (pm.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M2 = zo6.e(0.9f - f4, this.e.getHeight(), 2.0f, M2);
            }
            float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
            if (!z2) {
                f3 = Math.min(1.0f, f3 * 2.0f);
            }
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                float l = Utilities.l(1.0f - ((M2 - y) / (this.e.getHeight() * 0.5f)));
                if (l >= 1.0f) {
                    pm.r(this.W0);
                    ValueAnimator valueAnimator = this.V0;
                    if (valueAnimator != null) {
                        this.V0 = null;
                        valueAnimator.cancel();
                    }
                    this.T0 = 0.0f;
                    this.U0 = 0.0f;
                    m1();
                    return;
                }
                width = pm.V1(width, width2, l);
                M2 = pm.V1(M2, y, l);
                f4 = pm.V1(f4, 1.0f, l);
                f3 = pm.V1(f3, 1.0f, l);
            }
            this.e.setPivotX(r1.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(f4);
            this.e.setScaleY(f4);
            this.e.setTranslationX(width);
            this.e.setTranslationY(M2);
            this.e.setAlpha(f3);
        }
        boolean z3 = i > 0.0f ? r16 : false;
        if (this.J != z3 && (linearLayout = this.D0) != null) {
            Rect rect = this.K;
            if (z3) {
                if (linearLayout.getWidth() != 0 && this.D0.getHeight() != 0) {
                    rect.set(this.D0.getLeft(), this.D0.getTop(), this.D0.getRight(), this.D0.getBottom());
                }
            }
            this.e.setOnFrontContentPresented(null);
            pm.F2(this.D0);
            this.J = z3;
            if (z3) {
                this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.D0.layout(0, 0, rect.width(), rect.height());
                l1();
            } else {
                jzf jzfVar = this.e;
                jzfVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = jzfVar.Q;
                pm.F2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                f0g f0gVar = jzfVar.S;
                f0gVar.setScaleX(1.0f);
                f0gVar.setScaleY(1.0f);
                jzfVar.I.addView(linearLayout2, jzfVar.U);
                this.D0.layout(rect.left, rect.top, rect.right, rect.bottom);
                this.e.getClass();
                l1();
            }
            this.I.invalidate();
        }
        n1(i);
        if (this.J) {
            l1();
        }
        float f5 = 1.0f - i;
        this.simpleActionBar.setTitlesAlpha(f5);
        if (this.simpleActionBar.getTitleTextView() != null) {
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-pm.M(8.0f)));
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(ave.A6);
        this.E0.setTextColor(pm.f2(f, -1, themedColor));
        xo xoVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = en2.f(fArr[8], p1g.q(-7868417, 0, fArr), p1g.q(-7868417, 3, fArr));
        }
        xoVar.setTextColor(pm.f2(f, i, en2.p(themedColor, ws7.Y1)));
        g0g g0gVar = this.G0;
        if (g0gVar != null) {
            g0gVar.y = pm.f2(f, -1, getThemedColor(ave.xi));
        }
        mzf mzfVar = this.H0;
        if (mzfVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = en2.f(fArr2[8], p1g.q(-9577217, 0, fArr2), p1g.q(-9577217, 3, fArr2));
            }
            mzfVar.a = en2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        float f;
        float f2;
        if (this.M0 == null || this.N0 == null) {
            return;
        }
        float f3 = p1g.k(getThemedColor(ave.U6))[0];
        boolean z = f3 < 0.6f;
        int c = p1g.c(getThemedColor(ave.xi), fArr);
        if (z) {
            f2 = f3 + 0.25f;
            f = 1.0f;
        } else {
            f = f3 - 0.2f;
            f2 = 0.0f;
        }
        float[] k = p1g.k(c);
        float f4 = k[0];
        if (f4 < f2 || f4 > f) {
            c = (c & (-16777216)) | (p1g.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
        }
        if (c != this.Z0) {
            this.Z0 = c;
            int themedColor = en2.h(c) <= 0.550000011920929d ? getThemedColor(ave.Bi) : -16777216;
            k61[] k61VarArr = {this.M0, this.N0};
            for (int i = 0; i < 2; i++) {
                k61 k61Var = k61VarArr[i];
                k61Var.setColor(c);
                k61Var.setTextColor(themedColor);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        l49 l49Var = this.Y0;
        if (l49Var != null) {
            if (z) {
                l49Var.e();
            }
            return false;
        }
        o2g o2gVar = this.r0;
        if (o2gVar == null || !o2gVar.H) {
            return super.onBackPressed(z);
        }
        if (z) {
            o2gVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        rzf rzfVar = this.B0;
        if (rzfVar != null) {
            rzfVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        pgf y0 = y0();
        if (y0 != null) {
            y0.I0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (yzf.k0.compareAndSet(false, true)) {
            yzf.l0.postRunnable(new ch1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ws7.i4);
        getNotificationCenter().b(this, ws7.E3);
        getNotificationCenter().b(this, ws7.j4);
        getNotificationCenter().b(this, ws7.k4);
        getNotificationCenter().b(this, ws7.s0);
        c F = c.F(this.currentAccount);
        q75 D = F.D();
        this.P0 = D;
        hyf hyfVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(hyfVar)) {
            arrayList.add(hyfVar);
        }
        w03 w03Var = this.f1;
        if (w03Var != null) {
            w03Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new w03((Object) F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new twd(), new mc(b), new j2b(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        l49 l49Var = this.Y0;
        if (l49Var != null) {
            l49Var.g();
            pm.F2(this.Y0);
            this.Y0 = null;
        }
        pm.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        y1g y1gVar = this.s0;
        if (y1gVar != null) {
            y1gVar.p();
        }
        jzf jzfVar = this.e;
        if (jzfVar != null) {
            jzfVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        q75 q75Var = this.P0;
        if (q75Var != null) {
            q75Var.d.remove(this.R0);
        }
        i1();
        rzf rzfVar = this.B0;
        if (rzfVar != null) {
            rzfVar.b(null);
        }
        getNotificationCenter().n(this, ws7.i4);
        getNotificationCenter().n(this, ws7.E3);
        getNotificationCenter().n(this, ws7.j4);
        getNotificationCenter().n(this, ws7.k4);
        getNotificationCenter().n(this, ws7.s0);
        pm.r(this.h0);
        pm.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        w03 w03Var = this.f1;
        if (w03Var != null) {
            w03Var.run();
            this.f1 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.w0 != null) {
            s1(0);
            s1(1);
            this.w0.requestLayout();
        }
        aa6 aa6Var = this.i0;
        if (aa6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aa6Var.getLayoutParams();
            layoutParams.bottomMargin = pm.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        l49 l49Var = this.Y0;
        if (l49Var != null) {
            l49Var.g();
            pm.F2(this.Y0);
            this.Y0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            a1();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = pm.X2(rf6.M0(2131746034, null));
        alertDialog$Builder.j(rf6.M0(2131746832, null), new iyf(this));
        alertDialog$Builder.g(rf6.M0(2131751695, null), null);
        int i2 = ave.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ave.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        poa poaVar = this.simpleActionBar;
        if (poaVar != null) {
            poaVar.post(new hyf(this, (byte) 15));
        }
        c.F(this.currentAccount).O();
        if (this.P0 != null && c.F(this.currentAccount).R()) {
            this.P0.d();
        }
        k1();
        if (this.a != null) {
            q1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.E0 != null && this.F0 != null && this.e != null) {
                n1(this.I0);
            }
            jzf jzfVar = this.e;
            if (jzfVar != null && this.M0 != null && this.N0 != null) {
                o1(jzfVar.getStickerStyle());
            }
            aa6 aa6Var = this.i0;
            if (aa6Var != null) {
                aa6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            gzf gzfVar = this.W;
            if (gzfVar != null) {
                gzfVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        poa poaVar = this.simpleActionBar;
        if (poaVar != null && poaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(pm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, g2i.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        poa poaVar2 = this.simpleActionBar;
        if (poaVar2 != null) {
            poaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(pm.M(20.0f));
        }
        getBaseSimpleGlass().p = new xc0(this, (byte) 13);
    }

    public final void p0(boolean z) {
        pm.r(this.W0);
        float f = z ? 1.0f : 0.0f;
        if (this.U0 == f) {
            return;
        }
        this.U0 = f;
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        m1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.T0, f);
        this.V0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.V0.setInterpolator(z ? new t43(0.05d, 0.7d, 0.1d, 1.0d) : new t43(0.4d, 0.0d, 0.2d, 1.0d));
        this.V0.addUpdateListener(new kyf(this, (byte) 1));
        this.V0.addListener(new jsf(this, (byte) 9));
        this.V0.start();
    }

    public final void p1() {
        za zaVar = this.a;
        if (zaVar == null || this.e == null) {
            return;
        }
        float b = zaVar.H2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.I0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.I0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.H2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.I0, 0.33000001311302185d)));
    }

    public final void q0() {
        poa poaVar;
        if (this.I == null || (poaVar = this.simpleActionBar) == null || !(poaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.I.getParent() != this.simpleActionBar) {
            pm.F2(this.I);
            this.simpleActionBar.addView(this.I, g2i.c(56.0f, -1));
        }
        this.I.bringToFront();
        this.I.post(new hyf(this, (byte) 16));
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        za zaVar = this.a;
        pgf[] pgfVarArr = this.C0;
        if (zaVar != null && this.z0 != d1) {
            this.z0 = d1;
            zaVar.I0();
            for (pgf pgfVar : pgfVarArr) {
                if (pgfVar != null) {
                    pgfVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new hyf(this, (byte) 16));
        }
        if (d1) {
            return;
        }
        for (pgf pgfVar2 : pgfVarArr) {
            if (pgfVar2 != null) {
                r1(pgfVar2, z);
            }
        }
        vyf vyfVar = this.w0;
        if (vyfVar != null) {
            vyfVar.post(new hyf(this, (byte) 8));
            this.w0.post(new hyf(this, (byte) 9));
        }
    }

    public final FrameLayout s0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pm.M(16.0f), pm.M(14.0f), pm.M(16.0f), pm.M(14.0f));
        int i = ave.c6;
        rq9 d0 = ave.d0(getThemedColor(i), 2, -1);
        xve M = bwe.M(i);
        wue resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        bwe.j(frameLayout, d0, null, M, resourceProvider);
        bwe.X(textView, ave.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, g2i.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        bwe.s(imageView, ave.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, g2i.e(-2, -2, 21));
        frameLayout.setOnClickListener(new sm3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        u8i.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, g2i.o(-1, -2));
        return frameLayout;
    }

    public final void s1(int i) {
        pgf pgfVar = this.C0[i];
        if (pgfVar != null) {
            za zaVar = this.a;
            int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + this.x0 + (i == 1 ? pm.M(4.0f) : 0);
            za zaVar2 = this.a;
            int paddingBottom = (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + (i == 1 ? pm.M(12.0f) : 0);
            if (pgfVar.getPaddingTop() == paddingTop && pgfVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = pgfVar.canScrollVertically(-1);
            if (i == 1) {
                pgfVar.setPadding(pm.M(9.0f), paddingTop, pm.M(9.0f), paddingBottom);
            } else {
                pgfVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            pgfVar.i3.g1(0, 0);
        }
    }

    public final void t0(ViewGroup viewGroup) {
        float f;
        if (viewGroup != null) {
            float f2 = 0.0f;
            View view = viewGroup;
            while (true) {
                if (view == null) {
                    break;
                }
                if (view != this.a) {
                    f2 += view.getY();
                    view = view.getParent() instanceof View ? (View) view.getParent() : null;
                } else if (viewGroup.getHeight() > 0) {
                    f = Utilities.l(((f2 + viewGroup.getHeight()) - this.a.getPaddingTop()) / viewGroup.getHeight());
                }
            }
            f = 1.0f;
            if (viewGroup.getAlpha() != f) {
                viewGroup.setAlpha(f);
            }
        }
    }

    public final void t1() {
        vyf vyfVar;
        if (this.q0 != null) {
            boolean C0 = C0();
            if (this.y0 != C0 && (vyfVar = this.w0) != null) {
                this.y0 = C0;
                vyfVar.invalidate();
            }
            View view = A0() ? (View) this.w0.getParent() : null;
            boolean z = view != null && (this.u0 > 0.0f || this.v0 != null);
            this.q0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            poa poaVar = this.simpleActionBar;
            int height = poaVar != null ? poaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + pm.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + pm.M(2.0f);
                float M = (pm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.u0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            t0(this.V);
            t0(this.K0);
            t0(this.l0);
            View view3 = this.S0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.S0.getLayoutParams().height = height;
            this.S0.requestLayout();
        }
    }

    public final void u1() {
        o2g o2gVar = this.r0;
        if (o2gVar == null || this.A0 == null || o2gVar.x == 0.0f) {
            return;
        }
        o2gVar.x = 0.0f;
        o2gVar.c.setVisibility(8);
        o2gVar.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v1() {
        za zaVar;
        kgf kgfVar;
        avd d;
        vbb vbbVar;
        h85 e = h85.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (vbbVar = this.f0) != null) {
            vbbVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            h85 e2 = h85.e(this.currentAccount);
            avd d2 = e2.d();
            long j = 0;
            long max = d2 == null ? 0L : Math.max(0L, d2.staked);
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.c1 == null) {
                this.c1 = new SpannableString("G");
                jzf jzfVar = this.e;
                jzfVar.getClass();
                g0g g0gVar = new g0g(jzfVar);
                this.G0 = g0gVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(g0gVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) i0g.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) rf6.M0(2131749175, null));
            mzf mzfVar = this.H0;
            if (mzfVar == null) {
                mzfVar = new mzf();
                mzfVar.a = -9577217;
                this.H0 = mzfVar;
            }
            spannableStringBuilder.setSpan(mzfVar, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            xo xoVar = this.F0;
            if (isEmpty) {
                xoVar.setText(T0(1));
            } else {
                xoVar.setText(s);
            }
            n1(this.I0);
            jzf jzfVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && TLObject.hasFlag(d.flags, 8)) {
                j = Math.max(0L, d.monthly_profit);
            }
            jzfVar2.k(max, j);
        }
        x1();
        if (e1 == this.g0 || (zaVar = this.a) == null || (kgfVar = zaVar.j3) == null) {
            return;
        }
        kgfVar.O(true);
    }

    public final void w1() {
        h85 e;
        avd d;
        hyf hyfVar = this.h0;
        pm.r(hyfVar);
        if (this.e0 == null || (d = (e = h85.e(this.currentAccount)).d()) == null || d.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        fn2 fn2Var = new fn2(R.drawable.mini_gram_16, 0);
        fn2Var.d = false;
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
        spannableStringBuilder.setSpan(new nq4(ave.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int o = e.o();
        this.e0.setText(o > 0 ? rf6.V(null, null, 2131742339, spannableStringBuilder, h85.c(o)) : rf6.V(null, null, 2131742338, spannableStringBuilder));
        if (o > 0) {
            pm.i3(hyfVar, 1000L);
        }
    }

    public final CharSequence x0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        fn2 fn2Var = new fn2(R.drawable.mini_gram_16, 0);
        fn2Var.d = false;
        spannableStringBuilder.setSpan(fn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new nq4(ave.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return rf6.V(null, null, i, spannableStringBuilder);
    }

    public final void x1() {
        long j;
        if (this.W == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        boolean z = false;
        boolean z2 = this.W.isAttachedToWindow() && this.W.isLaidOut();
        gzf gzfVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        gzfVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(F.j)) ? false : true, z2);
        if (TextUtils.isEmpty(F.A())) {
            j = 0;
        } else {
            ArrayList arrayList = F.K;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u75 u75Var = (u75) obj;
                if (!u75Var.e) {
                    long j2 = u75Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.a0.setText(x0(2131742467, j));
        }
        this.W.j(this.Z, z3, z2);
        long j3 = l0b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.c0.setText(x0(2131742505, j3));
        }
        this.W.j(this.b0, z4, z2);
        avd d = h85.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            z = true;
        }
        w1();
        this.W.j(this.d0, z, z2);
    }

    public final pgf y0() {
        if (A0()) {
            tr1 tr1Var = this.A0;
            View currentView = tr1Var == null ? null : tr1Var.getCurrentView();
            if (currentView instanceof pgf) {
                return (pgf) currentView;
            }
        }
        return null;
    }
}
