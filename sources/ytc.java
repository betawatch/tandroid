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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ytc extends pcc implements kp7 {
    public static Typeface Y0;
    public float A0;
    public float B0;
    public qrb C0;
    public float D0;
    public View E;
    public c61 E0;
    public vsb F;
    public c61 F0;
    public boolean G;
    public b G0;
    public q45 H0;
    public boolean I0;
    public View K0;
    public float L0;
    public float M0;
    public ValueAnimator N0;
    public moa P0;
    public y19 Q0;
    public int R0;
    public wsc S;
    public jtc T;
    public FrameLayout U;
    public SpannableString U0;
    public TextView V;
    public boolean V0;
    public FrameLayout W;
    public boolean W0;
    public TextView X;
    public om3 X0;
    public FrameLayout Y;
    public TextView Z;
    public n86 a0;
    public ktc b0;
    public boolean c0;
    public FrameLayout d0;
    public mtc e;
    public FrameLayout e0;
    public ktc f;
    public boolean g0;
    public int h;
    public wlc h0;
    public FrameLayout i0;
    public twc j0;
    public cwc k0;
    public float m0;
    public ntc n;
    public ValueAnimator n0;
    public wsc o0;
    public int p0;
    public boolean q0;
    public int r;
    public boolean r0;
    public boolean s;
    public is1 s0;
    public utc t0;
    public LinearLayout v0;
    public jo w0;
    public jo x0;
    public FrameLayout y;
    public iuc y0;
    public ptc z0;
    public final mpa w = new mpa((Object) this, (byte) 15);
    public final pu3 x = new pu3(this, 3);
    public final Rect H = new Rect();
    public final Matrix I = new Matrix();
    public final Matrix J = new Matrix();
    public final Matrix K = new Matrix();
    public final float[] L = new float[8];
    public final float[] M = new float[8];
    public final float[] N = new float[8];
    public final int[] O = new int[2];
    public final int[] P = new int[2];
    public final int[] Q = new int[2];
    public final int[] R = new int[2];
    public int f0 = 0;
    public String l0 = "";
    public final scc[] u0 = new scc[2];
    public final gsc J0 = new gsc(this, 0);
    public final gsc O0 = new gsc(this, 1);
    public final CharSequence[] S0 = new CharSequence[2];
    public final HashSet T0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [xlc, zsc] */
    public static void I0(Context context, int i, TL_wallet.walletTransaction wallettransaction, mfc mfcVar, kfc kfcVar, byte[] bArr, wl1 wl1Var, wqb wqbVar) {
        TL_wallet.nftItem nftitem;
        pn7[] pn7VarArr;
        View[] viewArr;
        kfc kfcVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                sxa sxaVar = new sxa(context, i, 0L, wqbVar, null);
                sxaVar.d3 = wallettransaction;
                ov7 c = ov7.c(wallettransaction);
                sxaVar.a2.setStatusPill(c != null ? c.e() : null);
                sxaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                sxaVar.show();
                return;
            }
        }
        pn7[] pn7VarArr2 = new pn7[1];
        View[] viewArr2 = new View[1];
        b G = c.C(i).G();
        ArrayList arrayList = new ArrayList(G.c);
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (arrayList.get(i2) == wallettransaction || c.w0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (mfcVar == null && wl1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? zscVar = new zsc(context, wqbVar, arrayList, G, i, rect, viewArr);
            zscVar.setPosition(i2);
            pn7VarArr = pn7VarArr2;
            zscVar.setAdapter(new atc(arrayList, context, wqbVar, rect, i, pn7VarArr2));
            kfcVar2 = kfcVar;
            k0 = zscVar;
        } else {
            pn7VarArr = pn7VarArr2;
            viewArr = viewArr2;
            kfcVar2 = kfcVar;
            k0 = k0(context, i, wallettransaction, mfcVar, kfcVar, bArr, wl1Var, wqbVar, pn7VarArr, false);
        }
        pn7[] pn7VarArr3 = pn7VarArr;
        btc btcVar = new btc(context, k0, wqbVar, k0, viewArr, context);
        pn7VarArr3[0] = btcVar;
        if ((k0 instanceof xlc) && kfcVar2 != null) {
            btcVar.n(new xmc((Object) kfcVar2, (Object) wallettransaction, (byte) 12));
        }
        pn7VarArr3[0].w0(mfcVar != null);
        pn7 pn7Var = pn7VarArr3[0];
        pn7Var.T0 = false;
        pn7Var.show();
    }

    public static void K0(Context context, wqb wqbVar) {
        my0 h = mk9.h(1, wqbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int L = hm.L(16.0f);
        int i = brb.h5;
        Drawable b0 = brb.b0(L, brb.v0(i, wqbVar));
        wrb M = asb.M(i);
        frameLayout.setBackground(b0);
        asb.j(frameLayout, b0, M, null, wqbVar);
        frameLayout.setPadding(hm.L(36.0f), 0, hm.L(36.0f), hm.L(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, dve.c(-2.0f, -1));
        linearLayout.addView(new evc(op7.p2, context, false), dve.t(op7.p2, op7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131742715, null));
        asb.X(textView, brb.j5, wqbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(hm.n1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(nd6.M0(2131742714, null));
        int i2 = brb.z6;
        asb.X(m, i2, wqbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(hm.L(1.0f), 1.0f);
        linearLayout.addView(m, dve.t(-1, -2, 1, 0, 0, 0, 24));
        rtc rtcVar = new rtc(context, wqbVar);
        rtcVar.setPadding(hm.L(0.0f), hm.L(8.0f), hm.L(0.0f), hm.L(8.0f));
        rtcVar.a(R.drawable.wallet_learn_instant, nd6.M0(2131742618, null), nd6.M0(2131742617, null));
        linearLayout.addView(rtcVar, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        rtc rtcVar2 = new rtc(context, wqbVar);
        rtcVar2.setPadding(hm.L(0.0f), hm.L(8.0f), hm.L(0.0f), hm.L(8.0f));
        rtcVar2.a(R.drawable.wallet_learn_fees, nd6.M0(2131742686, null), nd6.M0(2131742685, null));
        linearLayout.addView(rtcVar2, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        rtc rtcVar3 = new rtc(context, wqbVar);
        rtcVar3.setPadding(hm.L(0.0f), hm.L(8.0f), hm.L(0.0f), hm.L(8.0f));
        rtcVar3.a(R.drawable.wallet_learn_verified, nd6.M0(2131742801, null), nd6.M0(2131742800, null));
        linearLayout.addView(rtcVar3, dve.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        c61 i3 = yqb.i(24, wqbVar, context, true);
        i3.setText(nd6.M0(2131742719, null));
        linearLayout.addView(i3, dve.t(-1, 48, 1, 0, 0, 0, 0));
        s1f.b(i3, 0.02f, 1.1f);
        n86 n86Var = new n86(context, null);
        asb.X(n86Var, i2, wqbVar);
        n86Var.setTextSize(1, 13.0f);
        n86Var.setGravity(17);
        n86Var.setText(U0(nd6.M0(2131742605, null), brb.Xc, wqbVar, new xg1(context, (byte) 25)));
        linearLayout.addView(n86Var, dve.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.O = frameLayout;
        my0[] my0VarArr = {h};
        my0VarArr[0].s0(true);
        my0VarArr[0].J();
        i3.setOnClickListener(new g5(my0VarArr, (byte) 9));
        my0VarArr[0].show();
    }

    public static void L0(int i, wqb wqbVar, Context context) {
        c C = c.C(i);
        if (C.M()) {
            String x = C.x();
            if (TextUtils.isEmpty(x)) {
                return;
            }
            M0(context, i, x, true, null, wqbVar);
        }
    }

    public static void M0(Context context, final int i, String str, final boolean z, final bd8 bd8Var, final wqb wqbVar) {
        final my0 my0Var = new my0(1, wqbVar, context, false);
        my0Var.t0(-12207881);
        my0Var.K(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new xtc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, dve.f(-2.0f, -1, 55, hm.L(12.0f), hm.L(30.0f), hm.L(12.0f), hm.L(12.0f) + hm.n));
        wtc wtcVar = new wtc(context, str);
        if (!z) {
            wtcVar.b.setText(nd6.M0(2131746195, null));
        }
        linearLayout.addView(wtcVar, dve.r(op7.K4, op7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(nd6.M0(2131742640, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(hm.L(1.0f), 1.0f);
        linearLayout.addView(textView, dve.t(-1, -2, 1, 24, 0, 24, 20));
        final c61 c61Var = new c61(null, context, true);
        c61Var.setRoundRadius(24);
        c61Var.setColor(-1);
        c61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new do2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131742799, null));
        } else {
            do2 do2Var = new do2(R.drawable.mini_gram_24, 0);
            do2Var.c(hm.L(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(do2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) nd6.M0(2131742616, null));
        }
        c61Var.setText(spannableStringBuilder);
        linearLayout.addView(c61Var, dve.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            c61Var.setVisibility(bd8Var != null ? 0 : 8);
        }
        View k = te4.k(context, R.drawable.ic_close_white);
        k.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
        k.setContentDescription(nd6.M0(2131751974, null));
        s1f.a(k);
        frameLayout.addView(k, dve.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        my0Var.O = frameLayout;
        my0Var.x = true;
        my0Var.v0 = false;
        my0Var.w0 = false;
        my0Var.K(-12207881);
        k.setOnClickListener(new rh(my0Var, (byte) 7));
        wtcVar.f = new wv2(str, b);
        my0Var.show();
        my0Var.y0(-12207881);
        hm.o3(my0Var, -12207881, false, null);
        hm.i3(my0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && my0Var.getWindow() != null) {
            my0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        c61Var.setOnClickListener(new View.OnClickListener() { // from class: hsc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                my0 my0Var2 = my0Var;
                if (!z2) {
                    my0Var2.dismiss();
                    bd8Var.run();
                    return;
                }
                c61 c61Var2 = c61Var;
                if (c61Var2.R) {
                    return;
                }
                c61Var2.setLoading(true);
                ksc kscVar = new ksc(c61Var2, my0Var2, wqbVar, (byte) 0);
                int i2 = i;
                c C = c.C(i2);
                C.A0(new qsc(i2, (Object) kscVar, (Object) C, (byte) 0));
            }
        });
    }

    public static SpannableStringBuilder U0(String str, int i, wqb wqbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new hh1(i, wqbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void c1(scc sccVar, boolean z) {
        boolean canScrollVertically = sccVar.canScrollVertically(-1);
        sccVar.g3.O(z);
        sccVar.c0();
        if (canScrollVertically) {
            return;
        }
        sccVar.f3.g1(0, 0);
    }

    public static Uri h1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (w0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static String i1(Uri uri) {
        if (!w0(uri.getHost())) {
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

    /* JADX WARN: Removed duplicated region for block: B:110:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0549  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout k0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, mfc mfcVar, kfc kfcVar, byte[] bArr, wl1 wl1Var, wqb wqbVar, pn7[] pn7VarArr, boolean z) {
        String x;
        String str;
        ctc ctcVar;
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        float f;
        int i2;
        ImageView imageView3;
        hmb hmbVar;
        SpannableString[] spannableStringArr;
        LinearLayout linearLayout;
        final String[] strArr;
        TextView[] textViewArr;
        boolean[] zArr;
        TL_wallet.walletTransaction wallettransaction2;
        dtc dtcVar;
        int i3;
        ftc ftcVar;
        final pn7[] pn7VarArr2;
        char c;
        Object w;
        int i4;
        final FrameLayout frameLayout;
        float f2;
        final wqb wqbVar2 = wqbVar;
        boolean z2 = mfcVar != null;
        final LinearLayout j = mk9.j(context, 1);
        FrameLayout frameLayout2 = new FrameLayout(context);
        j.addView(frameLayout2, dve.o(-1, 56));
        int i5 = brb.G6;
        brb.v0(i5, wqbVar2);
        int i6 = brb.i6;
        int v0 = brb.v0(i6, wqbVar2);
        ImageView imageView4 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView4, i5, wqbVar2, mode);
        hg0 f0 = brb.f0(v0, 1, -1);
        wrb M = asb.M(i6);
        imageView4.setBackground(f0);
        asb.j(imageView4, f0, null, M, wqbVar2);
        imageView4.setContentDescription(nd6.M0(2131751974, null));
        frameLayout2.addView(imageView4, dve.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView5 = new ImageView(context);
        imageView5.setScaleType(scaleType);
        imageView5.setImageResource(R.drawable.ic_ab_other);
        asb.s(imageView5, i5, wqbVar2, mode);
        hg0 f02 = brb.f0(v0, 1, -1);
        wrb M2 = asb.M(i6);
        imageView5.setBackground(f02);
        asb.j(imageView5, f02, null, M2, wqbVar2);
        imageView5.setContentDescription(nd6.M0(2131754834, null));
        imageView5.setVisibility(mfcVar != null ? 8 : 0);
        frameLayout2.addView(imageView5, dve.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, dve.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        View evcVar = new evc(op7.E1, context, z);
        evcVar.setTag(evc.class);
        linearLayout2.addView(evcVar, dve.t(op7.E1, op7.E1, 1, 0, 0, 0, -8));
        ctc ctcVar2 = new ctc(context);
        ctcVar2.setSingleLine(true);
        ctcVar2.setGravity(17);
        ctcVar2.setIncludeFontPadding(false);
        ctcVar2.setTextSize(1, 40.0f);
        ctcVar2.setTypeface(hm.o());
        linearLayout2.addView(ctcVar2, dve.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i7 = brb.z6;
        asb.X(textView2, i7, wqbVar2);
        linearLayout2.addView(textView2, dve.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.setBackground(brb.L(hm.L(76.0f), -7956054, -9534569));
            ImageView imageView6 = new ImageView(context);
            imageView6.setImageResource(R.drawable.wallet_transaction_key);
            imageView6.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout3.addView(imageView6, dve.e(44, 44, 17));
            linearLayout2.addView(frameLayout3, dve.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(nd6.M0(2131742699, null));
            te4.w(textView3, i5, wqbVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, dve.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            df0 df0Var = new df0(context);
            df0Var.setRoundRadius(hm.L(12.0f));
            df0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            asb.x(df0Var, mutate, i7, wqbVar2, mode);
            ep5 c2 = wm2.c(nftitem, false);
            if (c2 != null) {
                df0Var.n(c2, "120_120", mutate, nftitem);
            } else {
                df0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(df0Var, dve.r(op7.E1, op7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? nd6.M0(2131742795, null) : nftitem.name);
            te4.w(textView4, i5, wqbVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, dve.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (mfcVar != null) {
                    float f3 = 15.0f;
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            osa osaVar = new osa(wqbVar2, context, false);
                            osaVar.r = false;
                            osaVar.setTextSize(1, 15.0f);
                            asb.X(osaVar, i5, wqbVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i8 = 0;
                            while (true) {
                                f2 = f3;
                                if (i8 >= 25) {
                                    break;
                                }
                                sb.append("a");
                                i8++;
                                f3 = f2;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            spb spbVar = new spb();
                            spbVar.a |= 256;
                            spannableString.setSpan(new tpb(spbVar, 0), 0, spannableString.length(), 33);
                            osaVar.setText(spannableString);
                            s57 s57Var = new s57(0, false, false, null);
                            s57Var.x = false;
                            s57Var.w = Integer.valueOf(brb.v0(brb.am, wqbVar2));
                            osaVar.setBackground(s57Var);
                            osaVar.setPadding(hm.L(19.0f), hm.L(6.0f), hm.L(f2), hm.L(11.0f));
                            linearLayout2.addView(osaVar, dve.t(-2, -2, 1, 32, 15, 32, 0));
                            s1f.a(osaVar);
                            i2 = 1;
                            textView = textView2;
                            ctcVar = ctcVar2;
                            imageView = imageView4;
                            imageView2 = imageView5;
                            osaVar.setOnClickListener(new t73(new boolean[]{false}, pn7VarArr, wqbVar2, osaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            hmb hmbVar2 = new hmb(context, wqbVar2);
                            j.addView(hmbVar2, dve.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (mfcVar != null) {
                                FrameLayout frameLayout4 = new FrameLayout(context);
                                int L = hm.L(22.0f);
                                int L2 = hm.L(22.0f);
                                int i9 = brb.a7;
                                ShapeDrawable c0 = brb.c0(L, L2, brb.v0(i9, wqbVar2));
                                wrb M3 = asb.M(i9);
                                frameLayout4.setBackground(c0);
                                asb.j(frameLayout4, c0, M3, null, wqbVar2);
                                final xmc xmcVar = new xmc((Object) textViewArr2, (Object) spannableStringArr2, (byte) 13);
                                final Runnable[] runnableArr = new Runnable[1];
                                ImageView imageView7 = imageView;
                                final d94 d94Var = new d94(runnableArr, textViewArr2, i, wqbVar2, wallettransaction, strArr2, zArr2, bArr);
                                hmbVar = hmbVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                dtc dtcVar2 = new dtc(context, wqbVar2);
                                dtcVar2.setHint(nd6.M0(2131742658, null));
                                dtcVar2.setText(strArr2[0]);
                                dtcVar2.setPadding(hm.L(16.0f), hm.L(f), hm.L(64.0f), hm.L(12.0f));
                                int i10 = brb.G6;
                                asb.X(dtcVar2, i10, wqbVar2);
                                wrb K = asb.K(0.65f, i10);
                                spannableStringArr = spannableStringArr2;
                                asb.n(dtcVar2, 1, K.a, -1, 2, K.d, wqbVar);
                                dtcVar2.setMaxLines(4);
                                frameLayout4.addView(dtcVar2, dve.d(-1, -2.0f, op7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                dtcVar2.addTextChangedListener(new etc(strArr2, xmcVar, runnableArr, d94Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    frameLayout = frameLayout4;
                                    wqbVar2 = wqbVar;
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    linearLayout = j;
                                    dtcVar = dtcVar2;
                                    imageView3 = imageView7;
                                } else {
                                    FrameLayout frameLayout5 = new FrameLayout(context);
                                    s1f.a(frameLayout5);
                                    final ImageView imageView8 = new ImageView(context);
                                    frameLayout5.addView(imageView8, dve.c(-1.0f, -1));
                                    imageView8.setScaleType(ImageView.ScaleType.CENTER);
                                    asb.s(imageView8, zArr2[0] ? brb.Fi : brb.z6, wqbVar, PorterDuff.Mode.SRC_IN);
                                    imageView8.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = brb.i6;
                                    strArr = strArr2;
                                    hg0 f03 = brb.f0(brb.v0(i11, wqbVar), 1, -1);
                                    wrb M4 = asb.M(i11);
                                    imageView8.setBackground(f03);
                                    asb.j(imageView8, f03, null, M4, wqbVar);
                                    final ei5[] ei5VarArr = new ei5[1];
                                    frameLayout = frameLayout4;
                                    wqbVar2 = wqbVar;
                                    dtcVar = dtcVar2;
                                    imageView3 = imageView7;
                                    zArr = zArr2;
                                    linearLayout = j;
                                    frameLayout5.setOnClickListener(new View.OnClickListener() { // from class: psc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new s91(imageView8, new AtomicBoolean(), zArr3, wqbVar2, (byte) 1));
                                            duration.setInterpolator(r53.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            ei5[] ei5VarArr2 = ei5VarArr;
                                            ei5 ei5Var = ei5VarArr2[0];
                                            if (ei5Var != null) {
                                                ei5Var.f(true);
                                                ei5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout6 = (FrameLayout) linearLayout3.getParent();
                                                ei5 ei5Var2 = new ei5(context, 3);
                                                ei5VarArr2[0] = ei5Var2;
                                                ei5Var2.s();
                                                ei5Var2.setPadding(hm.L(10.0f), 0, hm.L(10.0f), 0);
                                                ei5Var2.u(nd6.M0(zArr3[0] ? 2131742646 : 2131742641, null));
                                                ei5Var2.setTranslationY(-(hm.L(44.0f) + (linearLayout3.getHeight() - frameLayout.getBottom())));
                                                ei5Var2.p(1.0f, -hm.L(26.0f));
                                                ei5Var2.r(20.0f);
                                                ei5Var2.t(hm.L(12.0f), hm.L(4.0f), brb.p1(0.25f, -16777216));
                                                frameLayout6.addView(ei5Var2, dve.e(-1, op7.d3, 87));
                                                ei5Var2.w();
                                                ei5Var2.r0 = new uh(ei5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            xmcVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            d94 d94Var2 = d94Var;
                                            hm.r(d94Var2);
                                            hm.d3(d94Var2, 1000L);
                                        }
                                    });
                                    frameLayout.addView(frameLayout5, dve.e(44, 44, 85));
                                }
                                linearLayout.addView(frameLayout, dve.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                            } else {
                                imageView3 = imageView;
                                hmbVar = hmbVar2;
                                spannableStringArr = spannableStringArr2;
                                linearLayout = j;
                                strArr = strArr2;
                                textViewArr = textViewArr2;
                                zArr = zArr2;
                                wallettransaction2 = wallettransaction;
                                dtcVar = null;
                            }
                            c61 i12 = yqb.i(24, wqbVar2, context, true);
                            i12.setText(nd6.M0(2131747526, null));
                            linearLayout.addView(i12, dve.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            vh5 vh5Var = new vh5(linearLayout, ctcVar, wqbVar2, i, textView, pn7VarArr, hmbVar, mfcVar, context, textViewArr, spannableStringArr);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new xmc((Object) vh5Var, (Object) wallettransactionArr, (byte) 14));
                            vh5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                ftcVar = null;
                            } else {
                                i3 = i;
                                ftc ftcVar2 = new ftc(i3, wallettransactionArr, vh5Var);
                                if (wallettransaction2.preview) {
                                    c C = c.C(i3);
                                    String str2 = wallettransaction2.id;
                                    e88 e88Var = new e88((Object) wallettransaction2, (Object) vh5Var, (Object) wallettransactionArr, (byte) 12);
                                    HashMap hashMap = C.N;
                                    b bVar = C.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i13 = 0;
                                        while (i13 < size) {
                                            Object obj = arrayList.get(i13);
                                            i13++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                e88Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        e88Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TL_wallet.getTransactionsByIDs gettransactionsbyids = new TL_wallet.getTransactionsByIDs();
                                        gettransactionsbyids.id.add(str2);
                                        ConnectionsManager.getInstance(C.a).sendRequestTyped(gettransactionsbyids, new lc((byte) 0), new p((Object) C, (Object) e88Var, (Object) str2, (byte) 15));
                                    }
                                }
                                ftcVar = ftcVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new gtc(vh5Var, wallettransactionArr, ftcVar, i3, kfcVar, pn7VarArr, strArr3, zArr3));
                            if (mfcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                if (nftitem2 != null) {
                                    w = TextUtils.isEmpty(nftitem2.name) ? nd6.M0(2131742795, null) : wallettransaction2.nft.name;
                                    i4 = 1;
                                    c = 0;
                                } else {
                                    long abs = Math.abs(wallettransaction2.amount);
                                    c = 0;
                                    w = c.w(abs, false);
                                    i4 = 1;
                                }
                                Object[] objArr = new Object[i4];
                                objArr[c] = w;
                                i12.setText(nd6.V(null, null, 2131742620, objArr));
                                pn7VarArr2 = pn7VarArr;
                                i12.setOnClickListener(new t75(i12, dtcVar, mfcVar, strArr3, zArr3, pn7VarArr2, wqbVar, (byte) 2));
                            } else {
                                pn7VarArr2 = pn7VarArr;
                                if (wl1Var != null) {
                                    i12.setText(nd6.M0(2131742659, null));
                                    i12.setOnClickListener(new jmb((Object) wl1Var, (Object) pn7VarArr2, (byte) 17));
                                } else {
                                    final byte b = 0;
                                    i12.setOnClickListener(new View.OnClickListener() { // from class: osc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            pn7[] pn7VarArr3 = pn7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    pn7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    pn7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView3.setOnClickListener(new View.OnClickListener() { // from class: osc
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    pn7[] pn7VarArr3 = pn7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            pn7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            pn7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView9 = imageView2;
                            imageView9.setOnClickListener(new bf(pn7VarArr2, wqbVar, imageView9, i, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        osa osaVar2 = new osa(context);
                        osaVar2.setTextSize(1, 15.0f);
                        asb.X(osaVar2, i5, wqbVar2);
                        f = 11.0f;
                        osaVar2.setText(uw3.m(wallettransaction.comment, osaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        osaVar2.setTextIsSelectable(true);
                        s57 s57Var2 = new s57(0, false, false, null);
                        s57Var2.x = false;
                        s57Var2.w = Integer.valueOf(brb.v0(brb.am, wqbVar2));
                        osaVar2.setBackground(s57Var2);
                        osaVar2.setPadding(hm.L(19.0f), hm.L(9.0f), hm.L(15.0f), hm.L(8.0f));
                        linearLayout2.addView(osaVar2, dve.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    ctcVar = ctcVar2;
                    textView = textView2;
                    imageView = imageView4;
                    imageView2 = imageView5;
                } else {
                    ctcVar = ctcVar2;
                    textView = textView2;
                    imageView = imageView4;
                    imageView2 = imageView5;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                hmb hmbVar22 = new hmb(context, wqbVar2);
                j.addView(hmbVar22, dve.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (mfcVar != null) {
                }
                c61 i122 = yqb.i(24, wqbVar2, context, true);
                i122.setText(nd6.M0(2131747526, null));
                linearLayout.addView(i122, dve.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                vh5 vh5Var2 = new vh5(linearLayout, ctcVar, wqbVar2, i, textView, pn7VarArr, hmbVar, mfcVar, context, textViewArr, spannableStringArr);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new xmc((Object) vh5Var2, (Object) wallettransactionArr2, (byte) 14));
                vh5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new gtc(vh5Var2, wallettransactionArr2, ftcVar, i3, kfcVar, pn7VarArr, strArr32, zArr32));
                if (mfcVar != null) {
                }
                final byte b22 = 1;
                imageView3.setOnClickListener(new View.OnClickListener() { // from class: osc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        pn7[] pn7VarArr3 = pn7VarArr2;
                        switch (b222) {
                            case 0:
                                pn7VarArr3[0].dismiss();
                                break;
                            default:
                                pn7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView92 = imageView2;
                imageView92.setOnClickListener(new bf(pn7VarArr2, wqbVar, imageView92, i, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            x = walletTransactionPeer.address;
        } else {
            x = c.C(i).x();
        }
        str = x;
        if (mfcVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        hmb hmbVar222 = new hmb(context, wqbVar2);
        j.addView(hmbVar222, dve.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (mfcVar != null) {
        }
        c61 i1222 = yqb.i(24, wqbVar2, context, true);
        i1222.setText(nd6.M0(2131747526, null));
        linearLayout.addView(i1222, dve.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        vh5 vh5Var22 = new vh5(linearLayout, ctcVar, wqbVar2, i, textView, pn7VarArr, hmbVar, mfcVar, context, textViewArr, spannableStringArr);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new xmc((Object) vh5Var22, (Object) wallettransactionArr22, (byte) 14));
        vh5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new gtc(vh5Var22, wallettransactionArr22, ftcVar, i3, kfcVar, pn7VarArr, strArr322, zArr322));
        if (mfcVar != null) {
        }
        final byte b222 = 1;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: osc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                pn7[] pn7VarArr3 = pn7VarArr2;
                switch (b2222) {
                    case 0:
                        pn7VarArr3[0].dismiss();
                        break;
                    default:
                        pn7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView922 = imageView2;
        imageView922.setOnClickListener(new bf(pn7VarArr2, wqbVar, imageView922, i, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static String n0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence o0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return nd6.M0(2131742572, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (true) {
            char c = '\n';
            if (i >= str.length()) {
                spannableStringBuilder.setSpan(new r1((Object) str, runnable, (byte) c), 0, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
            if (i > 0 && i % 4 == 0) {
                spannableStringBuilder.append(i % 16 != 0 ? ' ' : '\n');
                spannableStringBuilder.length();
            }
            spannableStringBuilder.append(str.charAt(i));
            if (i % 4 == 3) {
                spannableStringBuilder.length();
            }
            i++;
        }
    }

    public static SpannableStringBuilder p0(int i, long j, wqb wqbVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        do2 do2Var = new do2(R.drawable.wallet_gram_small, 2);
        do2Var.d = false;
        do2Var.c(hm.L(16.0f));
        spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence q = c.C(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new kp4(brb.z6, wqbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface s0(Context context) {
        Typeface typeface = Y0;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface n1 = hm.n1("fonts/rmono.ttf");
            Y0 = n1;
            return n1;
        }
        gl.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        Y0 = build;
        return build;
    }

    public static boolean w0(String str) {
        if (str != null) {
            return "t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str);
        }
        return false;
    }

    public static boolean x0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && w0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && i1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        L0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void B0() {
        L0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void C0() {
        c C = c.C(this.currentAccount);
        c61 c61Var = this.F0;
        if (c61Var.R) {
            return;
        }
        c61Var.setLoading(true);
        boolean z = false;
        C.A0(new db1((Object) C, (Object) new xt9(this, C, (byte) 21), z, z, (byte) 3));
    }

    public final void D0(String str, c cVar, bw5 bw5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        a8Var.setText(currencyrate.currency);
        a8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        a8Var.b.setPadding(0, 0, hm.L(equals ? 42.0f : 0.0f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new ey4(cVar, currencyrate, bw5Var, (byte) 27));
        linearLayout.addView(a8Var, dve.o(op7.d3, -2));
    }

    public final void E0(LinearLayout linearLayout, c cVar, bw5 bw5Var) {
        TL_wallet.currencyRate currencyrate;
        ytc ytcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                xl4 xl4Var = new xl4(getParentActivity(), getResourceProvider());
                xl4Var.setIsSingleCell(true);
                xl4Var.setViewType(31);
                linearLayout2.addView(xl4Var, dve.o(op7.d3, -2));
            }
            return;
        }
        z53 z53Var = cVar2.h;
        z53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = z53Var.f();
        TL_wallet.currencyRate currencyrate2 = null;
        if (f2 == null || (arrayList = f2.rates) == null) {
            currencyrate = null;
        } else {
            int size = arrayList.size();
            currencyrate = null;
            int i2 = 0;
            while (i2 < size) {
                TL_wallet.currencyRate currencyrate3 = arrayList.get(i2);
                i2++;
                TL_wallet.currencyRate currencyrate4 = currencyrate3;
                if (currencyrate4 != null) {
                    if (TextUtils.equals(currencyrate4.currency, "USD")) {
                        currencyrate2 = currencyrate4;
                    } else if (TextUtils.equals(currencyrate4.currency, "EUR")) {
                        currencyrate = currencyrate4;
                    }
                }
            }
        }
        if (currencyrate2 == null) {
            currencyrate2 = z53.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(z53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    z53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            z53.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
            z53.a(linkedHashSet, ye7.t1(z53Var.a).m4.Z.f);
            z53.c(linkedHashSet, nd6.D0().y);
            z53.c(linkedHashSet, nd6.D0().z);
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<TL_wallet.currencyRate> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            TL_wallet.currencyRate currencyrate5 = arrayList3.get(i3);
                            i3++;
                            TL_wallet.currencyRate currencyrate6 = currencyrate5;
                            if (currencyrate6 != null && TextUtils.equals(currencyrate6.currency, str)) {
                                arrayList2.add(currencyrate6);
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
            TL_wallet.currencyRate currencyrate7 = (TL_wallet.currencyRate) arrayList2.get(i4);
            if (currencyrate7 != null && hashSet.add(currencyrate7.currency)) {
                D0(g, cVar2, bw5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            ytcVar = this;
        } else {
            ytcVar = this;
            linearLayout2.addView(new j8(getParentActivity(), ytcVar.resourceProvider), dve.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                ytcVar.D0(g, cVar, bw5Var, linearLayout2, currencyrate8);
            }
            i5++;
            ytcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void F0(String str) {
        Uri h1 = h1(str);
        String i1 = i1(h1);
        if (i1 != null) {
            int i = this.currentAccount;
            ye7.t1(i).b2().a(i1, null, new jr0(i, (Object) new jsc(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new c86((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(h1)) {
                return;
            }
            hm.c3(new gsc(this, (byte) 9));
        }
    }

    public final void G0() {
        b bVar;
        scc sccVar = this.u0[0];
        if (sccVar == null || !sccVar.H || (bVar = this.G0) == null || bVar.k || bVar.h || sccVar.f3.M0() < sccVar.g3.E.size() - 3) {
            return;
        }
        this.G0.h();
    }

    public final CharSequence H0(int i) {
        jo joVar;
        float f;
        CharSequence[] charSequenceArr = this.S0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                joVar = this.w0;
                f = 100.0f;
            } else {
                joVar = this.x0;
                f = 50.0f;
            }
            xc6 xc6Var = new xc6(hm.L(f), joVar);
            xc6Var.a(brb.p1(0.45f, -1), brb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(xc6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void J0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            sxa sxaVar = new sxa(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            sxaVar.a3 = nftitem;
            if (this.k0 != null) {
                sxaVar.b3 = new htc(this, tL_starGiftUnique, nftitem);
                sxaVar.c3 = new itc(this, nftitem);
            }
            sxaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(sxaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        wqb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i = brb.a7;
            int v0 = brb.v0(i, resourceProvider);
            int i2 = brb.G6;
            brb.v0(i2, resourceProvider);
            xsc xscVar = new xsc(1, resourceProvider, parentActivity, false);
            xscVar.b0 = i;
            xscVar.t0(v0);
            xscVar.K(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(hm.L(12.0f), hm.L(28.0f), hm.L(12.0f), hm.L(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            df0 df0Var = new df0(parentActivity);
            df0Var.setRoundRadius(hm.L(12.0f));
            df0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i3 = brb.z6;
            asb.x(df0Var, mutate, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
            ep5 c = wm2.c(nftitem, false);
            if (c != null) {
                df0Var.n(c, "120_120", mutate, nftitem);
            } else {
                df0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(df0Var, dve.r(op7.E1, op7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? nd6.M0(2131742795, null) : nftitem.name);
            te4.w(textView, i2, resourceProvider, 1, 17.0f);
            int i4 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, dve.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            asb.X(textView2, i3, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, dve.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, dve.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i5 = 0;
            while (i5 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i4);
                int L = hm.L(16.0f);
                int i6 = brb.d6;
                int v02 = brb.v0(i6, resourceProvider);
                int i7 = brb.i6;
                int v03 = brb.v0(i7, resourceProvider);
                hg0 i0 = brb.i0(L, L, L, L, v02, v03, v03);
                wrb M = asb.M(i6);
                wrb M2 = asb.M(i7);
                linearLayout3.setBackground(i0);
                asb.j(linearLayout3, i0, M, M2, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = nd6.M0(i5 == 0 ? 2131742580 : 2131742622, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i5 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i8 = brb.G6;
                asb.s(imageView, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, dve.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                te4.w(textView3, i8, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, dve.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, dve.m(1.0f, 0, -1, i5 == 0 ? 0 : 4, i5 == 0 ? 4 : 0, 0));
                i5++;
                i4 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                hmb hmbVar = new hmb(parentActivity, resourceProvider);
                int L2 = hm.L(10.0f);
                int i9 = brb.d6;
                ShapeDrawable b0 = brb.b0(L2, brb.v0(i9, resourceProvider));
                wrb M3 = asb.M(i9);
                hmbVar.setBackground(b0);
                asb.j(hmbVar, b0, M3, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i10);
                    i10++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    hmbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(hmbVar, dve.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            c61 c61Var = new c61(resourceProvider, parentActivity, true);
            c61Var.setRoundRadius(24);
            c61Var.setText(nd6.M0(2131742681, null));
            linearLayout.addView(c61Var, dve.o(-1, 48));
            xscVar.O = scrollView;
            xscVar.T0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new jmb((Object) xscVar, (Object) nftitem, (byte) 16));
            linearLayout2.getChildAt(1).setOnClickListener(new ama(parentActivity, (byte) 27));
            c61Var.setOnClickListener(new ama(xscVar, (byte) 28));
            xscVar.show();
            xscVar.K(v0);
            hm.o3(xscVar, v0, false, null);
        }
    }

    public final void N0() {
        if (getParentActivity() == null || this.Q0 != null || this.P0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.Q0 = y19.k(this, this.P0, new sb((byte) 14), new jsc(this, (byte) 3), new gsc(this, (byte) 7));
        }
    }

    public final void O0(boolean z) {
        this.g0 = z;
        if (!z) {
            this.f0 = 0;
        }
        if (this.s0 == null || this.i0 == null) {
            return;
        }
        if (!z) {
            this.j0.b(false);
            this.s0.setPosition(0);
        }
        f1();
        ValueAnimator valueAnimator = this.n0;
        if (valueAnimator != null) {
            this.n0 = null;
            valueAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        boolean z2 = this.o0.isAttachedToWindow() && this.o0.isLaidOut();
        if (z) {
            this.s0.m(false);
        }
        if (!z2 || this.m0 == f) {
            P0(f);
            this.s0.m(false);
        } else {
            this.i0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.m0, f);
            this.n0 = ofFloat;
            ofFloat.setDuration(250L);
            this.n0.setInterpolator(r53.h);
            this.n0.addUpdateListener(new isc(this, (byte) 0));
            this.n0.addListener(new t7(this, f, (byte) 8));
            this.n0.start();
        }
        if (this.a == null || this.r0 == Q0()) {
            return;
        }
        b1(false);
    }

    public final void P0(float f) {
        this.m0 = f;
        this.i0.setAlpha(f);
        e1();
        int round = Math.round(hm.L(46.0f) * f);
        if (this.p0 != round) {
            this.p0 = round;
            d1(0);
            d1(1);
        }
    }

    public final boolean Q0() {
        b bVar;
        if (this.g0 || (bVar = this.G0) == null || !bVar.c.isEmpty()) {
            return false;
        }
        b bVar2 = this.G0;
        return !bVar2.k && bVar2.h;
    }

    public final void R0(long j) {
        if (this.a != null) {
            twc twcVar = this.j0;
            if (twcVar != null) {
                twcVar.a();
            }
            if (this.M0 <= 0.0f && u0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.E0();
                if (top < 0) {
                    this.a.y0(0, top, r53.h);
                    return;
                }
                return;
            }
            this.a.E0();
            i0(true);
            gsc gscVar = this.O0;
            hm.r(gscVar);
            if (j > 0) {
                hm.d3(gscVar, j + 260);
            }
        }
    }

    public final void S0() {
        this.I0 = false;
        twc twcVar = this.j0;
        if (twcVar != null) {
            twcVar.b(false);
        }
        this.f0 = 0;
        is1 is1Var = this.s0;
        if (is1Var != null) {
            is1Var.setPosition(0);
        }
    }

    public final void T0() {
        this.s = false;
        wa waVar = this.a;
        if (waVar != null) {
            waVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        mtc mtcVar = this.e;
        if (mtcVar != null) {
            mtcVar.setAdditionalTilt(0.0f);
        }
    }

    public final void V0() {
        c C = c.C(this.currentAccount);
        g1();
        this.F0.setEnabled(C.M() && C.e());
        if (!C.M()) {
            this.w0.setText(H0(0));
            this.x0.setText(H0(1));
            return;
        }
        long z = C.z();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.U0 == null) {
            this.U0 = new SpannableString("G");
            mtc mtcVar = this.e;
            mtcVar.getClass();
            iuc iucVar = new iuc(mtcVar);
            this.y0 = iucVar;
            SpannableString spannableString = this.U0;
            spannableString.setSpan(iucVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.U0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) kuc.e(z));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) nd6.M0(2131749255, null));
        ptc ptcVar = this.z0;
        if (ptcVar == null) {
            ptcVar = new ptc();
            ptcVar.a = -9577217;
            this.z0 = ptcVar;
        }
        spannableStringBuilder.setSpan(ptcVar, length, spannableStringBuilder.length(), 33);
        this.w0.setText(spannableStringBuilder);
        CharSequence q = c.C(this.currentAccount).q(z, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        jo joVar = this.x0;
        if (isEmpty) {
            joVar.setText(H0(1));
        } else {
            joVar.setText(q);
        }
        Y0(this.A0);
        q45 q45Var = this.H0;
        if (q45Var != null && !q45Var.h && !q45Var.i && q45Var.m == null) {
            q45Var.e();
        }
        String x = C.x();
        if (TextUtils.isEmpty(x)) {
            return;
        }
        this.e.setCardNumber(n0(x.toUpperCase()));
    }

    public final void W0() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        mtc mtcVar = this.e;
        vsb vsbVar = this.F;
        Matrix matrix = this.I;
        if (mtcVar.g(vsbVar, matrix)) {
            float width = rect.width();
            float height = rect.height();
            int i = 0;
            while (true) {
                fArr = this.L;
                fArr2 = this.M;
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
            vsb vsbVar2 = this.F;
            int[] iArr = this.P;
            vsbVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.A0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float v = bq1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float R1 = hm.R1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.A0);
                float[] fArr3 = this.N;
                fArr3[i5] = R1;
                int i6 = i5 + 1;
                fArr3[i6] = hm.R1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.A0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            mtc mtcVar2 = this.e;
            Matrix matrix4 = mtcVar2.c;
            Matrix matrix5 = mtcVar2.e;
            Matrix matrix6 = mtcVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!mtcVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    mtcVar2.n = true;
                    mtcVar2.O.invalidate();
                }
            }
            float R12 = hm.R1(1.0f, 1.0952381f, this.A0);
            this.x0.setPivotX(0.0f);
            this.x0.setPivotY(0.0f);
            this.x0.setScaleX(R12);
            this.x0.setScaleY(R12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void X0() {
        vsb vsbVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.v0 == null || this.E == null || (vsbVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        vsbVar.bringToFront();
        View m = this.a.f3.m(this.h);
        float i = m == null ? this.a.f3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.B0 = i;
        float f2 = this.M0;
        boolean z = f2 > 0.0f || this.L0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.L0) * i;
        }
        this.A0 = i;
        a1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + hm.L(24.0f)) * this.A0 : 0.0f;
        float R1 = hm.R1(1.0f, 0.8f, this.A0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(R1);
        this.e.setScaleY(R1);
        this.e.setAlpha(1.0f - Utilities.l(hm.x1(i, 0.75f, 1.0f)));
        this.e.setVisibility((z || (m != null && i < 1.0f && m.getBottom() > this.a.getPaddingTop() && m.getTop() < this.a.getHeight() - this.a.getPaddingBottom())) ? 0 : 4);
        int[] iArr = this.R;
        int[] iArr2 = this.Q;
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
            boolean z2 = this.M0 == 0.0f ? r16 : false;
            float f3 = this.L0;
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
            float L = (hm.L(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                L = ow6.d(0.9f - f4, this.e.getHeight(), 2.0f, L);
            }
            float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
            if (!z2) {
                f3 = Math.min(1.0f, f3 * 2.0f);
            }
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                float l = Utilities.l(1.0f - ((L - y) / (this.e.getHeight() * 0.5f)));
                if (l >= 1.0f) {
                    hm.r(this.O0);
                    ValueAnimator valueAnimator = this.N0;
                    if (valueAnimator != null) {
                        this.N0 = null;
                        valueAnimator.cancel();
                    }
                    this.L0 = 0.0f;
                    this.M0 = 0.0f;
                    X0();
                    return;
                }
                width = hm.R1(width, width2, l);
                L = hm.R1(L, y, l);
                f4 = hm.R1(f4, 1.0f, l);
                f3 = hm.R1(f3, 1.0f, l);
            }
            this.e.setPivotX(r1.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(f4);
            this.e.setScaleY(f4);
            this.e.setTranslationX(width);
            this.e.setTranslationY(L);
            this.e.setAlpha(f3);
        }
        boolean z3 = i > 0.0f ? r16 : false;
        if (this.G != z3 && (linearLayout = this.v0) != null) {
            Rect rect = this.H;
            if (z3) {
                if (linearLayout.getWidth() != 0 && this.v0.getHeight() != 0) {
                    rect.set(this.v0.getLeft(), this.v0.getTop(), this.v0.getRight(), this.v0.getBottom());
                }
            }
            this.e.setOnFrontContentPresented(null);
            hm.B2(this.v0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.v0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.v0.layout(0, 0, rect.width(), rect.height());
                W0();
            } else {
                mtc mtcVar = this.e;
                mtcVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = mtcVar.N;
                hm.B2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                huc hucVar = mtcVar.P;
                hucVar.setScaleX(1.0f);
                hucVar.setScaleY(1.0f);
                mtcVar.F.addView(linearLayout2, mtcVar.Q);
                this.v0.layout(rect.left, rect.top, rect.right, rect.bottom);
                this.e.getClass();
                W0();
            }
            this.F.invalidate();
        }
        Y0(i);
        if (this.G) {
            W0();
        }
        float f5 = 1.0f - i;
        this.simpleActionBar.setTitlesAlpha(f5);
        if (this.simpleActionBar.getTitleTextView() != null) {
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-hm.L(8.0f)));
        }
    }

    public final void Y0(float f) {
        int themedColor = getThemedColor(brb.G6);
        this.w0.setTextColor(hm.b2(f, -1, themedColor));
        jo joVar = this.x0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = co2.f(fArr[8], rvc.p(-7868417, 0, fArr), rvc.p(-7868417, 3, fArr));
        }
        joVar.setTextColor(hm.b2(f, i, co2.p(themedColor, op7.Y1)));
        iuc iucVar = this.y0;
        if (iucVar != null) {
            iucVar.y = hm.b2(f, -1, getThemedColor(brb.Fi));
        }
        ptc ptcVar = this.z0;
        if (ptcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = co2.f(fArr2[8], rvc.p(-9577217, 0, fArr2), rvc.p(-9577217, 3, fArr2));
            }
            ptcVar.a = co2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.w0.invalidate();
    }

    @Override // pcc
    public final void Z(ArrayList arrayList, ncc nccVar) {
        c C = c.C(this.currentAccount);
        g1();
        arrayList.add(ebc.m(this.S));
        this.h = arrayList.size();
        ktc ktcVar = this.f;
        ebc ebcVar = new ebc(-4);
        ebcVar.c = ktcVar;
        ebcVar.A = -1;
        ebcVar.e = true;
        arrayList.add(ebcVar);
        arrayList.add(ebc.m(this.C0));
        boolean Q0 = Q0();
        this.r0 = Q0;
        if (Q0) {
            String M0 = nd6.M0(2131742618, null);
            String M02 = nd6.M0(2131742617, null);
            int i = qtc.b;
            ebc K = ebc.K(qtc.class);
            K.k = R.drawable.wallet_learn_instant;
            K.m = M0;
            K.n = M02;
            arrayList.add(K);
            String M03 = nd6.M0(2131742686, null);
            String M04 = nd6.M0(2131742685, null);
            ebc K2 = ebc.K(qtc.class);
            K2.k = R.drawable.wallet_learn_fees;
            K2.m = M03;
            K2.n = M04;
            arrayList.add(K2);
            String M05 = nd6.M0(2131742801, null);
            String M06 = nd6.M0(2131742800, null);
            ebc K3 = ebc.K(qtc.class);
            K3.k = R.drawable.wallet_learn_verified;
            K3.m = M05;
            K3.n = M06;
            arrayList.add(K3);
            arrayList.add(ebc.m(this.b0));
        } else if (this.o0 != null) {
            if (this.V0 && !this.W0 && C.z() > 500000000) {
                arrayList.add(ebc.k(this.d0));
            }
            wsc wscVar = this.o0;
            ebc ebcVar2 = new ebc(-3);
            ebcVar2.c = wscVar;
            ebcVar2.A = 0;
            ebcVar2.z = 1;
            arrayList.add(ebcVar2);
        }
        n86 n86Var = this.a0;
        if (n86Var != null) {
            this.c0 = false;
            n86Var.animate().cancel();
            this.a0.setAlpha(0.0f);
            this.a0.setVisibility(4);
        }
    }

    public final void Z0(float[] fArr) {
        float f;
        if (this.E0 == null || this.F0 == null) {
            return;
        }
        float f2 = rvc.j(getThemedColor(brb.a7))[0];
        boolean z = f2 < 0.6f;
        int themedColor = getThemedColor(brb.Fi);
        float f3 = 0.0f;
        if (fArr != null && fArr.length >= 18) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                int i2 = i << 2;
                float f4 = fArr[i2 + 10];
                iArr[i] = f4 < 0.0f ? themedColor : rvc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
            }
            themedColor = co2.f(fArr[8], iArr[0], iArr[1]);
        }
        if (z) {
            f3 = f2 + 0.25f;
            f = 1.0f;
        } else {
            f = f2 - 0.2f;
        }
        float[] j = rvc.j(themedColor);
        float f5 = j[0];
        if (f5 < f3 || f5 > f) {
            themedColor = (themedColor & (-16777216)) | (rvc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
        }
        if (themedColor != this.R0) {
            this.R0 = themedColor;
            int themedColor2 = co2.h(themedColor) <= 0.550000011920929d ? getThemedColor(brb.Ji) : -16777216;
            c61[] c61VarArr = {this.E0, this.F0};
            for (int i3 = 0; i3 < 2; i3++) {
                c61 c61Var = c61VarArr[i3];
                c61Var.setColor(themedColor);
                c61Var.setTextColor(themedColor2);
            }
        }
    }

    @Override // pcc
    public final CharSequence a0() {
        return nd6.M0(2131742602, null);
    }

    public final void a1() {
        wa waVar = this.a;
        if (waVar == null || this.e == null) {
            return;
        }
        float b = waVar.E2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.A0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.A0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.A0, 0.33000001311302185d)));
    }

    @Override // pcc
    public final void b0(ebc ebcVar, View view) {
        q45 q45Var;
        Object obj = ebcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            J0((TL_wallet.nftItem) obj);
            return;
        }
        if (ebcVar.d == -10001 && (q45Var = this.H0) != null) {
            q45Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            I0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) ebcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void b1(boolean z) {
        boolean Q0 = Q0();
        wa waVar = this.a;
        scc[] sccVarArr = this.u0;
        if (waVar != null && this.r0 != Q0) {
            this.r0 = Q0;
            waVar.E0();
            for (scc sccVar : sccVarArr) {
                if (sccVar != null) {
                    sccVar.E0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new gsc(this, (byte) 6));
        }
        if (Q0) {
            return;
        }
        for (scc sccVar2 : sccVarArr) {
            if (sccVar2 != null) {
                c1(sccVar2, z);
            }
        }
        wsc wscVar = this.o0;
        if (wscVar != null) {
            wscVar.post(new gsc(this, (byte) 2));
            this.o0.post(new gsc(this, (byte) 3));
        }
    }

    @Override // pcc
    public final boolean c0(ebc ebcVar, View view) {
        cwc cwcVar;
        if (!(view instanceof qvc) || (cwcVar = this.k0) == null) {
            return false;
        }
        cwcVar.T((qvc) view);
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        cwc cwcVar = this.k0;
        return (cwcVar == null || !cwcVar.q0) && super.canBeginSlide();
    }

    @Override // pcc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.n0;
        if (valueAnimator != null) {
            this.n0 = null;
            valueAnimator.cancel();
        }
        T0();
        utc utcVar = this.t0;
        if (utcVar != null) {
            utcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.o0 = null;
        this.s0 = null;
        scc[] sccVarArr = this.u0;
        final byte b = 0;
        sccVarArr[0] = null;
        byte b2 = 1;
        sccVarArr[1] = null;
        q45 q45Var = this.H0;
        boolean z = (q45Var == null || q45Var.a.isEmpty()) ? false : true;
        this.g0 = z;
        if (!z) {
            this.f0 = 0;
        } else if (this.I0) {
            this.f0 = 1;
        }
        cwc cwcVar = this.k0;
        if (cwcVar != null) {
            cwcVar.p();
        }
        this.k0 = null;
        View createView = super.createView(context);
        re6 re6Var = new re6(this, context);
        re6Var.addView(createView, dve.c(-1.0f, -1));
        this.fragmentView = re6Var;
        asb.h(brb.a7, getResourceProvider(), re6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        loa v = this.simpleActionBar.v();
        final byte b3 = 2;
        moa a = v.a(2, R.drawable.scan_qr);
        this.P0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: esc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                ytc ytcVar = this.b;
                switch (b4) {
                    case 0:
                        ytcVar.N0();
                        break;
                    case 1:
                        ytcVar.presentFragment(new rac(6, null));
                        break;
                    case 2:
                        ytcVar.A0();
                        break;
                    case 3:
                        ytcVar.B0();
                        break;
                    default:
                        ytcVar.C0();
                        break;
                }
            }
        });
        moa a2 = v.a(1, R.drawable.ic_ab_other);
        byte b4 = 26;
        a2.setOnClickListener(new ey4(this, context, a2, b4));
        wsc wscVar = new wsc(this, context, b2);
        this.S = wscVar;
        wscVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(4.0f));
        jtc jtcVar = new jtc(this, context);
        this.T = jtcVar;
        jtcVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new gsc(this, (byte) 8));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(nd6.M0(2131742561, null));
        this.U = l0(this.V, new gsc(this, (byte) 10));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new gsc(this, (byte) 11));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new gsc(this, (byte) 12));
        this.S.addView(this.T, dve.c(-2.0f, -1));
        n86 n86Var = new n86(context, null);
        this.a0 = n86Var;
        this.c0 = false;
        n86Var.setAlpha(0.0f);
        n86 n86Var2 = this.a0;
        int i = brb.z6;
        asb.X(n86Var2, i, this.resourceProvider);
        this.a0.setTextSize(1, 13.0f);
        this.a0.setGravity(17);
        this.a0.setText(U0(nd6.M0(2131742605, null), brb.Xc, this.resourceProvider, new xg1(context, b4)));
        final byte b5 = 4;
        this.a0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.a0, dve.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        ktc ktcVar = new ktc(this, context, b);
        this.b0 = ktcVar;
        ktcVar.setImportantForAccessibility(2);
        this.d0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e0 = frameLayout;
        int i2 = brb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = brb.i6;
        hg0 Z = brb.Z(themedColor, brb.v(themedColor2, getThemedColor(i3)), 16, 16);
        wrb M = asb.M(i2);
        wrb p = asb.p(i2, i3);
        wqb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        asb.j(frameLayout, Z, M, p, resourceProvider);
        this.d0.addView(this.e0, dve.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float N = hm.N(10.0f);
        byte b6 = 6;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{N, N, N, N, N, N, N, N}, null, null));
        shapeDrawable.setShaderFactory(new ltc());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.e0.addView(imageView, dve.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView4 = new TextView(context);
        asb.X(textView4, brb.q7, this.resourceProvider);
        ht2.r(16.0f, 1, 2131742643, textView4, null);
        this.e0.addView(textView4, dve.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b7 = 1;
        this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: esc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b7;
                ytc ytcVar = this.b;
                switch (b42) {
                    case 0:
                        ytcVar.N0();
                        break;
                    case 1:
                        ytcVar.presentFragment(new rac(6, null));
                        break;
                    case 2:
                        ytcVar.A0();
                        break;
                    case 3:
                        ytcVar.B0();
                        break;
                    default:
                        ytcVar.C0();
                        break;
                }
            }
        });
        s1f.b(this.e0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, dve.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, dve.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        vsb vsbVar = new vsb(this, context);
        this.F = vsbVar;
        vsbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        mtc mtcVar = new mtc(this, context);
        this.e = mtcVar;
        mtcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: esc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                ytc ytcVar = this.b;
                switch (b42) {
                    case 0:
                        ytcVar.N0();
                        break;
                    case 1:
                        ytcVar.presentFragment(new rac(6, null));
                        break;
                    case 2:
                        ytcVar.A0();
                        break;
                    case 3:
                        ytcVar.B0();
                        break;
                    default:
                        ytcVar.C0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        ktc ktcVar2 = new ktc(this, context, (byte) 1);
        this.f = ktcVar2;
        ktcVar2.setImportantForAccessibility(2);
        ntc ntcVar = new ntc(this, context);
        this.n = ntcVar;
        ntcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, dve.c(-2.0f, -1));
        re6Var.addView(this.n, dve.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.v0 = this.e.getBalanceLayout();
        this.w0 = this.e.getBalanceView();
        this.x0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(nec.r(getUserConfig().f()).toUpperCase());
        this.D0 = 0.0f;
        qrb qrbVar = new qrb((byte) 24, context, this);
        this.C0 = qrbVar;
        qrbVar.setOrientation(0);
        this.C0.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(12.0f));
        c61 c61Var = new c61(this.resourceProvider, context, true);
        c61Var.setRoundRadius(24);
        this.E0 = c61Var;
        c61Var.setText(nd6.M0(2131742823, null));
        this.C0.addView(this.E0, dve.m(1.0f, 0, 48, 0, 4, 0));
        final byte b8 = 3;
        this.E0.setOnClickListener(new View.OnClickListener(this) { // from class: esc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b8;
                ytc ytcVar = this.b;
                switch (b42) {
                    case 0:
                        ytcVar.N0();
                        break;
                    case 1:
                        ytcVar.presentFragment(new rac(6, null));
                        break;
                    case 2:
                        ytcVar.A0();
                        break;
                    case 3:
                        ytcVar.B0();
                        break;
                    default:
                        ytcVar.C0();
                        break;
                }
            }
        });
        c61 c61Var2 = new c61(this.resourceProvider, context, true);
        c61Var2.setRoundRadius(24);
        this.F0 = c61Var2;
        c61Var2.setText(nd6.M0(2131742621, null));
        this.F0.setEnabled(c.C(this.currentAccount).e());
        this.F0.setOnClickListener(new View.OnClickListener(this) { // from class: esc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                ytc ytcVar = this.b;
                switch (b42) {
                    case 0:
                        ytcVar.N0();
                        break;
                    case 1:
                        ytcVar.presentFragment(new rac(6, null));
                        break;
                    case 2:
                        ytcVar.A0();
                        break;
                    case 3:
                        ytcVar.B0();
                        break;
                    default:
                        ytcVar.C0();
                        break;
                }
            }
        });
        this.C0.addView(this.F0, dve.m(1.0f, 0, 48, 4, 0, 0));
        Z0(this.e.getStickerStyle());
        this.G0 = c.C(this.currentAccount).G();
        this.a.setDescendantFocusability(131072);
        cwc cwcVar2 = new cwc(this, this.e, new ufb(this, re6Var, b6), null);
        this.k0 = cwcVar2;
        re6Var.addView(cwcVar2, dve.c(-1.0f, -1));
        this.l0 = "";
        this.o0 = new wsc(this, context, b);
        is1 is1Var = new is1(this, context, this.resourceProvider, (byte) 10);
        this.s0 = is1Var;
        is1Var.setAllowDisallowInterceptTouch(false);
        this.s0.setAdapter(new bo0((byte) 11, context, this));
        this.glassEngine.c(this.s0);
        wlc l = this.s0.l(-2, true);
        this.h0 = l;
        l.h(i, brb.G6, i, i3, i2);
        fh0 baseSimpleGlass = getBaseSimpleGlass();
        om0 l2 = swd.l(this.resourceProvider);
        wlc wlcVar = this.h0;
        jm0 c = baseSimpleGlass.c.c(wlcVar, null, false);
        c.q(l2);
        c.s(hm.L(20.0f));
        wlcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.i0 = frameLayout3;
        frameLayout3.setTranslationZ(hm.L(20.0f));
        this.i0.setClipChildren(false);
        this.i0.setClipToPadding(false);
        twc twcVar = new twc(context, this.h0, this.resourceProvider, new jsc(this, b), new jsc(this, (byte) 1), new jsc(this, b3));
        this.j0 = twcVar;
        twcVar.setClipChildren(false);
        twc twcVar2 = this.j0;
        jm0 c2 = baseSimpleGlass.c.c(twcVar2, null, false);
        c2.q(l2);
        c2.s(hm.L(20.0f));
        twcVar2.y = c2;
        twcVar2.invalidate();
        this.i0.addView(this.j0, dve.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.s0.setPosition(this.f0);
        f1();
        this.o0.addView(this.s0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.i0;
        cwc cwcVar3 = this.k0;
        viewGroup.addView(frameLayout4, cwcVar3 != null ? viewGroup.indexOfChild(cwcVar3) : viewGroup.getChildCount(), dve.e(-1, 40, 48));
        O0(this.g0);
        q45 q45Var2 = this.H0;
        if (q45Var2 != null) {
            this.k0.a0(q45Var2);
        }
        this.a.j(new c7b(this, (byte) 10));
        ncc nccVar = this.a.g3;
        nccVar.r = false;
        nccVar.O(false);
        utc utcVar2 = new utc(this);
        this.t0 = utcVar2;
        utcVar2.b(this.a);
        V0();
        this.G0.h();
        this.simpleActionBar.post(new gsc(this, (byte) 5));
        this.a.post(new gsc(this, b6));
        return this.fragmentView;
    }

    public final void d1(int i) {
        scc sccVar = this.u0[i];
        if (sccVar != null) {
            wa waVar = this.a;
            int paddingTop = (waVar != null ? waVar.getPaddingTop() : 0) + this.p0 + (i == 1 ? hm.L(4.0f) : 0);
            wa waVar2 = this.a;
            int paddingBottom = (waVar2 != null ? waVar2.getPaddingBottom() : 0) + (i == 1 ? hm.L(12.0f) : 0);
            if (sccVar.getPaddingTop() == paddingTop && sccVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = sccVar.canScrollVertically(-1);
            if (i == 1) {
                sccVar.setPadding(hm.L(9.0f), paddingTop, hm.L(9.0f), paddingBottom);
            } else {
                sccVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            sccVar.f3.g1(0, 0);
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        ncc nccVar;
        if (i2 == this.currentAccount) {
            if (i == op7.d4 && this.w0 != null) {
                V0();
                Iterator it = this.T0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == op7.z3) {
                g1();
                return;
            }
            byte b = 0;
            if (i == op7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.V0 = true;
                        this.W0 = ((TL_account.Password) obj).has_password;
                        wa waVar2 = this.a;
                        if (waVar2 == null || (nccVar = waVar2.g3) == null) {
                            return;
                        }
                        nccVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new lc(b), new jbb(this, (byte) 10));
                return;
            }
            if (i != op7.e4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.G0;
            if (obj2 != bVar || (waVar = this.a) == null || waVar.g3 == null) {
                return;
            }
            if (bVar.b.isEmpty()) {
                b bVar2 = this.G0;
                if (!bVar2.h) {
                    bVar2.h();
                }
            }
            b1(true);
        }
    }

    public final void e1() {
        wsc wscVar;
        if (this.i0 != null) {
            boolean v0 = v0();
            if (this.q0 != v0 && (wscVar = this.o0) != null) {
                this.q0 = v0;
                wscVar.invalidate();
            }
            View view = t0() ? (View) this.o0.getParent() : null;
            boolean z = view != null && (this.m0 > 0.0f || this.n0 != null);
            this.i0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            eoa eoaVar = this.simpleActionBar;
            int height = eoaVar != null ? eoaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + hm.L(2.0f);
                this.i0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + hm.L(2.0f);
                float L = (hm.L(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.m0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (L * f)));
            }
            m0(this.S);
            m0(this.C0);
            m0(this.d0);
            View view3 = this.K0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.K0.getLayoutParams().height = height;
            this.K0.requestLayout();
        }
    }

    public final void f1() {
        twc twcVar = this.j0;
        if (twcVar == null || this.s0 == null || twcVar.x == 0.0f) {
            return;
        }
        twcVar.x = 0.0f;
        twcVar.c.setVisibility(8);
        twcVar.invalidate();
    }

    public final void g1() {
        if (this.T == null) {
            return;
        }
        c C = c.C(this.currentAccount);
        boolean z = this.T.isAttachedToWindow() && this.T.isLaidOut();
        jtc jtcVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = C.i;
        jtcVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(C.j)) ? false : true, z);
        long j = 0;
        if (!TextUtils.isEmpty(C.x())) {
            ArrayList arrayList = C.J;
            int size = arrayList.size();
            int i = 0;
            long j2 = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u45 u45Var = (u45) obj;
                if (!u45Var.e) {
                    long j3 = u45Var.c;
                    if (j3 >= 0) {
                        j2 += j3;
                    }
                }
            }
            j = j2;
        }
        boolean z2 = j > 500000000;
        if (z2) {
            this.X.setText(q0(2131742680, j));
        }
        this.T.j(this.W, z2, z);
        long j4 = e0b.v(this.currentAccount, true).m().amount;
        boolean z3 = j4 > 500000000;
        if (z3) {
            this.Z.setText(q0(2131742718, j4));
        }
        this.T.j(this.Y, z3, z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(boolean z) {
        hm.r(this.O0);
        float f = z ? 1.0f : 0.0f;
        if (this.M0 == f) {
            return;
        }
        this.M0 = f;
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        X0();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.L0, f);
        this.N0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.N0.setInterpolator(z ? new r53(0.05d, 0.7d, 0.1d, 1.0d) : new r53(0.4d, 0.0d, 0.2d, 1.0d));
        this.N0.addUpdateListener(new isc(this, (byte) 1));
        this.N0.addListener(new ocb(this, (byte) 27));
        this.N0.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        eoa eoaVar;
        if (this.F == null || (eoaVar = this.simpleActionBar) == null || !(eoaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            hm.B2(this.F);
            this.simpleActionBar.addView(this.F, dve.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new gsc(this, (byte) 6));
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hm.L(16.0f), hm.L(14.0f), hm.L(16.0f), hm.L(14.0f));
        int i = brb.i6;
        hg0 f0 = brb.f0(getThemedColor(i), 2, -1);
        wrb M = asb.M(i);
        wqb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        asb.j(frameLayout, f0, null, M, resourceProvider);
        asb.X(textView, brb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, dve.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        asb.s(imageView, brb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, dve.e(-2, -2, 21));
        frameLayout.setOnClickListener(new lm3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        s1f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, dve.o(-1, -2));
        return frameLayout;
    }

    public final void m0(ViewGroup viewGroup) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        y19 y19Var = this.Q0;
        if (y19Var != null) {
            if (z) {
                y19Var.e();
            }
            return false;
        }
        twc twcVar = this.j0;
        if (twcVar == null || !twcVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            twcVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        utc utcVar = this.t0;
        if (utcVar != null) {
            utcVar.c();
        }
        wa waVar = this.a;
        if (waVar != null) {
            waVar.E0();
        }
        scc r0 = r0();
        if (r0 != null) {
            r0.E0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (auc.k0.compareAndSet(false, true)) {
            auc.l0.postRunnable(new xg1(context, (byte) 27));
        }
        getNotificationCenter().b(this, op7.d4);
        getNotificationCenter().b(this, op7.z3);
        getNotificationCenter().b(this, op7.e4);
        getNotificationCenter().b(this, op7.q0);
        c C = c.C(this.currentAccount);
        q45 A = C.A();
        this.H0 = A;
        gsc gscVar = this.J0;
        ArrayList arrayList = A.d;
        if (!arrayList.contains(gscVar)) {
            arrayList.add(gscVar);
        }
        om3 om3Var = this.X0;
        if (om3Var != null) {
            om3Var.run();
        }
        int i = C.F;
        C.F = i + 1;
        HashSet hashSet = C.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            C.a0();
        }
        this.X0 = new om3((Object) C, i, (byte) 12);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new lc(b), new jbb(this, (byte) 10));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        y19 y19Var = this.Q0;
        if (y19Var != null) {
            y19Var.g();
            hm.B2(this.Q0);
            this.Q0 = null;
        }
        hm.r(this.O0);
        ValueAnimator valueAnimator = this.N0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        cwc cwcVar = this.k0;
        if (cwcVar != null) {
            cwcVar.p();
        }
        mtc mtcVar = this.e;
        if (mtcVar != null) {
            mtcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.n0;
        if (valueAnimator2 != null) {
            this.n0 = null;
            valueAnimator2.cancel();
        }
        q45 q45Var = this.H0;
        if (q45Var != null) {
            q45Var.d.remove(this.J0);
        }
        T0();
        utc utcVar = this.t0;
        if (utcVar != null) {
            utcVar.b(null);
        }
        getNotificationCenter().n(this, op7.d4);
        getNotificationCenter().n(this, op7.z3);
        getNotificationCenter().n(this, op7.e4);
        getNotificationCenter().n(this, op7.q0);
        hm.B2(this.F);
        b bVar = this.G0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        om3 om3Var = this.X0;
        if (om3Var != null) {
            om3Var.run();
            this.X0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.o0 != null) {
            d1(0);
            d1(1);
            this.o0.requestLayout();
        }
        n86 n86Var = this.a0;
        if (n86Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) n86Var.getLayoutParams();
            layoutParams.bottomMargin = hm.L(24.0f) + i4;
            this.a0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        y19 y19Var = this.Q0;
        if (y19Var != null) {
            y19Var.g();
            hm.B2(this.Q0);
            this.Q0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            N0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = hm.S2(nd6.M0(2131746198, null));
        alertDialog$Builder.j(nd6.M0(2131746995, null), new fsc(this));
        alertDialog$Builder.g(nd6.M0(2131751705, null), null);
        int i2 = brb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, brb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.post(new gsc(this, (byte) 5));
        }
        c.C(this.currentAccount).J();
        if (this.H0 != null && c.C(this.currentAccount).M()) {
            this.H0.d();
        }
        V0();
        if (this.a != null) {
            b1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.w0 != null && this.x0 != null && this.e != null) {
                Y0(this.A0);
            }
            mtc mtcVar = this.e;
            if (mtcVar != null && this.E0 != null && this.F0 != null) {
                Z0(mtcVar.getStickerStyle());
            }
            n86 n86Var = this.a0;
            if (n86Var != null) {
                n86Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            jtc jtcVar = this.T;
            if (jtcVar != null) {
                jtcVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null && eoaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.K0 = view2;
            view2.setOutlineProvider(null);
            this.K0.setTranslationZ(hm.L(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.i0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.i0));
            }
            frameLayout.addView(this.K0, indexOfChild, dve.e(-1, 0, 48));
            this.K0.setBackground(getBaseSimpleGlass().a(this.K0));
            this.simpleActionBar.setBackground(null);
        }
        eoa eoaVar2 = this.simpleActionBar;
        if (eoaVar2 != null) {
            eoaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(hm.L(20.0f));
        }
        getBaseSimpleGlass().o = new ms0(this, (byte) 12);
    }

    public final CharSequence q0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        do2 do2Var = new do2(R.drawable.mini_gram_16, 0);
        do2Var.d = false;
        spannableStringBuilder.setSpan(do2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new kp4(brb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return nd6.V(null, null, i, spannableStringBuilder);
    }

    public final scc r0() {
        if (t0()) {
            is1 is1Var = this.s0;
            View currentView = is1Var == null ? null : is1Var.getCurrentView();
            if (currentView instanceof scc) {
                return (scc) currentView;
            }
        }
        return null;
    }

    public final boolean t0() {
        wsc wscVar;
        if (this.r0 || (wscVar = this.o0) == null || !wscVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.o0.getParent();
        wa waVar = this.a;
        return parent == waVar.f3.m(waVar.g3.E.size() - 1);
    }

    public final boolean u0() {
        View m;
        wa waVar = this.a;
        return waVar != null && (m = waVar.f3.m(this.h)) != null && this.B0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean v0() {
        wsc wscVar = this.o0;
        return wscVar != null && this.a != null && (wscVar.getParent() instanceof View) && ((View) this.o0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y0(Context context, moa moaVar, View view) {
        c C = c.C(this.currentAccount);
        final bw5 J = bw5.J(this, view);
        J.b0(0.0f, -hm.L(48.0f));
        final byte b = 0;
        J.s = (short) 0;
        J.W(5);
        bw5 K = J.K();
        K.b(R.drawable.ic_ab_back, nd6.M0(2131742811, null), new vo1(J, b), false);
        K.j();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        gwa gwaVar = new gwa((Object) this, (Object) linearLayout, (Object) C, (Object) J, (byte) 29);
        K.q(scrollView, dve.o(-1, op7.U5));
        J.b(R.drawable.wallet_globe, nd6.M0(2131742767, null), new c9c(gwaVar, J, K, (byte) 17), false);
        a8 z = J.z();
        z53 z53Var = C.h;
        String i = z53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            z.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131748501, null));
            spannableStringBuilder.setSpan(new xc6(hm.L(75.0f), z.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        z.setSubtext(str);
        final msc mscVar = new msc(C, new boolean[]{z53Var.f() != null}, z, gwaVar, (byte) 0);
        this.T0.add(mscVar);
        gwaVar.run();
        J.b(R.drawable.wallet_lock, nd6.M0(2131747352, null), new Runnable(this) { // from class: nsc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                bw5 bw5Var = J;
                ytc ytcVar = this.b;
                ytcVar.getClass();
                switch (b3) {
                    case 0:
                        bw5Var.u();
                        ytcVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        bw5Var.u();
                        ytcVar.presentFragment(new mwc());
                        break;
                    case 2:
                        bw5Var.u();
                        ytcVar.presentFragment(new byc());
                        break;
                    default:
                        bw5Var.u();
                        ytc.K0(ytcVar.getParentActivity(), ytcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        J.b(R.drawable.wallet_key, nd6.M0(2131742698, null), new Runnable(this) { // from class: nsc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                bw5 bw5Var = J;
                ytc ytcVar = this.b;
                ytcVar.getClass();
                switch (b3) {
                    case 0:
                        bw5Var.u();
                        ytcVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        bw5Var.u();
                        ytcVar.presentFragment(new mwc());
                        break;
                    case 2:
                        bw5Var.u();
                        ytcVar.presentFragment(new byc());
                        break;
                    default:
                        bw5Var.u();
                        ytc.K0(ytcVar.getParentActivity(), ytcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        J.k(R.drawable.wallet_apps, nd6.M0(2131742775, null), new Runnable(this) { // from class: nsc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                bw5 bw5Var = J;
                ytc ytcVar = this.b;
                ytcVar.getClass();
                switch (b32) {
                    case 0:
                        bw5Var.u();
                        ytcVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        bw5Var.u();
                        ytcVar.presentFragment(new mwc());
                        break;
                    case 2:
                        bw5Var.u();
                        ytcVar.presentFragment(new byc());
                        break;
                    default:
                        bw5Var.u();
                        ytc.K0(ytcVar.getParentActivity(), ytcVar.getResourceProvider());
                        break;
                }
            }
        }, !C.g.d.isEmpty());
        J.j();
        final byte b4 = 3;
        J.b(R.drawable.wallet_help, nd6.M0(2131742559, null), new Runnable(this) { // from class: nsc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                bw5 bw5Var = J;
                ytc ytcVar = this.b;
                ytcVar.getClass();
                switch (b32) {
                    case 0:
                        bw5Var.u();
                        ytcVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        bw5Var.u();
                        ytcVar.presentFragment(new mwc());
                        break;
                    case 2:
                        bw5Var.u();
                        ytcVar.presentFragment(new byc());
                        break;
                    default:
                        bw5Var.u();
                        ytc.K0(ytcVar.getParentActivity(), ytcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        ooa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(hm.L(20.0f));
            ViewGroup viewGroup = J.A;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                eoa eoaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                ooa menuOverlay = eoaVar.getMenuOverlay();
                if (menuOverlay != null && moaVar.getParent() == eoaVar.d) {
                    menuOverlay.e(eoaVar, moaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    J.p = new by0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: lsc
                        public final /* synthetic */ ytc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            msc mscVar2 = mscVar;
                            ytc ytcVar = this.b;
                            switch (b5) {
                                case 0:
                                    ytcVar.T0.remove(mscVar2);
                                    break;
                                default:
                                    ytcVar.T0.remove(mscVar2);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        J.p = new Runnable(this) { // from class: lsc
            public final /* synthetic */ ytc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                msc mscVar2 = mscVar;
                ytc ytcVar = this.b;
                switch (b5) {
                    case 0:
                        ytcVar.T0.remove(mscVar2);
                        break;
                    default:
                        ytcVar.T0.remove(mscVar2);
                        break;
                }
            }
        };
        J.a0();
    }

    public final void z0() {
        m11.u(getParentActivity(), c.C(this.currentAccount).j);
    }
}
