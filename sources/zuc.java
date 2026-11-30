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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class zuc extends ldc implements hq7 {
    public static Typeface d1;
    public LinearLayout A0;
    public in B0;
    public in C0;
    public jvc D0;
    public View E;
    public quc E0;
    public qtb F;
    public float F0;
    public boolean G;
    public float G0;
    public lsb H0;
    public float I0;
    public d51 J0;
    public d51 K0;
    public b L0;
    public p45 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public wtc S;
    public ValueAnimator S0;
    public kuc T;
    public FrameLayout U;
    public kpa U0;
    public TextView V;
    public x29 V0;
    public FrameLayout W;
    public int W0;
    public TextView X;
    public FrameLayout Y;
    public TextView Z;
    public SpannableString Z0;
    public FrameLayout a0;
    public boolean a1;
    public TextView b0;
    public boolean b1;
    public bzc c0;
    public tl3 c1;
    public boolean d0;
    public nuc e;
    public luc f;
    public v86 f0;
    public luc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public tmc m0;
    public ouc n;
    public FrameLayout n0;
    public sxc o0;
    public dxc p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public wtc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public kr1 x0;
    public FrameLayout y;
    public vuc y0;
    public final mqa w = new mqa((Object) this, (byte) 15);
    public final ut3 x = new ut3(this, 3);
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
    public final gtc e0 = new gtc(this, 5);
    public int k0 = 0;
    public String q0 = "";
    public final odc[] z0 = new odc[2];
    public final gtc O0 = new gtc(this, 6);
    public final gtc T0 = new gtc(this, 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [umc, ztc] */
    public static void K0(Context context, int i, TL_wallet.walletTransaction wallettransaction, igc igcVar, ggc ggcVar, byte[] bArr, yk1 yk1Var, trb trbVar) {
        TL_wallet.nftItem nftitem;
        wn7[] wn7VarArr;
        View[] viewArr;
        ggc ggcVar2;
        LinearLayout j0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                sya syaVar = new sya(context, i, 0L, trbVar, null);
                syaVar.d3 = wallettransaction;
                mw7 c = mw7.c(wallettransaction);
                syaVar.a2.setStatusPill(c != null ? c.e() : null);
                syaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                syaVar.show();
                return;
            }
        }
        wn7[] wn7VarArr2 = new wn7[1];
        View[] viewArr2 = new View[1];
        b H = c.D(i).H();
        ArrayList arrayList = new ArrayList(H.c);
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (arrayList.get(i2) == wallettransaction || c.z0(wallettransaction, (TL_wallet.walletTransaction) arrayList.get(i2))) {
                break;
            } else {
                i2++;
            }
        }
        if (igcVar == null && yk1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? ztcVar = new ztc(context, trbVar, arrayList, H, i, rect, viewArr);
            ztcVar.setPosition(i2);
            wn7VarArr = wn7VarArr2;
            ztcVar.setAdapter(new auc(arrayList, context, trbVar, rect, i, wn7VarArr2));
            ggcVar2 = ggcVar;
            j0 = ztcVar;
        } else {
            wn7VarArr = wn7VarArr2;
            viewArr = viewArr2;
            ggcVar2 = ggcVar;
            j0 = j0(context, i, wallettransaction, igcVar, ggcVar, bArr, yk1Var, trbVar, wn7VarArr, false);
        }
        wn7[] wn7VarArr3 = wn7VarArr;
        buc bucVar = new buc(context, j0, trbVar, j0, viewArr, context);
        wn7VarArr3[0] = bucVar;
        if ((j0 instanceof umc) && ggcVar2 != null) {
            bucVar.n(new nnc(ggcVar2, wallettransaction, (byte) 15));
        }
        wn7VarArr3[0].w0(igcVar != null);
        wn7 wn7Var = wn7VarArr3[0];
        wn7Var.T0 = false;
        wn7Var.show();
    }

    public static void M0(Context context, trb trbVar) {
        nx0 h = jl9.h(1, trbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = hl.M(16.0f);
        int i = xrb.h5;
        Drawable b0 = xrb.b0(M, xrb.v0(i, trbVar));
        rsb M2 = vsb.M(i);
        frameLayout.setBackground(b0);
        vsb.j(frameLayout, b0, M2, null, trbVar);
        frameLayout.setPadding(hl.M(36.0f), 0, hl.M(36.0f), hl.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, rwe.c(-2.0f, -1));
        linearLayout.addView(new ewc(lq7.p2, context, false), rwe.t(lq7.p2, lq7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131742739, null));
        vsb.X(textView, xrb.j5, trbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(hl.o1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(xd6.M0(2131742738, null));
        int i2 = xrb.z6;
        vsb.X(m, i2, trbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(hl.M(1.0f), 1.0f);
        linearLayout.addView(m, rwe.t(-1, -2, 1, 0, 0, 0, 24));
        suc sucVar = new suc(context, trbVar);
        sucVar.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
        sucVar.a(R.drawable.wallet_learn_instant, xd6.M0(2131742642, null), xd6.M0(2131742641, null));
        linearLayout.addView(sucVar, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        suc sucVar2 = new suc(context, trbVar);
        sucVar2.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
        sucVar2.a(R.drawable.wallet_learn_fees, xd6.M0(2131742710, null), xd6.M0(2131742709, null));
        linearLayout.addView(sucVar2, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        suc sucVar3 = new suc(context, trbVar);
        sucVar3.setPadding(hl.M(0.0f), hl.M(8.0f), hl.M(0.0f), hl.M(8.0f));
        sucVar3.a(R.drawable.wallet_learn_verified, xd6.M0(2131742825, null), xd6.M0(2131742824, null));
        linearLayout.addView(sucVar3, rwe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        d51 i3 = irb.i(24, trbVar, context, true);
        i3.setText(xd6.M0(2131742743, null));
        linearLayout.addView(i3, rwe.t(-1, 48, 1, 0, 0, 0, 0));
        c3f.b(i3, 0.02f, 1.1f);
        v86 v86Var = new v86(context, null);
        vsb.X(v86Var, i2, trbVar);
        v86Var.setTextSize(1, 13.0f);
        v86Var.setGravity(17);
        v86Var.setText(X0(xd6.M0(2131742570, null), xrb.Xc, trbVar, new zf1(context, (byte) 26)));
        linearLayout.addView(v86Var, rwe.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.O = frameLayout;
        nx0[] nx0VarArr = {h};
        nx0VarArr[0].s0(true);
        nx0VarArr[0].J();
        i3.setOnClickListener(new g5(nx0VarArr, (byte) 9));
        nx0VarArr[0].show();
    }

    public static void N0(int i, trb trbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            O0(context, i, y, true, null, trbVar);
        }
    }

    public static void O0(Context context, final int i, String str, final boolean z, final h98 h98Var, final trb trbVar) {
        final nx0 nx0Var = new nx0(1, trbVar, context, false);
        nx0Var.t0(-12207881);
        nx0Var.K(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new yuc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, rwe.f(-2.0f, -1, 55, hl.M(12.0f), hl.M(30.0f), hl.M(12.0f), hl.M(12.0f) + hl.n));
        xuc xucVar = new xuc(context, str);
        if (!z) {
            xucVar.b.setText(xd6.M0(2131746219, null));
        }
        linearLayout.addView(xucVar, rwe.r(lq7.K4, lq7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131742664, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(hl.M(1.0f), 1.0f);
        linearLayout.addView(textView, rwe.t(-1, -2, 1, 24, 0, 24, 20));
        final d51 d51Var = new d51(null, context, true);
        d51Var.setRoundRadius(24);
        d51Var.setColor(-1);
        d51Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new gn2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) xd6.M0(2131742823, null));
        } else {
            gn2 gn2Var = new gn2(R.drawable.mini_gram_24, 0);
            gn2Var.c(hl.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) xd6.M0(2131742640, null));
        }
        d51Var.setText(spannableStringBuilder);
        linearLayout.addView(d51Var, rwe.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            d51Var.setVisibility(h98Var != null ? 0 : 8);
        }
        View k = se4.k(context, R.drawable.ic_close_white);
        k.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
        k.setContentDescription(xd6.M0(2131751998, null));
        c3f.a(k);
        frameLayout.addView(k, rwe.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        nx0Var.O = frameLayout;
        nx0Var.x = true;
        nx0Var.v0 = false;
        nx0Var.w0 = false;
        nx0Var.K(-12207881);
        k.setOnClickListener(new rg(nx0Var, (byte) 7));
        xucVar.f = new bv2(str, b);
        nx0Var.show();
        nx0Var.y0(-12207881);
        hl.p3(nx0Var, -12207881, false, null);
        hl.j3(nx0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && nx0Var.getWindow() != null) {
            nx0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        d51Var.setOnClickListener(new View.OnClickListener() { // from class: itc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                nx0 nx0Var2 = nx0Var;
                if (!z2) {
                    nx0Var2.dismiss();
                    h98Var.run();
                    return;
                }
                d51 d51Var2 = d51Var;
                if (d51Var2.R) {
                    return;
                }
                d51Var2.setLoading(true);
                otc otcVar = new otc(d51Var2, nx0Var2, trbVar, (byte) 0);
                int i2 = i;
                c D = c.D(i2);
                D.D0(new rtc(i2, (Object) otcVar, (Object) D, (byte) 0));
            }
        });
    }

    public static SpannableStringBuilder X0(String str, int i, trb trbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new jg1(i, trbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void f1(odc odcVar, boolean z) {
        boolean canScrollVertically = odcVar.canScrollVertically(-1);
        odcVar.g3.O(z);
        odcVar.c0();
        if (canScrollVertically) {
            return;
        }
        odcVar.f3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0542  */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout j0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, igc igcVar, ggc ggcVar, byte[] bArr, yk1 yk1Var, trb trbVar, wn7[] wn7VarArr, boolean z) {
        String y;
        String str;
        cuc cucVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        fnb fnbVar;
        SpannableString[] spannableStringArr;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        duc ducVar;
        int i3;
        fuc fucVar;
        final wn7[] wn7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        float f2;
        final trb trbVar2 = trbVar;
        boolean z2 = igcVar != null;
        final ?? i4 = jl9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        i4.addView(frameLayout, rwe.o(-1, 56));
        int i5 = xrb.G6;
        xrb.v0(i5, trbVar2);
        int i6 = xrb.i6;
        int v0 = xrb.v0(i6, trbVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView3, i5, trbVar2, mode);
        hf0 f0 = xrb.f0(v0, 1, -1);
        rsb M = vsb.M(i6);
        imageView3.setBackground(f0);
        vsb.j(imageView3, f0, null, M, trbVar2);
        imageView3.setContentDescription(xd6.M0(2131751998, null));
        frameLayout.addView(imageView3, rwe.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        vsb.s(imageView4, i5, trbVar2, mode);
        hf0 f02 = xrb.f0(v0, 1, -1);
        rsb M2 = vsb.M(i6);
        imageView4.setBackground(f02);
        vsb.j(imageView4, f02, null, M2, trbVar2);
        imageView4.setContentDescription(xd6.M0(2131754834, null));
        imageView4.setVisibility(igcVar != null ? 8 : 0);
        frameLayout.addView(imageView4, rwe.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        i4.addView(linearLayout2, rwe.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        ewc ewcVar = new ewc(lq7.E1, context, z);
        ewcVar.setTag(ewc.class);
        linearLayout2.addView(ewcVar, rwe.t(lq7.E1, lq7.E1, 1, 0, 0, 0, -8));
        cuc cucVar2 = new cuc(context);
        cucVar2.setSingleLine(true);
        cucVar2.setGravity(17);
        cucVar2.setIncludeFontPadding(false);
        cucVar2.setTextSize(1, 40.0f);
        cucVar2.setTypeface(hl.o());
        linearLayout2.addView(cucVar2, rwe.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i7 = xrb.z6;
        vsb.X(textView2, i7, trbVar2);
        linearLayout2.addView(textView2, rwe.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(xrb.L(hl.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, rwe.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, rwe.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(xd6.M0(2131742723, null));
            se4.x(textView3, i5, trbVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, rwe.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            de0 de0Var = new de0(context);
            de0Var.setRoundRadius(hl.M(12.0f));
            de0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            vsb.x(de0Var, mutate, i7, trbVar2, mode);
            mp5 c = zl2.c(nftitem, false);
            if (c != null) {
                de0Var.n(c, "120_120", mutate, nftitem);
            } else {
                de0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(de0Var, rwe.r(lq7.E1, lq7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? xd6.M0(2131742819, null) : nftitem.name);
            se4.x(textView4, i5, trbVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, rwe.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (igcVar != null) {
                    float f3 = 15.0f;
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            nta ntaVar = new nta(trbVar2, context, false);
                            ntaVar.r = false;
                            ntaVar.setTextSize(1, 15.0f);
                            vsb.X(ntaVar, i5, trbVar2);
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
                            pqb pqbVar = new pqb();
                            pqbVar.a |= 256;
                            spannableString.setSpan(new qqb(pqbVar, 0), 0, spannableString.length(), 33);
                            ntaVar.setText(spannableString);
                            a67 a67Var = new a67(0, false, false, null);
                            a67Var.x = false;
                            a67Var.w = Integer.valueOf(xrb.v0(xrb.am, trbVar2));
                            ntaVar.setBackground(a67Var);
                            ntaVar.setPadding(hl.M(19.0f), hl.M(6.0f), hl.M(f2), hl.M(11.0f));
                            linearLayout2.addView(ntaVar, rwe.t(-2, -2, 1, 32, 15, 32, 0));
                            c3f.a(ntaVar);
                            i2 = 1;
                            cucVar = cucVar2;
                            textView = textView2;
                            imageView = imageView4;
                            trbVar2 = trbVar;
                            ntaVar.setOnClickListener(new x63(new boolean[]{false}, wn7VarArr, trbVar, ntaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            fnb fnbVar2 = new fnb(context, trbVar2);
                            i4.addView(fnbVar2, rwe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (igcVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = hl.M(22.0f);
                                int M4 = hl.M(22.0f);
                                int i9 = xrb.a7;
                                ShapeDrawable c0 = xrb.c0(M3, M4, xrb.v0(i9, trbVar2));
                                rsb M5 = vsb.M(i9);
                                frameLayout3.setBackground(c0);
                                vsb.j(frameLayout3, c0, M5, null, trbVar2);
                                final nnc nncVar = new nnc(textViewArr2, spannableStringArr2, (byte) 16);
                                final Runnable[] runnableArr = new Runnable[1];
                                imageView2 = imageView3;
                                final l84 l84Var = new l84(runnableArr, textViewArr2, i, trbVar, wallettransaction, strArr2, zArr2, bArr);
                                fnbVar = fnbVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                duc ducVar2 = new duc(context, trbVar);
                                ducVar2.setHint(xd6.M0(2131742682, null));
                                ducVar2.setText(strArr2[0]);
                                ducVar2.setPadding(hl.M(16.0f), hl.M(f), hl.M(64.0f), hl.M(12.0f));
                                int i10 = xrb.G6;
                                vsb.X(ducVar2, i10, trbVar);
                                rsb K = vsb.K(0.65f, i10);
                                spannableStringArr = spannableStringArr2;
                                vsb.n(ducVar2, 1, K.a, -1, 2, K.d, trbVar);
                                trbVar2 = trbVar;
                                ducVar2.setMaxLines(4);
                                frameLayout3.addView(ducVar2, rwe.d(-1, -2.0f, lq7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                ducVar2.addTextChangedListener(new euc(strArr2, nncVar, runnableArr, l84Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = i4;
                                    ducVar = ducVar2;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    c3f.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, rwe.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    vsb.s(imageView6, zArr2[0] ? xrb.Fi : xrb.z6, trbVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = xrb.i6;
                                    strArr = strArr2;
                                    hf0 f03 = xrb.f0(xrb.v0(i11, trbVar2), 1, -1);
                                    rsb M6 = vsb.M(i11);
                                    imageView6.setBackground(f03);
                                    vsb.j(imageView6, f03, null, M6, trbVar2);
                                    final ni5[] ni5VarArr = new ni5[1];
                                    ducVar = ducVar2;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: qtc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new r81(imageView6, new AtomicBoolean(), zArr3, trbVar2, (byte) 1));
                                            duration.setInterpolator(v43.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            ni5[] ni5VarArr2 = ni5VarArr;
                                            ni5 ni5Var = ni5VarArr2[0];
                                            if (ni5Var != null) {
                                                ni5Var.f(true);
                                                ni5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = i4;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                ni5 ni5Var2 = new ni5(context, 3);
                                                ni5VarArr2[0] = ni5Var2;
                                                ni5Var2.s();
                                                ni5Var2.setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
                                                ni5Var2.u(xd6.M0(zArr3[0] ? 2131742670 : 2131742665, null));
                                                ni5Var2.setTranslationY(-(hl.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                ni5Var2.p(1.0f, -hl.M(26.0f));
                                                ni5Var2.r(20.0f);
                                                ni5Var2.t(hl.M(12.0f), hl.M(4.0f), xrb.p1(0.25f, -16777216));
                                                frameLayout5.addView(ni5Var2, rwe.e(-1, lq7.d3, 87));
                                                ni5Var2.w();
                                                ni5Var2.r0 = new ug(ni5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            nncVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            l84 l84Var2 = l84Var;
                                            hl.r(l84Var2);
                                            hl.e3(l84Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = i4;
                                    viewGroup = frameLayout3;
                                    trbVar2 = trbVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, rwe.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, rwe.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                fnbVar = fnbVar2;
                                spannableStringArr = spannableStringArr2;
                                linearLayout = i4;
                                strArr = strArr2;
                                zArr = zArr2;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                ducVar = null;
                            }
                            d51 i12 = irb.i(24, trbVar2, context, true);
                            i12.setText(xd6.M0(2131747550, null));
                            linearLayout.addView(i12, rwe.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            ei5 ei5Var = new ei5(linearLayout, cucVar, textView, wn7VarArr, trbVar2, i, fnbVar, igcVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new nnc(ei5Var, wallettransactionArr, (byte) 17));
                            ei5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                fucVar = null;
                            } else {
                                i3 = i;
                                fuc fucVar2 = new fuc(i3, wallettransactionArr, ei5Var);
                                if (wallettransaction2.preview) {
                                    c D = c.D(i3);
                                    String str2 = wallettransaction2.id;
                                    jp7 jp7Var = new jp7((Object) wallettransaction2, (Object) ei5Var, (Object) wallettransactionArr, (byte) 14);
                                    HashMap hashMap = D.N;
                                    b bVar = D.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i13 = 0;
                                        while (i13 < size) {
                                            Object obj = arrayList.get(i13);
                                            i13++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                jp7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        jp7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TL_wallet.getTransactionsByIDs gettransactionsbyids = new TL_wallet.getTransactionsByIDs();
                                        gettransactionsbyids.id.add(str2);
                                        ConnectionsManager.getInstance(D.a).sendRequestTyped(gettransactionsbyids, new ic(b), new p((Object) D, (Object) jp7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                fucVar = fucVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new guc(ei5Var, wallettransactionArr, fucVar, i3, ggcVar, wn7VarArr, strArr3, zArr3));
                            if (igcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                i12.setText(xd6.V(null, null, 2131742644, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? xd6.M0(2131742819, null) : wallettransaction2.nft.name : c.w(Math.abs(wallettransaction2.amount), false)));
                                wn7VarArr2 = wn7VarArr;
                                i12.setOnClickListener(new b85(i12, ducVar, igcVar, strArr3, zArr3, wn7VarArr2, trbVar, (byte) 2));
                            } else {
                                wn7VarArr2 = wn7VarArr;
                                if (yk1Var != null) {
                                    i12.setText(xd6.M0(2131742683, null));
                                    i12.setOnClickListener(new anb(yk1Var, wn7VarArr2, (byte) 18));
                                } else {
                                    i12.setOnClickListener(new View.OnClickListener() { // from class: ptc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            wn7[] wn7VarArr3 = wn7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    wn7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    wn7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: ptc
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    wn7[] wn7VarArr3 = wn7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            wn7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            wn7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new be(wn7VarArr2, trbVar, imageView7, i, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        nta ntaVar2 = new nta(context);
                        ntaVar2.setTextSize(1, 15.0f);
                        vsb.X(ntaVar2, i5, trbVar2);
                        f = 11.0f;
                        ntaVar2.setText(bw3.m(wallettransaction.comment, ntaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        ntaVar2.setTextIsSelectable(true);
                        a67 a67Var2 = new a67(0, false, false, null);
                        a67Var2.x = false;
                        a67Var2.w = Integer.valueOf(xrb.v0(xrb.am, trbVar2));
                        ntaVar2.setBackground(a67Var2);
                        ntaVar2.setPadding(hl.M(19.0f), hl.M(9.0f), hl.M(15.0f), hl.M(8.0f));
                        linearLayout2.addView(ntaVar2, rwe.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    cucVar = cucVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    cucVar = cucVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                fnb fnbVar22 = new fnb(context, trbVar2);
                i4.addView(fnbVar22, rwe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (igcVar != null) {
                }
                d51 i122 = irb.i(24, trbVar2, context, true);
                i122.setText(xd6.M0(2131747550, null));
                linearLayout.addView(i122, rwe.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b3 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                ei5 ei5Var2 = new ei5(linearLayout, cucVar, textView, wn7VarArr, trbVar2, i, fnbVar, igcVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new nnc(ei5Var2, wallettransactionArr2, (byte) 17));
                ei5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new guc(ei5Var2, wallettransactionArr2, fucVar, i3, ggcVar, wn7VarArr, strArr32, zArr32));
                if (igcVar != null) {
                }
                final byte b22 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: ptc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        wn7[] wn7VarArr3 = wn7VarArr2;
                        switch (b222) {
                            case 0:
                                wn7VarArr3[0].dismiss();
                                break;
                            default:
                                wn7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new be(wn7VarArr2, trbVar, imageView72, i, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            y = walletTransactionPeer.address;
        } else {
            y = c.D(i).y();
        }
        str = y;
        if (igcVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        fnb fnbVar222 = new fnb(context, trbVar2);
        i4.addView(fnbVar222, rwe.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (igcVar != null) {
        }
        d51 i1222 = irb.i(24, trbVar2, context, true);
        i1222.setText(xd6.M0(2131747550, null));
        linearLayout.addView(i1222, rwe.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b32 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        ei5 ei5Var22 = new ei5(linearLayout, cucVar, textView, wn7VarArr, trbVar2, i, fnbVar, igcVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new nnc(ei5Var22, wallettransactionArr22, (byte) 17));
        ei5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new guc(ei5Var22, wallettransactionArr22, fucVar, i3, ggcVar, wn7VarArr, strArr322, zArr322));
        if (igcVar != null) {
        }
        final byte b222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: ptc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                wn7[] wn7VarArr3 = wn7VarArr2;
                switch (b2222) {
                    case 0:
                        wn7VarArr3[0].dismiss();
                        break;
                    default:
                        wn7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new be(wn7VarArr2, trbVar, imageView722, i, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static String m0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static Uri m1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (v0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence n0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return xd6.M0(2131742537, null);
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

    public static String n1(Uri uri) {
        if (!v0(uri.getHost())) {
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

    public static SpannableStringBuilder o0(int i, long j, trb trbVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        gn2 gn2Var = new gn2(R.drawable.wallet_gram_small, 2);
        gn2Var.d = false;
        gn2Var.c(hl.M(16.0f));
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence q = c.D(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new kp4(xrb.z6, trbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface r0(Context context) {
        Typeface typeface = d1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface o1 = hl.o1("fonts/rmono.ttf");
            d1 = o1;
            return o1;
        }
        gk.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        d1 = build;
        return build;
    }

    public static boolean v0(String str) {
        if (str != null) {
            return "t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str);
        }
        return false;
    }

    public static boolean w0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && v0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && n1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0() {
        String str;
        int i;
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b == null || b.staked <= 0) {
            dzc.h(getParentActivity(), this.currentAccount, getResourceProvider(), new gtc(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        trb resourceProvider = getResourceProvider();
        gtc gtcVar = new gtc(this, (byte) 10);
        gtc gtcVar2 = new gtc(this, (byte) 11);
        TL_wallet.walletStakingInfo b2 = h55.c(i2).b();
        if (b2 == null) {
            return;
        }
        nx0 i3 = tn8.i(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout g = dzc.g(2131742573, resourceProvider, parentActivity);
        frameLayout.addView(g, rwe.c(-2.0f, -1));
        fnb fnbVar = new fnb(parentActivity, resourceProvider);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dzc.e(dzc.d(b2.staked), false));
        CharSequence q = c.D(i2).q(b2.staked, false);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " ≈").append(q);
            spannableStringBuilder.setSpan(new kp4(xrb.z6, resourceProvider), length, spannableStringBuilder.length(), 33);
        }
        fnbVar.g(xd6.M0(2131742590, null), spannableStringBuilder, null, null);
        fnbVar.g(xd6.M0(2131742593, null), xd6.a0(null, null, 2131742599, dzc.b(b2.apr)), null, null);
        g.addView(fnbVar, rwe.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (b2.halted) {
            i = 2131742606;
        } else {
            if (!b2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    vsb.X(textView, xrb.z6, resourceProvider);
                    textView.setText(str);
                    g.addView(textView, rwe.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (b2.halted) {
                    LinearLayout l = se4.l(parentActivity, 0);
                    g.addView(l, rwe.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    d51 d51Var = new d51(resourceProvider, parentActivity, true);
                    d51Var.setRoundRadius(24);
                    int i4 = xrb.nk;
                    d51Var.setColor(xrb.v0(i4, resourceProvider));
                    d51Var.i(dzc.i(xrb.v0(i4, resourceProvider), xd6.M0(2131742578, null), false), false, true);
                    d51Var.setOnClickListener(new anb(i3, gtcVar, (byte) 21));
                    l.addView(d51Var, rwe.m(1.0f, 0, 48, 0, b2.deposits_closed ? 0 : 5, 0));
                    if (!b2.deposits_closed) {
                        d51 d51Var2 = new d51(resourceProvider, parentActivity, true);
                        d51Var2.setRoundRadius(24);
                        d51Var2.i(dzc.i(xrb.v0(xrb.Fi, resourceProvider), xd6.M0(2131742585, null), true), false, true);
                        d51Var2.setOnClickListener(new anb(i3, gtcVar2, (byte) 22));
                        l.addView(d51Var2, rwe.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    g.setPadding(g.getPaddingLeft(), g.getPaddingTop(), g.getPaddingRight(), hl.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                vsb.s(imageView, xrb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i5 = xrb.i6;
                hf0 f0 = xrb.f0(xrb.v0(i5, resourceProvider), 1, -1);
                rsb M = vsb.M(i5);
                imageView.setBackground(f0);
                vsb.j(imageView, f0, null, M, resourceProvider);
                imageView.setContentDescription(xd6.M0(2131751998, null));
                imageView.setOnClickListener(new rg(i3, (byte) 9));
                frameLayout.addView(imageView, rwe.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                i3.O = frameLayout;
                i3.show();
            }
            i = 2131742617;
        }
        str = xd6.M0(i, null);
        if (str != null) {
        }
        if (b2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        vsb.s(imageView2, xrb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i52 = xrb.i6;
        hf0 f02 = xrb.f0(xrb.v0(i52, resourceProvider), 1, -1);
        rsb M2 = vsb.M(i52);
        imageView2.setBackground(f02);
        vsb.j(imageView2, f02, null, M2, resourceProvider);
        imageView2.setContentDescription(xd6.M0(2131751998, null));
        imageView2.setOnClickListener(new rg(i3, (byte) 9));
        frameLayout.addView(imageView2, rwe.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
        i3.O = frameLayout;
        i3.show();
    }

    public final void B0() {
        N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void C0() {
        N0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        c D = c.D(this.currentAccount);
        d51 d51Var = this.K0;
        if (d51Var.R) {
            return;
        }
        d51Var.setLoading(true);
        boolean z = false;
        D.D0(new da1((Object) D, (Object) new wu9(this, D, (byte) 21), z, z, (byte) 3));
    }

    public final void E0(String str, c cVar, jw5 jw5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        a8Var.setText(currencyrate.currency);
        a8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        a8Var.b.setPadding(0, 0, hl.M(equals ? 42.0f : 0.0f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new dy4(cVar, currencyrate, jw5Var, (byte) 27));
        linearLayout.addView(a8Var, rwe.o(lq7.d3, -2));
    }

    public final void F0(LinearLayout linearLayout, c cVar, jw5 jw5Var) {
        TL_wallet.currencyRate currencyrate;
        zuc zucVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                ul4 ul4Var = new ul4(getParentActivity(), getResourceProvider());
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(31);
                linearLayout2.addView(ul4Var, rwe.o(lq7.d3, -2));
            }
            return;
        }
        d53 d53Var = cVar2.h;
        d53Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = d53Var.f();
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
            currencyrate2 = d53.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(d53Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    d53.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            d53.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
            d53.a(linkedHashSet, ef7.s1(d53Var.a).l4.Z.f);
            d53.c(linkedHashSet, xd6.D0().y);
            d53.c(linkedHashSet, xd6.D0().z);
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
                E0(g, cVar2, jw5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            zucVar = this;
        } else {
            zucVar = this;
            linearLayout2.addView(new j8(getParentActivity(), zucVar.resourceProvider), rwe.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                zucVar.E0(g, cVar, jw5Var, linearLayout2, currencyrate8);
            }
            i5++;
            zucVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void G0(String str) {
        Uri m1 = m1(str);
        String n1 = n1(m1);
        if (n1 != null) {
            int i = this.currentAccount;
            ef7.s1(i).a2().a(n1, null, new jq0(i, (Object) new ktc(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new k86((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(m1)) {
                return;
            }
            hl.d3(new gtc(this, (byte) 17));
        }
    }

    public final void H0() {
        b bVar;
        odc odcVar = this.z0[0];
        if (odcVar == null || !odcVar.H || (bVar = this.L0) == null || bVar.l || bVar.i || odcVar.f3.M0() < odcVar.g3.E.size() - 3) {
            return;
        }
        this.L0.i();
    }

    public final CharSequence I0(int i) {
        in inVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                inVar = this.B0;
                f = 100.0f;
            } else {
                inVar = this.C0;
                f = 50.0f;
            }
            gd6 gd6Var = new gd6(hl.M(f), inVar);
            gd6Var.a(xrb.p1(0.45f, -1), xrb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(gd6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void J0(boolean z) {
        if (h55.c(this.currentAccount).f()) {
            ls2.u(null, 2131742577, e31.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new azc(z));
        }
    }

    public final void L0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            sya syaVar = new sya(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            syaVar.a3 = nftitem;
            if (this.p0 != null) {
                syaVar.b3 = new iuc(this, tL_starGiftUnique, nftitem);
                syaVar.c3 = new juc(this, nftitem);
            }
            syaVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(syaVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        trb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i = xrb.a7;
            int v0 = xrb.v0(i, resourceProvider);
            int i2 = xrb.G6;
            xrb.v0(i2, resourceProvider);
            xtc xtcVar = new xtc(1, resourceProvider, parentActivity, false);
            xtcVar.b0 = i;
            xtcVar.t0(v0);
            xtcVar.K(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(hl.M(12.0f), hl.M(28.0f), hl.M(12.0f), hl.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            de0 de0Var = new de0(parentActivity);
            de0Var.setRoundRadius(hl.M(12.0f));
            de0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i3 = xrb.z6;
            vsb.x(de0Var, mutate, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
            mp5 c = zl2.c(nftitem, false);
            if (c != null) {
                de0Var.n(c, "120_120", mutate, nftitem);
            } else {
                de0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(de0Var, rwe.r(lq7.E1, lq7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? xd6.M0(2131742819, null) : nftitem.name);
            se4.x(textView, i2, resourceProvider, 1, 17.0f);
            int i4 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, rwe.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            vsb.X(textView2, i3, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, rwe.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, rwe.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i5 = 0;
            while (i5 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i4);
                int M = hl.M(16.0f);
                int i6 = xrb.d6;
                int v02 = xrb.v0(i6, resourceProvider);
                int i7 = xrb.i6;
                int v03 = xrb.v0(i7, resourceProvider);
                hf0 i0 = xrb.i0(M, M, M, M, v02, v03, v03);
                rsb M2 = vsb.M(i6);
                rsb M3 = vsb.M(i7);
                linearLayout3.setBackground(i0);
                vsb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = xd6.M0(i5 == 0 ? 2131742545 : 2131742646, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i5 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i8 = xrb.G6;
                vsb.s(imageView, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, rwe.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                se4.x(textView3, i8, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, rwe.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, rwe.m(1.0f, 0, -1, i5 == 0 ? 0 : 4, i5 == 0 ? 4 : 0, 0));
                i5++;
                i4 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                fnb fnbVar = new fnb(parentActivity, resourceProvider);
                int M4 = hl.M(10.0f);
                int i9 = xrb.d6;
                ShapeDrawable b0 = xrb.b0(M4, xrb.v0(i9, resourceProvider));
                rsb M5 = vsb.M(i9);
                fnbVar.setBackground(b0);
                vsb.j(fnbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i10);
                    i10++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    fnbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(fnbVar, rwe.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            d51 d51Var = new d51(resourceProvider, parentActivity, true);
            d51Var.setRoundRadius(24);
            d51Var.setText(xd6.M0(2131742705, null));
            linearLayout.addView(d51Var, rwe.o(-1, 48));
            xtcVar.O = scrollView;
            xtcVar.T0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new anb(xtcVar, nftitem, (byte) 17));
            linearLayout2.getChildAt(1).setOnClickListener(new iwa(parentActivity, (byte) 24));
            d51Var.setOnClickListener(new iwa(xtcVar, (byte) 25));
            xtcVar.show();
            xtcVar.K(v0);
            hl.p3(xtcVar, v0, false, null);
        }
    }

    public final void P0() {
        if (getParentActivity() == null || this.V0 != null || this.U0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.V0 = x29.k(this, this.U0, new sb((byte) 14), new ktc(this, (byte) 3), new gtc(this, (byte) 14));
        }
    }

    public final void Q0(boolean z) {
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        }
        if (this.x0 == null || this.n0 == null) {
            return;
        }
        if (!z) {
            this.o0.b(false);
            this.x0.setPosition(0);
        }
        i1();
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        boolean z2 = this.t0.isAttachedToWindow() && this.t0.isLaidOut();
        if (z) {
            this.x0.m(false);
        }
        if (!z2 || this.r0 == f) {
            R0(f);
            this.x0.m(false);
        } else {
            this.n0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
            this.s0 = ofFloat;
            ofFloat.setDuration(250L);
            this.s0.setInterpolator(v43.h);
            this.s0.addUpdateListener(new jtc(this, (byte) 0));
            this.s0.addListener(new t7(this, f, (byte) 8));
            this.s0.start();
        }
        if (this.a == null || this.w0 == S0()) {
            return;
        }
        e1(false);
    }

    public final void R0(float f) {
        this.r0 = f;
        this.n0.setAlpha(f);
        h1();
        int round = Math.round(hl.M(46.0f) * f);
        if (this.u0 != round) {
            this.u0 = round;
            g1(0);
            g1(1);
        }
    }

    public final boolean S0() {
        b bVar;
        if (this.l0 || (bVar = this.L0) == null || !bVar.c.isEmpty()) {
            return false;
        }
        b bVar2 = this.L0;
        return !bVar2.l && bVar2.i;
    }

    public final boolean T0() {
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b == null) {
            return false;
        }
        if (b.staked <= 0) {
            return (b.halted || b.deposits_closed) ? false : true;
        }
        return true;
    }

    public final void U0(long j) {
        if (this.a != null) {
            sxc sxcVar = this.o0;
            if (sxcVar != null) {
                sxcVar.a();
            }
            if (this.R0 <= 0.0f && t0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.F0();
                if (top < 0) {
                    this.a.z0(0, top, v43.h);
                    return;
                }
                return;
            }
            this.a.F0();
            h0(true);
            gtc gtcVar = this.T0;
            hl.r(gtcVar);
            if (j > 0) {
                hl.e3(gtcVar, j + 260);
            }
        }
    }

    public final void V0() {
        this.N0 = false;
        sxc sxcVar = this.o0;
        if (sxcVar != null) {
            sxcVar.b(false);
        }
        this.k0 = 0;
        kr1 kr1Var = this.x0;
        if (kr1Var != null) {
            kr1Var.setPosition(0);
        }
    }

    public final void W0() {
        this.s = false;
        wa waVar = this.a;
        if (waVar != null) {
            waVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        nuc nucVar = this.e;
        if (nucVar != null) {
            nucVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // ldc
    public final void Y(ArrayList arrayList, jdc jdcVar) {
        c D = c.D(this.currentAccount);
        l1();
        arrayList.add(acc.m(this.S));
        this.h = arrayList.size();
        luc lucVar = this.f;
        acc accVar = new acc(-4);
        accVar.c = lucVar;
        accVar.A = -1;
        accVar.e = true;
        arrayList.add(accVar);
        arrayList.add(acc.m(this.H0));
        boolean z = this.c0 != null && T0();
        this.d0 = z;
        if (z) {
            h55 c = h55.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(acc.m(this.c0));
        }
        boolean S0 = S0();
        this.w0 = S0;
        if (S0) {
            String M0 = xd6.M0(2131742642, null);
            String M02 = xd6.M0(2131742641, null);
            int i = ruc.b;
            acc K = acc.K(ruc.class);
            K.k = R.drawable.wallet_learn_instant;
            K.m = M0;
            K.n = M02;
            arrayList.add(K);
            String M03 = xd6.M0(2131742710, null);
            String M04 = xd6.M0(2131742709, null);
            acc K2 = acc.K(ruc.class);
            K2.k = R.drawable.wallet_learn_fees;
            K2.m = M03;
            K2.n = M04;
            arrayList.add(K2);
            String M05 = xd6.M0(2131742825, null);
            String M06 = xd6.M0(2131742824, null);
            acc K3 = acc.K(ruc.class);
            K3.k = R.drawable.wallet_learn_verified;
            K3.m = M05;
            K3.n = M06;
            arrayList.add(K3);
            arrayList.add(acc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(acc.k(this.i0));
            }
            wtc wtcVar = this.t0;
            acc accVar2 = new acc(-3);
            accVar2.c = wtcVar;
            accVar2.A = 0;
            accVar2.z = 1;
            arrayList.add(accVar2);
        }
        v86 v86Var = this.f0;
        if (v86Var != null) {
            this.h0 = false;
            v86Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Y0() {
        c D = c.D(this.currentAccount);
        l1();
        this.K0.setEnabled(D.P() && D.e());
        if (!D.P()) {
            this.B0.setText(I0(0));
            this.C0.setText(I0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            nuc nucVar = this.e;
            nucVar.getClass();
            jvc jvcVar = new jvc(nucVar);
            this.D0 = jvcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(jvcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) lvc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) xd6.M0(2131749279, null));
        quc qucVar = this.E0;
        if (qucVar == null) {
            qucVar = new quc();
            qucVar.a = -9577217;
            this.E0 = qucVar;
        }
        spannableStringBuilder.setSpan(qucVar, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        in inVar = this.C0;
        if (isEmpty) {
            inVar.setText(I0(1));
        } else {
            inVar.setText(q);
        }
        b1(this.F0);
        h55.c(this.currentAccount).g(false);
        j1();
        p45 p45Var = this.M0;
        if (p45Var != null && !p45Var.h && !p45Var.i && p45Var.m == null) {
            p45Var.e();
        }
        String y = D.y();
        if (TextUtils.isEmpty(y)) {
            return;
        }
        this.e.setCardNumber(m0(y.toUpperCase()));
    }

    @Override // ldc
    public final CharSequence Z() {
        return xd6.M0(2131742567, null);
    }

    public final void Z0() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        nuc nucVar = this.e;
        qtb qtbVar = this.F;
        Matrix matrix = this.I;
        if (nucVar.g(qtbVar, matrix)) {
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
            qtb qtbVar2 = this.F;
            int[] iArr = this.P;
            qtbVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float v = dp1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float S1 = hl.S1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                float[] fArr3 = this.N;
                fArr3[i5] = S1;
                int i6 = i5 + 1;
                fArr3[i6] = hl.S1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.F0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            nuc nucVar2 = this.e;
            Matrix matrix4 = nucVar2.c;
            Matrix matrix5 = nucVar2.e;
            Matrix matrix6 = nucVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!nucVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    nucVar2.n = true;
                    nucVar2.O.invalidate();
                }
            }
            float S12 = hl.S1(1.0f, 1.0952381f, this.F0);
            this.C0.setPivotX(0.0f);
            this.C0.setPivotY(0.0f);
            this.C0.setScaleX(S12);
            this.C0.setScaleY(S12);
        }
    }

    @Override // ldc
    public final void a0(acc accVar, View view) {
        p45 p45Var;
        Object obj = accVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            L0((TL_wallet.nftItem) obj);
            return;
        }
        if (accVar.d == -10001 && (p45Var = this.M0) != null) {
            p45Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            K0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) accVar.H, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void a1() {
        qtb qtbVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.A0 == null || this.E == null || (qtbVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        qtbVar.bringToFront();
        View m = this.a.f3.m(this.h);
        float i = m == null ? this.a.f3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.G0 = i;
        float f2 = this.R0;
        boolean z = f2 > 0.0f || this.Q0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.Q0) * i;
        }
        this.F0 = i;
        d1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + hl.M(24.0f)) * this.F0 : 0.0f;
        float S1 = hl.S1(1.0f, 0.8f, this.F0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(S1);
        this.e.setScaleY(S1);
        this.e.setAlpha(1.0f - Utilities.l(hl.y1(i, 0.75f, 1.0f)));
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
            boolean z2 = this.R0 == 0.0f ? r16 : false;
            float f3 = this.Q0;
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
            float M = (hl.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M = uv6.d(0.9f - f4, this.e.getHeight(), 2.0f, M);
            }
            float width = (this.n.getWidth() - this.e.getWidth()) / 2.0f;
            if (!z2) {
                f3 = Math.min(1.0f, f3 * 2.0f);
            }
            if (m != null) {
                this.a.getLocationInWindow(iArr2);
                float width2 = ((this.f.getWidth() - this.e.getWidth()) / 2.0f) + this.f.getX() + m.getX() + (iArr2[0] - iArr[0]);
                float y = this.f.getY() + m.getY() + (iArr2[r16] - iArr[r16]);
                float l = Utilities.l(1.0f - ((M - y) / (this.e.getHeight() * 0.5f)));
                if (l >= 1.0f) {
                    hl.r(this.T0);
                    ValueAnimator valueAnimator = this.S0;
                    if (valueAnimator != null) {
                        this.S0 = null;
                        valueAnimator.cancel();
                    }
                    this.Q0 = 0.0f;
                    this.R0 = 0.0f;
                    a1();
                    return;
                }
                width = hl.S1(width, width2, l);
                M = hl.S1(M, y, l);
                f4 = hl.S1(f4, 1.0f, l);
                f3 = hl.S1(f3, 1.0f, l);
            }
            this.e.setPivotX(r1.getWidth() * 0.5f);
            this.e.setPivotY(0.0f);
            this.e.setScaleX(f4);
            this.e.setScaleY(f4);
            this.e.setTranslationX(width);
            this.e.setTranslationY(M);
            this.e.setAlpha(f3);
        }
        boolean z3 = i > 0.0f ? r16 : false;
        if (this.G != z3 && (linearLayout = this.A0) != null) {
            Rect rect = this.H;
            if (z3) {
                if (linearLayout.getWidth() != 0 && this.A0.getHeight() != 0) {
                    rect.set(this.A0.getLeft(), this.A0.getTop(), this.A0.getRight(), this.A0.getBottom());
                }
            }
            this.e.setOnFrontContentPresented(null);
            hl.C2(this.A0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.A0.layout(0, 0, rect.width(), rect.height());
                Z0();
            } else {
                nuc nucVar = this.e;
                nucVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = nucVar.N;
                hl.C2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                ivc ivcVar = nucVar.P;
                ivcVar.setScaleX(1.0f);
                ivcVar.setScaleY(1.0f);
                nucVar.F.addView(linearLayout2, nucVar.Q);
                this.A0.layout(rect.left, rect.top, rect.right, rect.bottom);
                this.e.getClass();
                Z0();
            }
            this.F.invalidate();
        }
        b1(i);
        if (this.G) {
            Z0();
        }
        float f5 = 1.0f - i;
        this.simpleActionBar.setTitlesAlpha(f5);
        if (this.simpleActionBar.getTitleTextView() != null) {
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-hl.M(8.0f)));
        }
    }

    @Override // ldc
    public final boolean b0(acc accVar, View view) {
        dxc dxcVar;
        if (!(view instanceof rwc) || (dxcVar = this.p0) == null) {
            return false;
        }
        dxcVar.T((rwc) view);
        return true;
    }

    public final void b1(float f) {
        int themedColor = getThemedColor(xrb.G6);
        this.B0.setTextColor(hl.c2(f, -1, themedColor));
        in inVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = fn2.f(fArr[8], swc.p(-7868417, 0, fArr), swc.p(-7868417, 3, fArr));
        }
        inVar.setTextColor(hl.c2(f, i, fn2.o(themedColor, lq7.Y1)));
        jvc jvcVar = this.D0;
        if (jvcVar != null) {
            jvcVar.y = hl.c2(f, -1, getThemedColor(xrb.Fi));
        }
        quc qucVar = this.E0;
        if (qucVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = fn2.f(fArr2[8], swc.p(-9577217, 0, fArr2), swc.p(-9577217, 3, fArr2));
            }
            qucVar.a = fn2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    public final void c1(float[] fArr) {
        float f;
        if (this.J0 == null || this.K0 == null) {
            return;
        }
        float f2 = swc.j(getThemedColor(xrb.a7))[0];
        boolean z = f2 < 0.6f;
        int themedColor = getThemedColor(xrb.Fi);
        float f3 = 0.0f;
        if (fArr != null && fArr.length >= 18) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                int i2 = i << 2;
                float f4 = fArr[i2 + 10];
                iArr[i] = f4 < 0.0f ? themedColor : swc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
            }
            themedColor = fn2.f(fArr[8], iArr[0], iArr[1]);
        }
        if (z) {
            f3 = f2 + 0.25f;
            f = 1.0f;
        } else {
            f = f2 - 0.2f;
        }
        float[] j = swc.j(themedColor);
        float f5 = j[0];
        if (f5 < f3 || f5 > f) {
            themedColor = (themedColor & (-16777216)) | (swc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
        }
        if (themedColor != this.W0) {
            this.W0 = themedColor;
            int themedColor2 = fn2.h(themedColor) <= 0.550000011920929d ? getThemedColor(xrb.Ji) : -16777216;
            d51[] d51VarArr = {this.J0, this.K0};
            for (int i3 = 0; i3 < 2; i3++) {
                d51 d51Var = d51VarArr[i3];
                d51Var.setColor(themedColor);
                d51Var.setTextColor(themedColor2);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        dxc dxcVar = this.p0;
        return (dxcVar == null || !dxcVar.q0) && super.canBeginSlide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ldc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        W0();
        vuc vucVar = this.y0;
        if (vucVar != null) {
            vucVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        odc[] odcVarArr = this.z0;
        final byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        odcVarArr[0] = null;
        byte b2 = 1;
        odcVarArr[1] = null;
        p45 p45Var = this.M0;
        boolean z = (p45Var == null || p45Var.a.isEmpty()) ? false : true;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        dxc dxcVar = this.p0;
        if (dxcVar != null) {
            dxcVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        bf6 bf6Var = new bf6(this, context);
        bf6Var.addView(createView, rwe.c(-1.0f, -1));
        this.fragmentView = bf6Var;
        vsb.h(xrb.a7, getResourceProvider(), bf6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        jpa u = this.simpleActionBar.u();
        final byte b3 = 2;
        kpa a = u.a(2, R.drawable.scan_qr);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: etc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                zuc zucVar = this.b;
                switch (b4) {
                    case 0:
                        zucVar.P0();
                        break;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        break;
                    case 2:
                        zucVar.B0();
                        break;
                    case 3:
                        zucVar.C0();
                        break;
                    default:
                        zucVar.D0();
                        break;
                }
            }
        });
        kpa a2 = u.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new dy4(this, context, a2, (byte) 26));
        wtc wtcVar = new wtc(this, context, b2);
        this.S = wtcVar;
        wtcVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(4.0f));
        kuc kucVar = new kuc(this, context);
        this.T = kucVar;
        kucVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new gtc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(xd6.M0(2131742512, null));
        this.U = k0(this.V, new gtc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = k0(textView2, new gtc(this, objArr5 == true ? 1 : 0));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = k0(textView3, new gtc(this, b2));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = k0(textView4, new gtc(this, b3));
        final byte b4 = 3;
        this.c0 = new bzc(context, getResourceProvider(), new gtc(this, b4), new gtc(this, (byte) 4));
        this.S.addView(this.T, rwe.c(-2.0f, -1));
        v86 v86Var = new v86(context, null);
        this.f0 = v86Var;
        this.h0 = false;
        v86Var.setAlpha(0.0f);
        v86 v86Var2 = this.f0;
        int i = xrb.z6;
        vsb.X(v86Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(X0(xd6.M0(2131742570, null), xrb.Xc, this.resourceProvider, new zf1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, rwe.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        luc lucVar = new luc(this, context, objArr4 == true ? 1 : 0);
        this.g0 = lucVar;
        lucVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = xrb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = xrb.i6;
        hf0 Z = xrb.Z(themedColor, xrb.v(themedColor2, getThemedColor(i3)), 16, 16);
        rsb M = vsb.M(i2);
        rsb p = vsb.p(i2, i3);
        trb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        vsb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, rwe.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = hl.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new muc());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.j0.addView(imageView, rwe.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        vsb.X(textView5, xrb.q7, this.resourceProvider);
        ls2.q(16.0f, 1, 2131742667, textView5, null);
        this.j0.addView(textView5, rwe.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b5 = 1;
        this.j0.setOnClickListener(new View.OnClickListener(this) { // from class: etc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b5;
                zuc zucVar = this.b;
                switch (b42) {
                    case 0:
                        zucVar.P0();
                        break;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        break;
                    case 2:
                        zucVar.B0();
                        break;
                    case 3:
                        zucVar.C0();
                        break;
                    default:
                        zucVar.D0();
                        break;
                }
            }
        });
        c3f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, rwe.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, rwe.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        qtb qtbVar = new qtb(this, context);
        this.F = qtbVar;
        qtbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        nuc nucVar = new nuc(this, context);
        this.e = nucVar;
        nucVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: etc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                zuc zucVar = this.b;
                switch (b42) {
                    case 0:
                        zucVar.P0();
                        break;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        break;
                    case 2:
                        zucVar.B0();
                        break;
                    case 3:
                        zucVar.C0();
                        break;
                    default:
                        zucVar.D0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        luc lucVar2 = new luc(this, context, (byte) 1);
        this.f = lucVar2;
        lucVar2.setImportantForAccessibility(2);
        ouc oucVar = new ouc(this, context);
        this.n = oucVar;
        oucVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, rwe.c(-2.0f, -1));
        bf6Var.addView(this.n, rwe.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(jfc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        lsb lsbVar = new lsb((byte) 24, context, this);
        this.H0 = lsbVar;
        lsbVar.setOrientation(0);
        this.H0.setPadding(hl.M(16.0f), 0, hl.M(16.0f), hl.M(12.0f));
        d51 d51Var = new d51(this.resourceProvider, context, true);
        d51Var.setRoundRadius(24);
        this.J0 = d51Var;
        d51Var.setText(xd6.M0(2131742847, null));
        this.H0.addView(this.J0, rwe.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: etc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                zuc zucVar = this.b;
                switch (b42) {
                    case 0:
                        zucVar.P0();
                        break;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        break;
                    case 2:
                        zucVar.B0();
                        break;
                    case 3:
                        zucVar.C0();
                        break;
                    default:
                        zucVar.D0();
                        break;
                }
            }
        });
        d51 d51Var2 = new d51(this.resourceProvider, context, true);
        d51Var2.setRoundRadius(24);
        this.K0 = d51Var2;
        d51Var2.setText(xd6.M0(2131742645, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        final byte b6 = 4;
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: etc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b6;
                zuc zucVar = this.b;
                switch (b42) {
                    case 0:
                        zucVar.P0();
                        break;
                    case 1:
                        zucVar.presentFragment(new nbc(6, null));
                        break;
                    case 2:
                        zucVar.B0();
                        break;
                    case 3:
                        zucVar.C0();
                        break;
                    default:
                        zucVar.D0();
                        break;
                }
            }
        });
        this.H0.addView(this.K0, rwe.m(1.0f, 0, 48, 4, 0, 0));
        c1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        dxc dxcVar2 = new dxc(this, this.e, new gbb(this, bf6Var, objArr3 == true ? 1 : 0, (byte) 7), null);
        this.p0 = dxcVar2;
        bf6Var.addView(dxcVar2, rwe.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new wtc(this, context, objArr2 == true ? 1 : 0);
        byte b7 = 10;
        kr1 kr1Var = new kr1(this, context, this.resourceProvider, b7);
        this.x0 = kr1Var;
        kr1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new bn0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        tmc l = this.x0.l(-2, true);
        this.m0 = l;
        l.h(i, xrb.G6, i, i3, i2);
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        ol0 l2 = cyd.l(this.resourceProvider);
        tmc tmcVar = this.m0;
        jl0 c = baseSimpleGlass.c.c(tmcVar, null, false);
        c.q(l2);
        c.s(hl.M(20.0f));
        tmcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(hl.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        sxc sxcVar = new sxc(context, this.m0, this.resourceProvider, new ktc(this, objArr == true ? 1 : 0), new ktc(this, (byte) 1), new ktc(this, b3));
        this.o0 = sxcVar;
        sxcVar.setClipChildren(false);
        sxc sxcVar2 = this.o0;
        jl0 c2 = baseSimpleGlass.c.c(sxcVar2, null, false);
        c2.q(l2);
        c2.s(hl.M(20.0f));
        sxcVar2.y = c2;
        sxcVar2.invalidate();
        this.n0.addView(this.o0, rwe.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        i1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        dxc dxcVar3 = this.p0;
        viewGroup.addView(frameLayout4, dxcVar3 != null ? viewGroup.indexOfChild(dxcVar3) : viewGroup.getChildCount(), rwe.e(-1, 40, 48));
        Q0(this.l0);
        p45 p45Var2 = this.M0;
        if (p45Var2 != null) {
            this.p0.a0(p45Var2);
        }
        this.a.j(new c8b(this, b7));
        jdc jdcVar = this.a.g3;
        jdcVar.r = false;
        jdcVar.O(false);
        vuc vucVar2 = new vuc(this);
        this.y0 = vucVar2;
        vucVar2.b(this.a);
        Y0();
        this.L0.i();
        this.simpleActionBar.post(new gtc(this, (byte) 15));
        this.a.post(new gtc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1() {
        wa waVar = this.a;
        if (waVar == null || this.e == null) {
            return;
        }
        float b = waVar.E2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        jdc jdcVar;
        if (i2 == this.currentAccount) {
            if (i == lq7.c4 && this.B0 != null) {
                Y0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == lq7.z3) {
                l1();
                return;
            }
            if (i == lq7.e4) {
                j1();
                return;
            }
            byte b = 0;
            if (i == lq7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        wa waVar2 = this.a;
                        if (waVar2 == null || (jdcVar = waVar2.g3) == null) {
                            return;
                        }
                        jdcVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new ic(b), new b8b(this, (byte) 11));
                return;
            }
            if (i != lq7.d4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.L0;
            if (obj2 != bVar || (waVar = this.a) == null || waVar.g3 == null) {
                return;
            }
            if (bVar.b.isEmpty()) {
                b bVar2 = this.L0;
                if (!bVar2.i) {
                    bVar2.i();
                }
            }
            e1(true);
        }
    }

    public final void e1(boolean z) {
        boolean S0 = S0();
        wa waVar = this.a;
        odc[] odcVarArr = this.z0;
        if (waVar != null && this.w0 != S0) {
            this.w0 = S0;
            waVar.F0();
            for (odc odcVar : odcVarArr) {
                if (odcVar != null) {
                    odcVar.F0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new gtc(this, (byte) 16));
        }
        if (S0) {
            return;
        }
        for (odc odcVar2 : odcVarArr) {
            if (odcVar2 != null) {
                f1(odcVar2, z);
            }
        }
        wtc wtcVar = this.t0;
        if (wtcVar != null) {
            wtcVar.post(new gtc(this, (byte) 8));
            this.t0.post(new gtc(this, (byte) 9));
        }
    }

    public final void g1(int i) {
        odc odcVar = this.z0[i];
        if (odcVar != null) {
            wa waVar = this.a;
            int paddingTop = (waVar != null ? waVar.getPaddingTop() : 0) + this.u0 + (i == 1 ? hl.M(4.0f) : 0);
            wa waVar2 = this.a;
            int paddingBottom = (waVar2 != null ? waVar2.getPaddingBottom() : 0) + (i == 1 ? hl.M(12.0f) : 0);
            if (odcVar.getPaddingTop() == paddingTop && odcVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = odcVar.canScrollVertically(-1);
            if (i == 1) {
                odcVar.setPadding(hl.M(9.0f), paddingTop, hl.M(9.0f), paddingBottom);
            } else {
                odcVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            odcVar.f3.g1(0, 0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        hl.r(this.T0);
        float f = z ? 1.0f : 0.0f;
        if (this.R0 == f) {
            return;
        }
        this.R0 = f;
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        a1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q0, f);
        this.S0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.S0.setInterpolator(z ? new v43(0.05d, 0.7d, 0.1d, 1.0d) : new v43(0.4d, 0.0d, 0.2d, 1.0d));
        this.S0.addUpdateListener(new jtc(this, (byte) 1));
        this.S0.addListener(new mqb(this, (byte) 25));
        this.S0.start();
    }

    public final void h1() {
        wtc wtcVar;
        if (this.n0 != null) {
            boolean u0 = u0();
            if (this.v0 != u0 && (wtcVar = this.t0) != null) {
                this.v0 = u0;
                wtcVar.invalidate();
            }
            View view = s0() ? (View) this.t0.getParent() : null;
            boolean z = view != null && (this.r0 > 0.0f || this.s0 != null);
            this.n0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            cpa cpaVar = this.simpleActionBar;
            int height = cpaVar != null ? cpaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + hl.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + hl.M(2.0f);
                float M = (hl.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.r0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            l0(this.S);
            l0(this.H0);
            l0(this.i0);
            View view3 = this.P0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.P0.getLayoutParams().height = height;
            this.P0.requestLayout();
        }
    }

    public final void i0() {
        cpa cpaVar;
        if (this.F == null || (cpaVar = this.simpleActionBar) == null || !(cpaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            hl.C2(this.F);
            this.simpleActionBar.addView(this.F, rwe.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new gtc(this, (byte) 16));
    }

    public final void i1() {
        sxc sxcVar = this.o0;
        if (sxcVar == null || this.x0 == null || sxcVar.x == 0.0f) {
            return;
        }
        sxcVar.x = 0.0f;
        sxcVar.c.setVisibility(8);
        sxcVar.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j1() {
        wa waVar;
        jdc jdcVar;
        bzc bzcVar;
        h55 c = h55.c(this.currentAccount);
        boolean T0 = T0();
        if (T0 && (bzcVar = this.c0) != null) {
            bzcVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        l1();
        if (T0 == this.d0 || (waVar = this.a) == null || (jdcVar = waVar.g3) == null) {
            return;
        }
        jdcVar.O(true);
    }

    public final FrameLayout k0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hl.M(16.0f), hl.M(14.0f), hl.M(16.0f), hl.M(14.0f));
        int i = xrb.i6;
        hf0 f0 = xrb.f0(getThemedColor(i), 2, -1);
        rsb M = vsb.M(i);
        trb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        vsb.j(frameLayout, f0, null, M, resourceProvider);
        vsb.X(textView, xrb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(19);
        frameLayout.addView(textView, rwe.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        vsb.s(imageView, xrb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, rwe.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ql3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        c3f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, rwe.o(-1, -2));
        return frameLayout;
    }

    public final void k1() {
        h55 c;
        TL_wallet.walletStakingInfo b;
        gtc gtcVar = this.e0;
        hl.r(gtcVar);
        if (this.b0 == null || (b = (c = h55.c(this.currentAccount)).b()) == null || b.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        gn2 gn2Var = new gn2(R.drawable.mini_gram_16, 0);
        gn2Var.d = false;
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
        spannableStringBuilder.setSpan(new kp4(xrb.Fi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int k = c.k();
        this.b0.setText(k > 0 ? xd6.V(null, null, 2131742580, spannableStringBuilder, h55.a(k)) : xd6.V(null, null, 2131742579, spannableStringBuilder));
        if (k > 0) {
            hl.e3(gtcVar, 1000L);
        }
    }

    public final void l0(ViewGroup viewGroup) {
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

    public final void l1() {
        long j;
        if (this.T == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        boolean z = false;
        boolean z2 = this.T.isAttachedToWindow() && this.T.isLaidOut();
        kuc kucVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        kucVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(D.j)) ? false : true, z2);
        if (TextUtils.isEmpty(D.y())) {
            j = 0;
        } else {
            ArrayList arrayList = D.J;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                t45 t45Var = (t45) obj;
                if (!t45Var.e) {
                    long j2 = t45Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.X.setText(p0(2131742704, j));
        }
        this.T.j(this.W, z3, z2);
        long j3 = e1b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.Z.setText(p0(2131742742, j3));
        }
        this.T.j(this.Y, z4, z2);
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z = true;
        }
        k1();
        this.T.j(this.a0, z, z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        x29 x29Var = this.V0;
        if (x29Var != null) {
            if (z) {
                x29Var.e();
            }
            return false;
        }
        sxc sxcVar = this.o0;
        if (sxcVar == null || !sxcVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            sxcVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        vuc vucVar = this.y0;
        if (vucVar != null) {
            vucVar.c();
        }
        wa waVar = this.a;
        if (waVar != null) {
            waVar.F0();
        }
        odc q0 = q0();
        if (q0 != null) {
            q0.F0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (bvc.k0.compareAndSet(false, true)) {
            bvc.l0.postRunnable(new zf1(context, (byte) 27));
        }
        getNotificationCenter().b(this, lq7.c4);
        getNotificationCenter().b(this, lq7.z3);
        getNotificationCenter().b(this, lq7.d4);
        getNotificationCenter().b(this, lq7.e4);
        getNotificationCenter().b(this, lq7.q0);
        c D = c.D(this.currentAccount);
        p45 B = D.B();
        this.M0 = B;
        gtc gtcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(gtcVar)) {
            arrayList.add(gtcVar);
        }
        tl3 tl3Var = this.c1;
        if (tl3Var != null) {
            tl3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new tl3((Object) D, i, (byte) 12);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new ic(b), new b8b(this, (byte) 11));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        x29 x29Var = this.V0;
        if (x29Var != null) {
            x29Var.g();
            hl.C2(this.V0);
            this.V0 = null;
        }
        hl.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dxc dxcVar = this.p0;
        if (dxcVar != null) {
            dxcVar.p();
        }
        nuc nucVar = this.e;
        if (nucVar != null) {
            nucVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        p45 p45Var = this.M0;
        if (p45Var != null) {
            p45Var.d.remove(this.O0);
        }
        W0();
        vuc vucVar = this.y0;
        if (vucVar != null) {
            vucVar.b(null);
        }
        getNotificationCenter().n(this, lq7.c4);
        getNotificationCenter().n(this, lq7.z3);
        getNotificationCenter().n(this, lq7.d4);
        getNotificationCenter().n(this, lq7.e4);
        getNotificationCenter().n(this, lq7.q0);
        hl.r(this.e0);
        hl.C2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        tl3 tl3Var = this.c1;
        if (tl3Var != null) {
            tl3Var.run();
            this.c1 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.t0 != null) {
            g1(0);
            g1(1);
            this.t0.requestLayout();
        }
        v86 v86Var = this.f0;
        if (v86Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) v86Var.getLayoutParams();
            layoutParams.bottomMargin = hl.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        x29 x29Var = this.V0;
        if (x29Var != null) {
            x29Var.g();
            hl.C2(this.V0);
            this.V0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            P0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = hl.T2(xd6.M0(2131746222, null));
        alertDialog$Builder.j(xd6.M0(2131747019, null), new htc(this));
        alertDialog$Builder.g(xd6.M0(2131751729, null), null);
        int i2 = xrb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, xrb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null) {
            cpaVar.post(new gtc(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.M0 != null && c.D(this.currentAccount).P()) {
            this.M0.d();
        }
        Y0();
        if (this.a != null) {
            e1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.B0 != null && this.C0 != null && this.e != null) {
                b1(this.F0);
            }
            nuc nucVar = this.e;
            if (nucVar != null && this.J0 != null && this.K0 != null) {
                c1(nucVar.getStickerStyle());
            }
            v86 v86Var = this.f0;
            if (v86Var != null) {
                v86Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            kuc kucVar = this.T;
            if (kucVar != null) {
                kucVar.invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        cpa cpaVar = this.simpleActionBar;
        if (cpaVar != null && cpaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(hl.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, rwe.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().a(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        cpa cpaVar2 = this.simpleActionBar;
        if (cpaVar2 != null) {
            cpaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(hl.M(20.0f));
        }
        getBaseSimpleGlass().o = new mr0(this, (byte) 12);
    }

    public final CharSequence p0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        gn2 gn2Var = new gn2(R.drawable.mini_gram_16, 0);
        gn2Var.d = false;
        spannableStringBuilder.setSpan(gn2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new kp4(xrb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return xd6.V(null, null, i, spannableStringBuilder);
    }

    public final odc q0() {
        if (s0()) {
            kr1 kr1Var = this.x0;
            View currentView = kr1Var == null ? null : kr1Var.getCurrentView();
            if (currentView instanceof odc) {
                return (odc) currentView;
            }
        }
        return null;
    }

    public final boolean s0() {
        wtc wtcVar;
        if (this.w0 || (wtcVar = this.t0) == null || !wtcVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.t0.getParent();
        wa waVar = this.a;
        return parent == waVar.f3.m(waVar.g3.E.size() - 1);
    }

    public final boolean t0() {
        View m;
        wa waVar = this.a;
        return waVar != null && (m = waVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean u0() {
        wtc wtcVar = this.t0;
        return wtcVar != null && this.a != null && (wtcVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x0(Context context, kpa kpaVar, View view) {
        c D = c.D(this.currentAccount);
        final jw5 L = jw5.L(this, view);
        L.d0(0.0f, -hl.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        jw5 M = L.M();
        M.b(R.drawable.ic_ab_back, xd6.M0(2131742835, null), new xn1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        mtc mtcVar = new mtc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, rwe.o(-1, lq7.U5));
        L.b(R.drawable.wallet_globe, xd6.M0(2131742791, null), new twb((Object) mtcVar, (Object) L, (Object) M, (byte) 23), false);
        a8 B = L.B();
        d53 d53Var = D.h;
        String i = d53Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xd6.M0(2131748525, null));
            spannableStringBuilder.setSpan(new gd6(hl.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final mtc mtcVar2 = new mtc(D, new boolean[]{d53Var.f() != null}, B, mtcVar);
        this.Y0.add(mtcVar2);
        mtcVar.run();
        L.b(R.drawable.wallet_lock, xd6.M0(2131747376, null), new Runnable(this) { // from class: ntc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                jw5 jw5Var = L;
                zuc zucVar = this.b;
                zucVar.getClass();
                switch (b3) {
                    case 0:
                        jw5Var.v();
                        zucVar.presentFragment(PasscodeActivity.m0());
                        break;
                    case 1:
                        jw5Var.v();
                        zucVar.presentFragment(new nxc());
                        break;
                    case 2:
                        jw5Var.v();
                        zucVar.presentFragment(new jzc());
                        break;
                    default:
                        jw5Var.v();
                        zuc.M0(zucVar.getParentActivity(), zucVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, xd6.M0(2131742722, null), new Runnable(this) { // from class: ntc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                jw5 jw5Var = L;
                zuc zucVar = this.b;
                zucVar.getClass();
                switch (b3) {
                    case 0:
                        jw5Var.v();
                        zucVar.presentFragment(PasscodeActivity.m0());
                        break;
                    case 1:
                        jw5Var.v();
                        zucVar.presentFragment(new nxc());
                        break;
                    case 2:
                        jw5Var.v();
                        zucVar.presentFragment(new jzc());
                        break;
                    default:
                        jw5Var.v();
                        zuc.M0(zucVar.getParentActivity(), zucVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        boolean z = !D.g.d.isEmpty();
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, xd6.M0(2131742799, null), new Runnable(this) { // from class: ntc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                jw5 jw5Var = L;
                zuc zucVar = this.b;
                zucVar.getClass();
                switch (b32) {
                    case 0:
                        jw5Var.v();
                        zucVar.presentFragment(PasscodeActivity.m0());
                        break;
                    case 1:
                        jw5Var.v();
                        zucVar.presentFragment(new nxc());
                        break;
                    case 2:
                        jw5Var.v();
                        zucVar.presentFragment(new jzc());
                        break;
                    default:
                        jw5Var.v();
                        zuc.M0(zucVar.getParentActivity(), zucVar.getResourceProvider());
                        break;
                }
            }
        }, z);
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, xd6.M0(2131742510, null), new Runnable(this) { // from class: ntc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                jw5 jw5Var = L;
                zuc zucVar = this.b;
                zucVar.getClass();
                switch (b32) {
                    case 0:
                        jw5Var.v();
                        zucVar.presentFragment(PasscodeActivity.m0());
                        break;
                    case 1:
                        jw5Var.v();
                        zucVar.presentFragment(new nxc());
                        break;
                    case 2:
                        jw5Var.v();
                        zucVar.presentFragment(new jzc());
                        break;
                    default:
                        jw5Var.v();
                        zuc.M0(zucVar.getParentActivity(), zucVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        mpa simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(hl.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                cpa cpaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                mpa menuOverlay = cpaVar.getMenuOverlay();
                if (menuOverlay != null && kpaVar.getParent() == cpaVar.d) {
                    menuOverlay.e(cpaVar, kpaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new cx0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: ltc
                        public final /* synthetic */ zuc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            mtc mtcVar3 = mtcVar2;
                            zuc zucVar = this.b;
                            switch (b5) {
                                case 0:
                                    zucVar.Y0.remove(mtcVar3);
                                    break;
                                default:
                                    zucVar.Y0.remove(mtcVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: ltc
            public final /* synthetic */ zuc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                mtc mtcVar3 = mtcVar2;
                zuc zucVar = this.b;
                switch (b5) {
                    case 0:
                        zucVar.Y0.remove(mtcVar3);
                        break;
                    default:
                        zucVar.Y0.remove(mtcVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void y0() {
        n01.u(getParentActivity(), c.D(this.currentAccount).j);
    }

    public final void z0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = h55.c(this.currentAccount).b();
        if (b == null || b.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            g55 g55Var = new g55();
            g55Var.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = g55Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = b.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            K0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }
}
