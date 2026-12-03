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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class xwc extends mfc implements zr7 {
    public static Typeface d1;
    public LinearLayout A0;
    public un B0;
    public un C0;
    public ixc D0;
    public View E;
    public owc E0;
    public pvb F;
    public float F0;
    public boolean G;
    public float G0;
    public kub H0;
    public float I0;
    public a61 J0;
    public a61 K0;
    public b L0;
    public g65 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public uvc S;
    public ValueAnimator S0;
    public iwc T;
    public FrameLayout U;
    public hra U0;
    public TextView V;
    public t49 V0;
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
    public z0d c0;
    public en3 c1;
    public boolean d0;
    public lwc e;
    public jwc f;
    public ma6 f0;
    public jwc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public uoc m0;
    public mwc n;
    public FrameLayout n0;
    public szc o0;
    public dzc p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public uvc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public is1 x0;
    public FrameLayout y;
    public twc y0;
    public final opa w = new opa((Object) this, (byte) 17);
    public final iv3 x = new iv3(this, 3);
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
    public final fvc e0 = new fvc(this, 5);
    public int k0 = 0;
    public String q0 = "";
    public final pfc[] z0 = new pfc[2];
    public final fvc O0 = new fvc(this, 6);
    public final fvc T0 = new fvc(this, 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [voc, xvc] */
    public static void L0(Context context, int i, TL_wallet.walletTransaction wallettransaction, kic kicVar, iic iicVar, byte[] bArr, xl1 xl1Var, rtb rtbVar) {
        TL_wallet.nftItem nftitem;
        lp7[] lp7VarArr;
        View[] viewArr;
        iic iicVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                p0b p0bVar = new p0b(context, i, 0L, rtbVar, null);
                p0bVar.Z2 = wallettransaction;
                gy7 c = gy7.c(wallettransaction);
                p0bVar.W1.setStatusPill(c != null ? c.e() : null);
                p0bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                p0bVar.show();
                return;
            }
        }
        lp7[] lp7VarArr2 = new lp7[1];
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
        if (kicVar == null && xl1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? xvcVar = new xvc(context, rtbVar, arrayList, H, i, rect, viewArr);
            xvcVar.setPosition(i2);
            lp7VarArr = lp7VarArr2;
            xvcVar.setAdapter(new yvc(arrayList, context, rtbVar, rect, i, lp7VarArr2));
            iicVar2 = iicVar;
            k0 = xvcVar;
        } else {
            lp7VarArr = lp7VarArr2;
            viewArr = viewArr2;
            iicVar2 = iicVar;
            k0 = k0(context, i, wallettransaction, kicVar, iicVar, bArr, xl1Var, rtbVar, lp7VarArr, false);
        }
        lp7[] lp7VarArr3 = lp7VarArr;
        zvc zvcVar = new zvc(context, k0, rtbVar, k0, viewArr, context);
        lp7VarArr3[0] = zvcVar;
        if ((k0 instanceof voc) && iicVar2 != null) {
            zvcVar.n(new imc(iicVar2, wallettransaction, (byte) 16));
        }
        lp7VarArr3[0].r0(kicVar != null);
        lp7 lp7Var = lp7VarArr3[0];
        lp7Var.R0 = false;
        lp7Var.show();
    }

    public static void N0(Context context, rtb rtbVar) {
        ky0 h = cn9.h(1, rtbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ol.M(16.0f);
        int i = wtb.h5;
        Drawable b0 = wtb.b0(M, wtb.v0(i, rtbVar));
        qub M2 = uub.M(i);
        frameLayout.setBackground(b0);
        uub.j(frameLayout, b0, M2, null, rtbVar);
        frameLayout.setPadding(ol.M(36.0f), 0, ol.M(36.0f), ol.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, sye.c(-2.0f, -1));
        linearLayout.addView(new eyc(ds7.p2, context, false), sye.t(ds7.p2, ds7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131742733, null));
        uub.X(textView, wtb.j5, rtbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(ol.o1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = np8.m(linearLayout, textView, sye.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(of6.M0(2131742732, null));
        int i2 = wtb.z6;
        uub.X(m, i2, rtbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(ol.M(1.0f), 1.0f);
        linearLayout.addView(m, sye.t(-1, -2, 1, 0, 0, 0, 24));
        qwc qwcVar = new qwc(context, rtbVar);
        qwcVar.setPadding(ol.M(0.0f), ol.M(8.0f), ol.M(0.0f), ol.M(8.0f));
        qwcVar.a(R.drawable.wallet_learn_instant, of6.M0(2131742636, null), of6.M0(2131742635, null));
        linearLayout.addView(qwcVar, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        qwc qwcVar2 = new qwc(context, rtbVar);
        qwcVar2.setPadding(ol.M(0.0f), ol.M(8.0f), ol.M(0.0f), ol.M(8.0f));
        qwcVar2.a(R.drawable.wallet_learn_fees, of6.M0(2131742704, null), of6.M0(2131742703, null));
        linearLayout.addView(qwcVar2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        qwc qwcVar3 = new qwc(context, rtbVar);
        qwcVar3.setPadding(ol.M(0.0f), ol.M(8.0f), ol.M(0.0f), ol.M(8.0f));
        qwcVar3.a(R.drawable.wallet_learn_verified, of6.M0(2131742819, null), of6.M0(2131742818, null));
        linearLayout.addView(qwcVar3, sye.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        a61 i3 = ttb.i(24, rtbVar, context, true);
        i3.setText(of6.M0(2131742737, null));
        linearLayout.addView(i3, sye.t(-1, 48, 1, 0, 0, 0, 0));
        d5f.b(i3, 0.02f, 1.1f);
        ma6 ma6Var = new ma6(context, null);
        uub.X(ma6Var, i2, rtbVar);
        ma6Var.setTextSize(1, 13.0f);
        ma6Var.setGravity(17);
        ma6Var.setText(Y0(of6.M0(2131742564, null), wtb.Xc, rtbVar, new yg1(context, (byte) 26)));
        linearLayout.addView(ma6Var, sye.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        ky0[] ky0VarArr = {h};
        ky0VarArr[0].n0(true);
        ky0VarArr[0].F();
        i3.setOnClickListener(new g5(ky0VarArr, (byte) 9));
        ky0VarArr[0].show();
    }

    public static void O0(int i, rtb rtbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            P0(context, i, y, true, null, rtbVar);
        }
    }

    public static void P0(Context context, final int i, String str, final boolean z, final ab8 ab8Var, final rtb rtbVar) {
        final ky0 ky0Var = new ky0(1, rtbVar, context, false);
        ky0Var.o0(-12207881);
        ky0Var.H(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new wwc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, sye.f(-2.0f, -1, 55, ol.M(12.0f), ol.M(30.0f), ol.M(12.0f), ol.M(12.0f) + ol.n));
        vwc vwcVar = new vwc(context, str);
        if (!z) {
            vwcVar.b.setText(of6.M0(2131746214, null));
        }
        linearLayout.addView(vwcVar, sye.r(ds7.K4, ds7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131742658, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(ol.M(1.0f), 1.0f);
        linearLayout.addView(textView, sye.t(-1, -2, 1, 24, 0, 24, 20));
        final a61 a61Var = new a61(null, context, true);
        a61Var.setRoundRadius(24);
        a61Var.setColor(-1);
        a61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new mo2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131742817, null));
        } else {
            mo2 mo2Var = new mo2(R.drawable.mini_gram_24, 0);
            mo2Var.c(ol.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) of6.M0(2131742634, null));
        }
        a61Var.setText(spannableStringBuilder);
        linearLayout.addView(a61Var, sye.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            a61Var.setVisibility(ab8Var != null ? 0 : 8);
        }
        View k = ig4.k(context, R.drawable.ic_close_white);
        k.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        k.setContentDescription(of6.M0(2131751998, null));
        d5f.a(k);
        frameLayout.addView(k, sye.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        ky0Var.N = frameLayout;
        ky0Var.w = true;
        ky0Var.t0 = false;
        ky0Var.u0 = false;
        ky0Var.H(-12207881);
        k.setOnClickListener(new yg(ky0Var, (byte) 7));
        vwcVar.f = new nw2(str, b);
        ky0Var.show();
        ky0Var.t0(-12207881);
        ol.p3(ky0Var, -12207881, false, null);
        ol.j3(ky0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && ky0Var.getWindow() != null) {
            ky0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        a61Var.setOnClickListener(new View.OnClickListener() { // from class: hvc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                ky0 ky0Var2 = ky0Var;
                if (!z2) {
                    ky0Var2.dismiss();
                    ab8Var.run();
                    return;
                }
                a61 a61Var2 = a61Var;
                if (a61Var2.R) {
                    return;
                }
                a61Var2.setLoading(true);
                nvc nvcVar = new nvc(a61Var2, ky0Var2, rtbVar, (byte) 0);
                int i2 = i;
                c D = c.D(i2);
                D.D0(new ihc(i2, nvcVar, D));
            }
        });
    }

    public static SpannableStringBuilder Y0(String str, int i, rtb rtbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new ih1(i, rtbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void g1(pfc pfcVar, boolean z) {
        boolean canScrollVertically = pfcVar.canScrollVertically(-1);
        pfcVar.g3.O(z);
        pfcVar.c0();
        if (canScrollVertically) {
            return;
        }
        pfcVar.f3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x03d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x054c  */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout k0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, kic kicVar, iic iicVar, byte[] bArr, xl1 xl1Var, rtb rtbVar, lp7[] lp7VarArr, boolean z) {
        byte b;
        String y;
        String str;
        awc awcVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        dpb dpbVar;
        SpannableString[] spannableStringArr;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        bwc bwcVar;
        int i3;
        dwc dwcVar;
        final lp7[] lp7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        float f2;
        final rtb rtbVar2 = rtbVar;
        boolean z2 = kicVar != null;
        final ?? j = cn9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, sye.o(-1, 56));
        int i4 = wtb.G6;
        wtb.v0(i4, rtbVar2);
        int i5 = wtb.i6;
        int v0 = wtb.v0(i5, rtbVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView3, i4, rtbVar2, mode);
        eg0 f0 = wtb.f0(v0, 1, -1);
        qub M = uub.M(i5);
        imageView3.setBackground(f0);
        uub.j(imageView3, f0, null, M, rtbVar2);
        imageView3.setContentDescription(of6.M0(2131751998, null));
        frameLayout.addView(imageView3, sye.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        uub.s(imageView4, i4, rtbVar2, mode);
        eg0 f02 = wtb.f0(v0, 1, -1);
        qub M2 = uub.M(i5);
        imageView4.setBackground(f02);
        uub.j(imageView4, f02, null, M2, rtbVar2);
        imageView4.setContentDescription(of6.M0(2131754834, null));
        imageView4.setVisibility(kicVar != null ? 8 : 0);
        frameLayout.addView(imageView4, sye.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, sye.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        eyc eycVar = new eyc(ds7.E1, context, z);
        eycVar.setTag(eyc.class);
        linearLayout2.addView(eycVar, sye.t(ds7.E1, ds7.E1, 1, 0, 0, 0, -8));
        awc awcVar2 = new awc(context);
        awcVar2.setSingleLine(true);
        awcVar2.setGravity(17);
        awcVar2.setIncludeFontPadding(false);
        awcVar2.setTextSize(1, 40.0f);
        awcVar2.setTypeface(ol.o());
        linearLayout2.addView(awcVar2, sye.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = wtb.z6;
        uub.X(textView2, i6, rtbVar2);
        linearLayout2.addView(textView2, sye.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(wtb.L(ol.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, sye.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, sye.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(of6.M0(2131742717, null));
            ig4.w(textView3, i4, rtbVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, sye.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            af0 af0Var = new af0(context);
            af0Var.setRoundRadius(ol.M(12.0f));
            af0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            uub.x(af0Var, mutate, i6, rtbVar2, mode);
            cr5 c = gn2.c(nftitem, false);
            if (c != null) {
                af0Var.n(c, "120_120", mutate, nftitem);
            } else {
                af0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(af0Var, sye.r(ds7.E1, ds7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? of6.M0(2131742813, null) : nftitem.name);
            ig4.w(textView4, i4, rtbVar2, 1, 17.0f);
            b = 17;
            textView4.setGravity(17);
            linearLayout2.addView(textView4, sye.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            if (wallettransaction.incoming) {
                y = c.D(i).y();
            } else {
                TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
                if (walletTransactionPeer == null) {
                    str = null;
                    if (kicVar == null) {
                        float f3 = 15.0f;
                        if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                            f = 11.0f;
                            if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                                kva kvaVar = new kva(rtbVar2, context, false);
                                kvaVar.r = false;
                                kvaVar.setTextSize(1, 15.0f);
                                uub.X(kvaVar, i4, rtbVar2);
                                StringBuilder sb = new StringBuilder(25);
                                int i7 = 0;
                                while (true) {
                                    f2 = f3;
                                    if (i7 >= 25) {
                                        break;
                                    }
                                    sb.append("a");
                                    i7++;
                                    f3 = f2;
                                }
                                SpannableString spannableString = new SpannableString(sb.toString());
                                osb osbVar = new osb();
                                osbVar.a |= 256;
                                spannableString.setSpan(new psb(osbVar, 0), 0, spannableString.length(), 33);
                                kvaVar.setText(spannableString);
                                r77 r77Var = new r77(0, false, false, null);
                                r77Var.x = false;
                                r77Var.w = Integer.valueOf(wtb.v0(wtb.am, rtbVar2));
                                kvaVar.setBackground(r77Var);
                                kvaVar.setPadding(ol.M(19.0f), ol.M(6.0f), ol.M(f2), ol.M(11.0f));
                                linearLayout2.addView(kvaVar, sye.t(-2, -2, 1, 32, 15, 32, 0));
                                d5f.a(kvaVar);
                                i2 = 1;
                                awcVar = awcVar2;
                                textView = textView2;
                                imageView = imageView4;
                                b = 17;
                                rtbVar2 = rtbVar;
                                kvaVar.setOnClickListener(new k83(new boolean[]{false}, lp7VarArr, rtbVar, kvaVar, wallettransaction, i, str));
                                SpannableString[] spannableStringArr2 = new SpannableString[i2];
                                TextView[] textViewArr2 = new TextView[i2];
                                dpb dpbVar2 = new dpb(context, rtbVar2);
                                j.addView(dpbVar2, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                                String[] strArr2 = {wallettransaction.comment};
                                final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                                if (kicVar == null) {
                                    final FrameLayout frameLayout3 = new FrameLayout(context);
                                    int M3 = ol.M(22.0f);
                                    int M4 = ol.M(22.0f);
                                    int i8 = wtb.a7;
                                    ShapeDrawable c0 = wtb.c0(M3, M4, wtb.v0(i8, rtbVar2));
                                    qub M5 = uub.M(i8);
                                    frameLayout3.setBackground(c0);
                                    uub.j(frameLayout3, c0, M5, null, rtbVar2);
                                    final imc imcVar = new imc(textViewArr2, spannableStringArr2, b);
                                    final Runnable[] runnableArr = new Runnable[1];
                                    final xk0 xk0Var = new xk0(runnableArr, textViewArr2, i, rtbVar, wallettransaction, strArr2, zArr2, bArr);
                                    dpbVar = dpbVar2;
                                    textViewArr = textViewArr2;
                                    wallettransaction2 = wallettransaction;
                                    bwc bwcVar2 = new bwc(context, rtbVar);
                                    bwcVar2.setHint(of6.M0(2131742676, null));
                                    bwcVar2.setText(strArr2[0]);
                                    bwcVar2.setPadding(ol.M(16.0f), ol.M(f), ol.M(64.0f), ol.M(12.0f));
                                    int i9 = wtb.G6;
                                    uub.X(bwcVar2, i9, rtbVar);
                                    qub K = uub.K(0.65f, i9);
                                    spannableStringArr = spannableStringArr2;
                                    uub.n(bwcVar2, 1, K.a, -1, 2, K.d, rtbVar);
                                    rtbVar2 = rtbVar;
                                    bwcVar2.setMaxLines(4);
                                    frameLayout3.addView(bwcVar2, sye.d(-1, -2.0f, ds7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                    bwcVar2.addTextChangedListener(new cwc(strArr2, imcVar, runnableArr, xk0Var));
                                    if (wallettransaction2.nft != null || bArr == null) {
                                        zArr = zArr2;
                                        strArr = strArr2;
                                        viewGroup = frameLayout3;
                                        r1 = j;
                                        bwcVar = bwcVar2;
                                        imageView2 = imageView3;
                                    } else {
                                        FrameLayout frameLayout4 = new FrameLayout(context);
                                        d5f.a(frameLayout4);
                                        final ImageView imageView6 = new ImageView(context);
                                        frameLayout4.addView(imageView6, sye.c(-1.0f, -1));
                                        imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                        uub.s(imageView6, zArr2[0] ? wtb.Fi : wtb.z6, rtbVar2, PorterDuff.Mode.SRC_IN);
                                        imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                        int i10 = wtb.i6;
                                        strArr = strArr2;
                                        eg0 f03 = wtb.f0(wtb.v0(i10, rtbVar2), 1, -1);
                                        qub M6 = uub.M(i10);
                                        imageView6.setBackground(f03);
                                        uub.j(imageView6, f03, null, M6, rtbVar2);
                                        final ek5[] ek5VarArr = new ek5[1];
                                        bwcVar = bwcVar2;
                                        imageView2 = imageView3;
                                        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: pvc
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                boolean[] zArr3 = zArr2;
                                                zArr3[0] = !zArr3[0];
                                                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                                duration.addUpdateListener(new p91(imageView6, new AtomicBoolean(), zArr3, rtbVar2, (byte) 1));
                                                duration.setInterpolator(j63.h);
                                                duration.setDuration(420L);
                                                duration.start();
                                                ek5[] ek5VarArr2 = ek5VarArr;
                                                ek5 ek5Var = ek5VarArr2[0];
                                                if (ek5Var != null) {
                                                    ek5Var.f(true);
                                                    ek5VarArr2[0] = null;
                                                }
                                                LinearLayout linearLayout3 = j;
                                                if (linearLayout3.getParent() instanceof FrameLayout) {
                                                    FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                    ek5 ek5Var2 = new ek5(context, 3);
                                                    ek5VarArr2[0] = ek5Var2;
                                                    ek5Var2.s();
                                                    ek5Var2.setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
                                                    ek5Var2.u(of6.M0(zArr3[0] ? 2131742664 : 2131742659, null));
                                                    ek5Var2.setTranslationY(-(ol.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                    ek5Var2.p(1.0f, -ol.M(26.0f));
                                                    ek5Var2.r(20.0f);
                                                    ek5Var2.t(ol.M(12.0f), ol.M(4.0f), wtb.p1(0.25f, -16777216));
                                                    frameLayout5.addView(ek5Var2, sye.e(-1, ds7.d3, 87));
                                                    ek5Var2.w();
                                                    ek5Var2.r0 = new bh(ek5Var2, (byte) 10);
                                                }
                                                if (TextUtils.isEmpty(strArr[0])) {
                                                    return;
                                                }
                                                imcVar.run();
                                                Runnable[] runnableArr2 = runnableArr;
                                                Runnable runnable = runnableArr2[0];
                                                if (runnable != null) {
                                                    runnable.run();
                                                    runnableArr2[0] = null;
                                                }
                                                xk0 xk0Var2 = xk0Var;
                                                ol.r(xk0Var2);
                                                ol.e3(xk0Var2, 1000L);
                                            }
                                        };
                                        zArr = zArr2;
                                        r1 = j;
                                        viewGroup = frameLayout3;
                                        rtbVar2 = rtbVar2;
                                        frameLayout4.setOnClickListener(onClickListener);
                                        viewGroup.addView(frameLayout4, sye.e(44, 44, 85));
                                    }
                                    r1.addView(viewGroup, sye.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                    linearLayout = r1;
                                } else {
                                    dpbVar = dpbVar2;
                                    spannableStringArr = spannableStringArr2;
                                    linearLayout = j;
                                    strArr = strArr2;
                                    zArr = zArr2;
                                    imageView2 = imageView3;
                                    textViewArr = textViewArr2;
                                    wallettransaction2 = wallettransaction;
                                    bwcVar = null;
                                }
                                a61 i11 = ttb.i(24, rtbVar2, context, true);
                                i11.setText(of6.M0(2131747545, null));
                                linearLayout.addView(i11, sye.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                                final byte b2 = 0;
                                TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                                vj5 vj5Var = new vj5(linearLayout, awcVar, textView, lp7VarArr, rtbVar2, i, dpbVar, kicVar, context, textViewArr, spannableStringArr, (byte) 1);
                                LinearLayout linearLayout3 = linearLayout;
                                linearLayout3.setTag(new imc(vj5Var, wallettransactionArr, (byte) 18));
                                vj5Var.a(wallettransaction2);
                                if (z2) {
                                    i3 = i;
                                    dwc dwcVar2 = new dwc(i3, wallettransactionArr, vj5Var);
                                    if (wallettransaction2.preview) {
                                        c D = c.D(i3);
                                        String str2 = wallettransaction2.id;
                                        br7 br7Var = new br7((Object) wallettransaction2, (Object) vj5Var, (Object) wallettransactionArr, (byte) 14);
                                        HashMap hashMap = D.N;
                                        b bVar = D.n;
                                        if (bVar != null) {
                                            ArrayList arrayList = bVar.c;
                                            int size = arrayList.size();
                                            int i12 = 0;
                                            while (i12 < size) {
                                                Object obj = arrayList.get(i12);
                                                i12++;
                                                TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                                if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                    br7Var.a(wallettransaction3);
                                                    break;
                                                }
                                            }
                                        }
                                        if (hashMap.get(str2) != null) {
                                            br7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                        } else {
                                            TL_wallet.getTransactionsByIDs gettransactionsbyids = new TL_wallet.getTransactionsByIDs();
                                            gettransactionsbyids.id.add(str2);
                                            ConnectionsManager.getInstance(D.a).sendRequestTyped(gettransactionsbyids, new pc(b2), new p((Object) D, (Object) br7Var, (Object) str2, (byte) 15));
                                        }
                                    }
                                    dwcVar = dwcVar2;
                                } else {
                                    i3 = i;
                                    dwcVar = null;
                                }
                                boolean[] zArr3 = zArr;
                                String[] strArr3 = strArr;
                                linearLayout3.addOnAttachStateChangeListener(new ewc(vj5Var, wallettransactionArr, dwcVar, i3, iicVar, lp7VarArr, strArr3, zArr3));
                                if (kicVar == null) {
                                    TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                    i11.setText(of6.V(null, null, 2131742638, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? of6.M0(2131742813, null) : wallettransaction2.nft.name : c.w(Math.abs(wallettransaction2.amount), false)));
                                    lp7VarArr2 = lp7VarArr;
                                    i11.setOnClickListener(new s95(i11, bwcVar, kicVar, strArr3, zArr3, lp7VarArr2, rtbVar, (byte) 2));
                                } else {
                                    lp7VarArr2 = lp7VarArr;
                                    if (xl1Var != null) {
                                        i11.setText(of6.M0(2131742677, null));
                                        i11.setOnClickListener(new znb(xl1Var, lp7VarArr2, (byte) 19));
                                    } else {
                                        i11.setOnClickListener(new View.OnClickListener() { // from class: ovc
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                byte b3 = b2;
                                                lp7[] lp7VarArr3 = lp7VarArr2;
                                                switch (b3) {
                                                    case 0:
                                                        lp7VarArr3[0].dismiss();
                                                        break;
                                                    default:
                                                        lp7VarArr3[0].dismiss();
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                }
                                final byte b3 = 1;
                                imageView2.setOnClickListener(new View.OnClickListener() { // from class: ovc
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        byte b32 = b3;
                                        lp7[] lp7VarArr3 = lp7VarArr2;
                                        switch (b32) {
                                            case 0:
                                                lp7VarArr3[0].dismiss();
                                                break;
                                            default:
                                                lp7VarArr3[0].dismiss();
                                                break;
                                        }
                                    }
                                });
                                ImageView imageView7 = imageView;
                                imageView7.setOnClickListener(new ie(lp7VarArr2, rtbVar, imageView7, i, wallettransactionArr, context, (byte) 5));
                                return linearLayout3;
                            }
                        } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                            f = 11.0f;
                        } else {
                            kva kvaVar2 = new kva(context);
                            kvaVar2.setTextSize(1, 15.0f);
                            uub.X(kvaVar2, i4, rtbVar2);
                            f = 11.0f;
                            kvaVar2.setText(sx3.m(wallettransaction.comment, kvaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                            kvaVar2.setTextIsSelectable(true);
                            r77 r77Var2 = new r77(0, false, false, null);
                            r77Var2.x = false;
                            r77Var2.w = Integer.valueOf(wtb.v0(wtb.am, rtbVar2));
                            kvaVar2.setBackground(r77Var2);
                            kvaVar2.setPadding(ol.M(19.0f), ol.M(9.0f), ol.M(15.0f), ol.M(8.0f));
                            linearLayout2.addView(kvaVar2, sye.t(-2, -2, 1, 32, 16, 32, 0));
                        }
                        awcVar = awcVar2;
                        textView = textView2;
                        imageView = imageView4;
                        b = 17;
                    } else {
                        awcVar = awcVar2;
                        textView = textView2;
                        imageView = imageView4;
                        f = 11.0f;
                    }
                    i2 = 1;
                    SpannableString[] spannableStringArr22 = new SpannableString[i2];
                    TextView[] textViewArr22 = new TextView[i2];
                    dpb dpbVar22 = new dpb(context, rtbVar2);
                    j.addView(dpbVar22, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                    String[] strArr22 = {wallettransaction.comment};
                    final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                    if (kicVar == null) {
                    }
                    a61 i112 = ttb.i(24, rtbVar2, context, true);
                    i112.setText(of6.M0(2131747545, null));
                    linearLayout.addView(i112, sye.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                    final byte b22 = 0;
                    TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                    vj5 vj5Var2 = new vj5(linearLayout, awcVar, textView, lp7VarArr, rtbVar2, i, dpbVar, kicVar, context, textViewArr, spannableStringArr, (byte) 1);
                    LinearLayout linearLayout32 = linearLayout;
                    linearLayout32.setTag(new imc(vj5Var2, wallettransactionArr2, (byte) 18));
                    vj5Var2.a(wallettransaction2);
                    if (z2) {
                    }
                    boolean[] zArr32 = zArr;
                    String[] strArr32 = strArr;
                    linearLayout32.addOnAttachStateChangeListener(new ewc(vj5Var2, wallettransactionArr2, dwcVar, i3, iicVar, lp7VarArr, strArr32, zArr32));
                    if (kicVar == null) {
                    }
                    final byte b32 = 1;
                    imageView2.setOnClickListener(new View.OnClickListener() { // from class: ovc
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b322 = b32;
                            lp7[] lp7VarArr3 = lp7VarArr2;
                            switch (b322) {
                                case 0:
                                    lp7VarArr3[0].dismiss();
                                    break;
                                default:
                                    lp7VarArr3[0].dismiss();
                                    break;
                            }
                        }
                    });
                    ImageView imageView72 = imageView;
                    imageView72.setOnClickListener(new ie(lp7VarArr2, rtbVar, imageView72, i, wallettransactionArr2, context, (byte) 5));
                    return linearLayout32;
                }
                y = walletTransactionPeer.address;
            }
            str = y;
            if (kicVar == null) {
            }
            i2 = 1;
            SpannableString[] spannableStringArr222 = new SpannableString[i2];
            TextView[] textViewArr222 = new TextView[i2];
            dpb dpbVar222 = new dpb(context, rtbVar2);
            j.addView(dpbVar222, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
            String[] strArr222 = {wallettransaction.comment};
            final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
            if (kicVar == null) {
            }
            a61 i1122 = ttb.i(24, rtbVar2, context, true);
            i1122.setText(of6.M0(2131747545, null));
            linearLayout.addView(i1122, sye.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
            final byte b222 = 0;
            TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
            vj5 vj5Var22 = new vj5(linearLayout, awcVar, textView, lp7VarArr, rtbVar2, i, dpbVar, kicVar, context, textViewArr, spannableStringArr, (byte) 1);
            LinearLayout linearLayout322 = linearLayout;
            linearLayout322.setTag(new imc(vj5Var22, wallettransactionArr22, (byte) 18));
            vj5Var22.a(wallettransaction2);
            if (z2) {
            }
            boolean[] zArr322 = zArr;
            String[] strArr322 = strArr;
            linearLayout322.addOnAttachStateChangeListener(new ewc(vj5Var22, wallettransactionArr22, dwcVar, i3, iicVar, lp7VarArr, strArr322, zArr322));
            if (kicVar == null) {
            }
            final byte b322 = 1;
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: ovc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b3222 = b322;
                    lp7[] lp7VarArr3 = lp7VarArr2;
                    switch (b3222) {
                        case 0:
                            lp7VarArr3[0].dismiss();
                            break;
                        default:
                            lp7VarArr3[0].dismiss();
                            break;
                    }
                }
            });
            ImageView imageView722 = imageView;
            imageView722.setOnClickListener(new ie(lp7VarArr2, rtbVar, imageView722, i, wallettransactionArr22, context, (byte) 5));
            return linearLayout322;
        }
        b = 17;
        if (wallettransaction.incoming) {
        }
        str = y;
        if (kicVar == null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr2222 = new SpannableString[i2];
        TextView[] textViewArr2222 = new TextView[i2];
        dpb dpbVar2222 = new dpb(context, rtbVar2);
        j.addView(dpbVar2222, sye.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr2222 = {wallettransaction.comment};
        final boolean[] zArr2222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (kicVar == null) {
        }
        a61 i11222 = ttb.i(24, rtbVar2, context, true);
        i11222.setText(of6.M0(2131747545, null));
        linearLayout.addView(i11222, sye.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b2222 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr222 = {wallettransaction2};
        vj5 vj5Var222 = new vj5(linearLayout, awcVar, textView, lp7VarArr, rtbVar2, i, dpbVar, kicVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout3222 = linearLayout;
        linearLayout3222.setTag(new imc(vj5Var222, wallettransactionArr222, (byte) 18));
        vj5Var222.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr3222 = zArr;
        String[] strArr3222 = strArr;
        linearLayout3222.addOnAttachStateChangeListener(new ewc(vj5Var222, wallettransactionArr222, dwcVar, i3, iicVar, lp7VarArr, strArr3222, zArr3222));
        if (kicVar == null) {
        }
        final byte b3222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: ovc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32222 = b3222;
                lp7[] lp7VarArr3 = lp7VarArr2;
                switch (b32222) {
                    case 0:
                        lp7VarArr3[0].dismiss();
                        break;
                    default:
                        lp7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView7222 = imageView;
        imageView7222.setOnClickListener(new ie(lp7VarArr2, rtbVar, imageView7222, i, wallettransactionArr222, context, (byte) 5));
        return linearLayout3222;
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

    public static Uri n1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (w0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static CharSequence o0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return of6.M0(2131742531, null);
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

    public static String o1(Uri uri) {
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

    public static SpannableStringBuilder p0(int i, long j, rtb rtbVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        mo2 mo2Var = new mo2(R.drawable.wallet_gram_small, 2);
        mo2Var.d = false;
        mo2Var.c(ol.M(16.0f));
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence q = c.D(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new zq4(wtb.z6, rtbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface s0(Context context) {
        Typeface typeface = d1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface o1 = ol.o1("fonts/rmono.ttf");
            d1 = o1;
            return o1;
        }
        nk.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        d1 = build;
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
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && o1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void A0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo b = y65.c(this.currentAccount).b();
        if (b == null || b.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            x65 x65Var = new x65();
            x65Var.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = x65Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = b.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            L0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        String str;
        int i;
        TL_wallet.walletStakingInfo b = y65.c(this.currentAccount).b();
        if (b == null || b.staked <= 0) {
            b1d.h(getParentActivity(), this.currentAccount, getResourceProvider(), new fvc(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        rtb resourceProvider = getResourceProvider();
        fvc fvcVar = new fvc(this, (byte) 10);
        fvc fvcVar2 = new fvc(this, (byte) 11);
        TL_wallet.walletStakingInfo b2 = y65.c(i2).b();
        if (b2 == null) {
            return;
        }
        ky0 i3 = np8.i(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout g = b1d.g(2131742567, resourceProvider, parentActivity);
        frameLayout.addView(g, sye.c(-2.0f, -1));
        dpb dpbVar = new dpb(parentActivity, resourceProvider);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(b1d.e(b1d.d(b2.staked), false));
        CharSequence q = c.D(i2).q(b2.staked, false);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " ≈").append(q);
            spannableStringBuilder.setSpan(new zq4(wtb.z6, resourceProvider), length, spannableStringBuilder.length(), 33);
        }
        dpbVar.g(of6.M0(2131742584, null), spannableStringBuilder, null, null);
        dpbVar.g(of6.M0(2131742587, null), of6.a0(null, null, 2131742593, b1d.b(b2.apr)), null, null);
        g.addView(dpbVar, sye.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (b2.halted) {
            i = 2131742600;
        } else {
            if (!b2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    uub.X(textView, wtb.z6, resourceProvider);
                    textView.setText(str);
                    g.addView(textView, sye.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (b2.halted) {
                    LinearLayout m = wt2.m(parentActivity, 0);
                    g.addView(m, sye.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    a61 a61Var = new a61(resourceProvider, parentActivity, true);
                    a61Var.setRoundRadius(24);
                    int i4 = wtb.nk;
                    a61Var.setColor(wtb.v0(i4, resourceProvider));
                    a61Var.i(b1d.i(wtb.v0(i4, resourceProvider), of6.M0(2131742572, null), false), false, true);
                    a61Var.setOnClickListener(new znb(i3, fvcVar, (byte) 22));
                    m.addView(a61Var, sye.m(1.0f, 0, 48, 0, b2.deposits_closed ? 0 : 5, 0));
                    if (!b2.deposits_closed) {
                        a61 a61Var2 = new a61(resourceProvider, parentActivity, true);
                        a61Var2.setRoundRadius(24);
                        a61Var2.i(b1d.i(wtb.v0(wtb.Fi, resourceProvider), of6.M0(2131742579, null), true), false, true);
                        a61Var2.setOnClickListener(new znb(i3, fvcVar2, (byte) 23));
                        m.addView(a61Var2, sye.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    g.setPadding(g.getPaddingLeft(), g.getPaddingTop(), g.getPaddingRight(), ol.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                uub.s(imageView, wtb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i5 = wtb.i6;
                eg0 f0 = wtb.f0(wtb.v0(i5, resourceProvider), 1, -1);
                qub M = uub.M(i5);
                imageView.setBackground(f0);
                uub.j(imageView, f0, null, M, resourceProvider);
                imageView.setContentDescription(of6.M0(2131751998, null));
                imageView.setOnClickListener(new yg(i3, (byte) 9));
                frameLayout.addView(imageView, sye.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                i3.N = frameLayout;
                i3.show();
            }
            i = 2131742611;
        }
        str = of6.M0(i, null);
        if (str != null) {
        }
        if (b2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        uub.s(imageView2, wtb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i52 = wtb.i6;
        eg0 f02 = wtb.f0(wtb.v0(i52, resourceProvider), 1, -1);
        qub M2 = uub.M(i52);
        imageView2.setBackground(f02);
        uub.j(imageView2, f02, null, M2, resourceProvider);
        imageView2.setContentDescription(of6.M0(2131751998, null));
        imageView2.setOnClickListener(new yg(i3, (byte) 9));
        frameLayout.addView(imageView2, sye.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
        i3.N = frameLayout;
        i3.show();
    }

    public final void C0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void D0() {
        O0(this.currentAccount, getResourceProvider(), getParentActivity());
    }

    public final void E0() {
        c D = c.D(this.currentAccount);
        a61 a61Var = this.K0;
        if (a61Var.R) {
            return;
        }
        a61Var.setLoading(true);
        boolean z = false;
        D.D0(new bb1((Object) D, (Object) new ow9(this, D, (byte) 21), z, z, (byte) 3));
    }

    public final void F0(String str, c cVar, by5 by5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
        a8Var.setText(currencyrate.currency);
        a8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        a8Var.b.setPadding(0, 0, ol.M(equals ? 42.0f : 0.0f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new tz4(cVar, currencyrate, by5Var, (byte) 27));
        linearLayout.addView(a8Var, sye.o(ds7.d3, -2));
    }

    public final void G0(LinearLayout linearLayout, c cVar, by5 by5Var) {
        TL_wallet.currencyRate currencyrate;
        xwc xwcVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                kn4 kn4Var = new kn4(getParentActivity(), getResourceProvider());
                kn4Var.setIsSingleCell(true);
                kn4Var.setViewType(31);
                linearLayout2.addView(kn4Var, sye.o(ds7.d3, -2));
            }
            return;
        }
        r63 r63Var = cVar2.h;
        r63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = r63Var.f();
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
            currencyrate2 = r63.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(r63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    r63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            r63.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
            r63.a(linkedHashSet, yg7.s1(r63Var.a).l4.a0.f);
            r63.c(linkedHashSet, of6.D0().y);
            r63.c(linkedHashSet, of6.D0().z);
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
                F0(g, cVar2, by5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            xwcVar = this;
        } else {
            xwcVar = this;
            linearLayout2.addView(new j8(getParentActivity(), xwcVar.resourceProvider), sye.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                xwcVar.F0(g, cVar, by5Var, linearLayout2, currencyrate8);
            }
            i5++;
            xwcVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void H0(String str) {
        Uri n1 = n1(str);
        String o1 = o1(n1);
        if (o1 != null) {
            int i = this.currentAccount;
            yg7.s1(i).a2().a(o1, null, new gr0(i, (Object) new jvc(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new ba6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(n1)) {
                return;
            }
            ol.d3(new fvc(this, (byte) 17));
        }
    }

    public final void I0() {
        b bVar;
        pfc pfcVar = this.z0[0];
        if (pfcVar == null || !pfcVar.H || (bVar = this.L0) == null || bVar.l || bVar.i || pfcVar.f3.M0() < pfcVar.g3.E.size() - 3) {
            return;
        }
        this.L0.i();
    }

    public final CharSequence J0(int i) {
        un unVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                unVar = this.B0;
                f = 100.0f;
            } else {
                unVar = this.C0;
                f = 50.0f;
            }
            xe6 xe6Var = new xe6(ol.M(f), unVar);
            xe6Var.a(wtb.p1(0.45f, -1), wtb.p1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(xe6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void K0(boolean z) {
        if (y65.c(this.currentAccount).f()) {
            wt2.v(null, 2131742571, b41.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new y0d(z));
        }
    }

    public final void M0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            p0b p0bVar = new p0b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            p0bVar.W2 = nftitem;
            if (this.p0 != null) {
                p0bVar.X2 = new gwc(this, tL_starGiftUnique, nftitem);
                p0bVar.Y2 = new hwc(this, nftitem);
            }
            p0bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(p0bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        rtb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i = wtb.a7;
            int v0 = wtb.v0(i, resourceProvider);
            int i2 = wtb.G6;
            wtb.v0(i2, resourceProvider);
            vvc vvcVar = new vvc(1, resourceProvider, parentActivity, false);
            vvcVar.a0 = i;
            vvcVar.o0(v0);
            vvcVar.H(v0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(ol.M(12.0f), ol.M(28.0f), ol.M(12.0f), ol.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            af0 af0Var = new af0(parentActivity);
            af0Var.setRoundRadius(ol.M(12.0f));
            af0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i3 = wtb.z6;
            uub.x(af0Var, mutate, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
            cr5 c = gn2.c(nftitem, false);
            if (c != null) {
                af0Var.n(c, "120_120", mutate, nftitem);
            } else {
                af0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(af0Var, sye.r(ds7.E1, ds7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? of6.M0(2131742813, null) : nftitem.name);
            ig4.w(textView, i2, resourceProvider, 1, 17.0f);
            int i4 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, sye.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            uub.X(textView2, i3, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, sye.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, sye.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i5 = 0;
            while (i5 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i4);
                int M = ol.M(16.0f);
                int i6 = wtb.d6;
                int v02 = wtb.v0(i6, resourceProvider);
                int i7 = wtb.i6;
                int v03 = wtb.v0(i7, resourceProvider);
                eg0 i0 = wtb.i0(M, M, M, M, v02, v03, v03);
                qub M2 = uub.M(i6);
                qub M3 = uub.M(i7);
                linearLayout3.setBackground(i0);
                uub.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = of6.M0(i5 == 0 ? 2131742539 : 2131742640, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i5 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i8 = wtb.G6;
                uub.s(imageView, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, sye.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                ig4.w(textView3, i8, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, sye.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, sye.m(1.0f, 0, -1, i5 == 0 ? 0 : 4, i5 == 0 ? 4 : 0, 0));
                i5++;
                i4 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                dpb dpbVar = new dpb(parentActivity, resourceProvider);
                int M4 = ol.M(10.0f);
                int i9 = wtb.d6;
                ShapeDrawable b0 = wtb.b0(M4, wtb.v0(i9, resourceProvider));
                qub M5 = uub.M(i9);
                dpbVar.setBackground(b0);
                uub.j(dpbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i10);
                    i10++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    dpbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(dpbVar, sye.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            a61 a61Var = new a61(resourceProvider, parentActivity, true);
            a61Var.setRoundRadius(24);
            a61Var.setText(of6.M0(2131742699, null));
            linearLayout.addView(a61Var, sye.o(-1, 48));
            vvcVar.N = scrollView;
            vvcVar.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new znb(vvcVar, nftitem, (byte) 18));
            linearLayout2.getChildAt(1).setOnClickListener(new fya(parentActivity, (byte) 24));
            a61Var.setOnClickListener(new fya(vvcVar, (byte) 25));
            vvcVar.show();
            vvcVar.H(v0);
            ol.p3(vvcVar, v0, false, null);
        }
    }

    public final void Q0() {
        if (getParentActivity() == null || this.V0 != null || this.U0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.V0 = t49.k(this, this.U0, new sb((byte) 14), new jvc(this, (byte) 3), new fvc(this, (byte) 14));
        }
    }

    public final void R0(boolean z) {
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
        j1();
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        float f = z ? 1.0f : 0.0f;
        boolean z2 = this.t0.isAttachedToWindow() && this.t0.isLaidOut();
        if (z) {
            this.x0.l(false);
        }
        if (!z2 || this.r0 == f) {
            S0(f);
            this.x0.l(false);
        } else {
            this.n0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.r0, f);
            this.s0 = ofFloat;
            ofFloat.setDuration(250L);
            this.s0.setInterpolator(j63.h);
            this.s0.addUpdateListener(new ivc(this, (byte) 0));
            this.s0.addListener(new t7(this, f, (byte) 8));
            this.s0.start();
        }
        if (this.a == null || this.w0 == T0()) {
            return;
        }
        f1(false);
    }

    public final void S0(float f) {
        this.r0 = f;
        this.n0.setAlpha(f);
        i1();
        int round = Math.round(ol.M(46.0f) * f);
        if (this.u0 != round) {
            this.u0 = round;
            h1(0);
            h1(1);
        }
    }

    public final boolean T0() {
        b bVar;
        if (this.l0 || (bVar = this.L0) == null || !bVar.c.isEmpty()) {
            return false;
        }
        b bVar2 = this.L0;
        return !bVar2.l && bVar2.i;
    }

    public final boolean U0() {
        TL_wallet.walletStakingInfo b = y65.c(this.currentAccount).b();
        if (b == null) {
            return false;
        }
        if (b.staked <= 0) {
            return (b.halted || b.deposits_closed) ? false : true;
        }
        return true;
    }

    public final void V0(long j) {
        if (this.a != null) {
            szc szcVar = this.o0;
            if (szcVar != null) {
                szcVar.a();
            }
            if (this.R0 <= 0.0f && u0()) {
                int top = this.a.f3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, j63.h);
                    return;
                }
                return;
            }
            this.a.G0();
            i0(true);
            fvc fvcVar = this.T0;
            ol.r(fvcVar);
            if (j > 0) {
                ol.e3(fvcVar, j + 260);
            }
        }
    }

    public final void W0() {
        this.N0 = false;
        szc szcVar = this.o0;
        if (szcVar != null) {
            szcVar.b(false);
        }
        this.k0 = 0;
        is1 is1Var = this.x0;
        if (is1Var != null) {
            is1Var.setPosition(0);
        }
    }

    public final void X0() {
        this.s = false;
        wa waVar = this.a;
        if (waVar != null) {
            waVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        lwc lwcVar = this.e;
        if (lwcVar != null) {
            lwcVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // mfc
    public final void Z(ArrayList arrayList, kfc kfcVar) {
        c D = c.D(this.currentAccount);
        m1();
        arrayList.add(bec.m(this.S));
        this.h = arrayList.size();
        jwc jwcVar = this.f;
        bec becVar = new bec(-4);
        becVar.c = jwcVar;
        becVar.A = -1;
        becVar.e = true;
        arrayList.add(becVar);
        arrayList.add(bec.m(this.H0));
        boolean z = this.c0 != null && U0();
        this.d0 = z;
        if (z) {
            y65 c = y65.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(bec.m(this.c0));
        }
        boolean T0 = T0();
        this.w0 = T0;
        if (T0) {
            String M0 = of6.M0(2131742636, null);
            String M02 = of6.M0(2131742635, null);
            int i = pwc.b;
            bec L = bec.L(pwc.class);
            L.k = R.drawable.wallet_learn_instant;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = of6.M0(2131742704, null);
            String M04 = of6.M0(2131742703, null);
            bec L2 = bec.L(pwc.class);
            L2.k = R.drawable.wallet_learn_fees;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = of6.M0(2131742819, null);
            String M06 = of6.M0(2131742818, null);
            bec L3 = bec.L(pwc.class);
            L3.k = R.drawable.wallet_learn_verified;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(bec.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(bec.k(this.i0));
            }
            arrayList.add(bec.r(this.t0, true));
        }
        ma6 ma6Var = this.f0;
        if (ma6Var != null) {
            this.h0 = false;
            ma6Var.animate().cancel();
            this.f0.setAlpha(0.0f);
            this.f0.setVisibility(4);
        }
    }

    public final void Z0() {
        c D = c.D(this.currentAccount);
        m1();
        this.K0.setEnabled(D.P() && D.e());
        if (!D.P()) {
            this.B0.setText(J0(0));
            this.C0.setText(J0(1));
            return;
        }
        long A = D.A();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.Z0 == null) {
            this.Z0 = new SpannableString("G");
            lwc lwcVar = this.e;
            lwcVar.getClass();
            ixc ixcVar = new ixc(lwcVar);
            this.D0 = ixcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(ixcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) kxc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) of6.M0(2131749279, null));
        owc owcVar = this.E0;
        if (owcVar == null) {
            owcVar = new owc();
            owcVar.a = -9577217;
            this.E0 = owcVar;
        }
        spannableStringBuilder.setSpan(owcVar, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        un unVar = this.C0;
        if (isEmpty) {
            unVar.setText(J0(1));
        } else {
            unVar.setText(q);
        }
        c1(this.F0);
        y65.c(this.currentAccount).g(false);
        k1();
        g65 g65Var = this.M0;
        if (g65Var != null && !g65Var.h && !g65Var.i && g65Var.m == null) {
            g65Var.e();
        }
        String y = D.y();
        if (TextUtils.isEmpty(y)) {
            return;
        }
        this.e.setCardNumber(n0(y.toUpperCase()));
    }

    @Override // mfc
    public final CharSequence a0() {
        return of6.M0(2131742561, null);
    }

    public final void a1() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        lwc lwcVar = this.e;
        pvb pvbVar = this.F;
        Matrix matrix = this.I;
        if (lwcVar.g(pvbVar, matrix)) {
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
            pvb pvbVar2 = this.F;
            int[] iArr = this.P;
            pvbVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float v = cq1.v(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float S1 = ol.S1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                float[] fArr3 = this.N;
                fArr3[i5] = S1;
                int i6 = i5 + 1;
                fArr3[i6] = ol.S1(fArr2[i6], (fArr[i6] * 0.7826087f) + v, this.F0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            lwc lwcVar2 = this.e;
            Matrix matrix4 = lwcVar2.c;
            Matrix matrix5 = lwcVar2.e;
            Matrix matrix6 = lwcVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!lwcVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    lwcVar2.n = true;
                    lwcVar2.O.invalidate();
                }
            }
            float S12 = ol.S1(1.0f, 1.0952381f, this.F0);
            this.C0.setPivotX(0.0f);
            this.C0.setPivotY(0.0f);
            this.C0.setScaleX(S12);
            this.C0.setScaleY(S12);
        }
    }

    @Override // mfc
    public final void b0(bec becVar, View view) {
        g65 g65Var;
        Object obj = becVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            M0((TL_wallet.nftItem) obj);
            return;
        }
        if (becVar.d == -10001 && (g65Var = this.M0) != null) {
            g65Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            L0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) becVar.H, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void b1() {
        pvb pvbVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.A0 == null || this.E == null || (pvbVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        pvbVar.bringToFront();
        View m = this.a.f3.m(this.h);
        float i = m == null ? this.a.f3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.G0 = i;
        float f2 = this.R0;
        boolean z = f2 > 0.0f || this.Q0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.Q0) * i;
        }
        this.F0 = i;
        e1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + ol.M(24.0f)) * this.F0 : 0.0f;
        float S1 = ol.S1(1.0f, 0.8f, this.F0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(S1);
        this.e.setScaleY(S1);
        this.e.setAlpha(1.0f - Utilities.l(ol.y1(i, 0.75f, 1.0f)));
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
            float M = (ol.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M = my6.d(0.9f - f4, this.e.getHeight(), 2.0f, M);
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
                    ol.r(this.T0);
                    ValueAnimator valueAnimator = this.S0;
                    if (valueAnimator != null) {
                        this.S0 = null;
                        valueAnimator.cancel();
                    }
                    this.Q0 = 0.0f;
                    this.R0 = 0.0f;
                    b1();
                    return;
                }
                width = ol.S1(width, width2, l);
                M = ol.S1(M, y, l);
                f4 = ol.S1(f4, 1.0f, l);
                f3 = ol.S1(f3, 1.0f, l);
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
            ol.C2(this.A0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.A0.layout(0, 0, rect.width(), rect.height());
                a1();
            } else {
                lwc lwcVar = this.e;
                lwcVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = lwcVar.N;
                ol.C2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                hxc hxcVar = lwcVar.P;
                hxcVar.setScaleX(1.0f);
                hxcVar.setScaleY(1.0f);
                lwcVar.F.addView(linearLayout2, lwcVar.Q);
                this.A0.layout(rect.left, rect.top, rect.right, rect.bottom);
                this.e.getClass();
                a1();
            }
            this.F.invalidate();
        }
        c1(i);
        if (this.G) {
            a1();
        }
        float f5 = 1.0f - i;
        this.simpleActionBar.setTitlesAlpha(f5);
        if (this.simpleActionBar.getTitleTextView() != null) {
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-ol.M(8.0f)));
        }
    }

    @Override // mfc
    public final boolean c0(bec becVar, View view) {
        dzc dzcVar;
        if (!(view instanceof ryc) || (dzcVar = this.p0) == null) {
            return false;
        }
        dzcVar.T((ryc) view);
        return true;
    }

    public final void c1(float f) {
        int themedColor = getThemedColor(wtb.G6);
        this.B0.setTextColor(ol.c2(f, -1, themedColor));
        un unVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = lo2.f(fArr[8], syc.p(-7868417, 0, fArr), syc.p(-7868417, 3, fArr));
        }
        unVar.setTextColor(ol.c2(f, i, lo2.o(themedColor, ds7.Y1)));
        ixc ixcVar = this.D0;
        if (ixcVar != null) {
            ixcVar.y = ol.c2(f, -1, getThemedColor(wtb.Fi));
        }
        owc owcVar = this.E0;
        if (owcVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = lo2.f(fArr2[8], syc.p(-9577217, 0, fArr2), syc.p(-9577217, 3, fArr2));
            }
            owcVar.a = lo2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        dzc dzcVar = this.p0;
        return (dzcVar == null || !dzcVar.q0) && super.canBeginSlide();
    }

    @Override // mfc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        X0();
        twc twcVar = this.y0;
        if (twcVar != null) {
            twcVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        pfc[] pfcVarArr = this.z0;
        final byte b = 0;
        pfcVarArr[0] = null;
        byte b2 = 1;
        pfcVarArr[1] = null;
        g65 g65Var = this.M0;
        boolean z = (g65Var == null || g65Var.a.isEmpty()) ? false : true;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        dzc dzcVar = this.p0;
        if (dzcVar != null) {
            dzcVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        sg6 sg6Var = new sg6(this, context);
        sg6Var.addView(createView, sye.c(-1.0f, -1));
        this.fragmentView = sg6Var;
        uub.h(wtb.a7, getResourceProvider(), sg6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        gra E = this.simpleActionBar.E();
        final byte b3 = 2;
        hra a = E.a(2, R.drawable.scan_qr);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: dvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                xwc xwcVar = this.b;
                switch (b4) {
                    case 0:
                        xwcVar.Q0();
                        break;
                    case 1:
                        xwcVar.presentFragment(new odc(6, null));
                        break;
                    case 2:
                        xwcVar.C0();
                        break;
                    case 3:
                        xwcVar.D0();
                        break;
                    default:
                        xwcVar.E0();
                        break;
                }
            }
        });
        hra a2 = E.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new tz4(this, context, a2, (byte) 26));
        uvc uvcVar = new uvc(this, context, b2);
        this.S = uvcVar;
        uvcVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(4.0f));
        iwc iwcVar = new iwc(this, context);
        this.T = iwcVar;
        iwcVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new fvc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(of6.M0(2131742506, null));
        this.U = l0(this.V, new fvc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new fvc(this, b));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new fvc(this, b2));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = l0(textView4, new fvc(this, b3));
        final byte b4 = 3;
        this.c0 = new z0d(context, getResourceProvider(), new fvc(this, b4), new fvc(this, (byte) 4));
        this.S.addView(this.T, sye.c(-2.0f, -1));
        ma6 ma6Var = new ma6(context, null);
        this.f0 = ma6Var;
        this.h0 = false;
        ma6Var.setAlpha(0.0f);
        ma6 ma6Var2 = this.f0;
        int i = wtb.z6;
        uub.X(ma6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Y0(of6.M0(2131742564, null), wtb.Xc, this.resourceProvider, new yg1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, sye.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        jwc jwcVar = new jwc(this, context, b);
        this.g0 = jwcVar;
        jwcVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = wtb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = wtb.i6;
        eg0 Z = wtb.Z(themedColor, wtb.v(themedColor2, getThemedColor(i3)), 16, 16);
        qub M = uub.M(i2);
        qub p = uub.p(i2, i3);
        rtb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        uub.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, sye.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = ol.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new kwc());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.j0.addView(imageView, sye.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        uub.X(textView5, wtb.q7, this.resourceProvider);
        wt2.r(16.0f, 1, 2131742661, textView5, null);
        this.j0.addView(textView5, sye.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b5 = 1;
        this.j0.setOnClickListener(new View.OnClickListener(this) { // from class: dvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b5;
                xwc xwcVar = this.b;
                switch (b42) {
                    case 0:
                        xwcVar.Q0();
                        break;
                    case 1:
                        xwcVar.presentFragment(new odc(6, null));
                        break;
                    case 2:
                        xwcVar.C0();
                        break;
                    case 3:
                        xwcVar.D0();
                        break;
                    default:
                        xwcVar.E0();
                        break;
                }
            }
        });
        d5f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, sye.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, sye.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        pvb pvbVar = new pvb(this, context);
        this.F = pvbVar;
        pvbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        lwc lwcVar = new lwc(this, context);
        this.e = lwcVar;
        lwcVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: dvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                xwc xwcVar = this.b;
                switch (b42) {
                    case 0:
                        xwcVar.Q0();
                        break;
                    case 1:
                        xwcVar.presentFragment(new odc(6, null));
                        break;
                    case 2:
                        xwcVar.C0();
                        break;
                    case 3:
                        xwcVar.D0();
                        break;
                    default:
                        xwcVar.E0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        jwc jwcVar2 = new jwc(this, context, (byte) 1);
        this.f = jwcVar2;
        jwcVar2.setImportantForAccessibility(2);
        mwc mwcVar = new mwc(this, context);
        this.n = mwcVar;
        mwcVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, sye.c(-2.0f, -1));
        sg6Var.addView(this.n, sye.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(lhc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        kub kubVar = new kub((byte) 24, context, this);
        this.H0 = kubVar;
        kubVar.setOrientation(0);
        this.H0.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(12.0f));
        a61 a61Var = new a61(this.resourceProvider, context, true);
        a61Var.setRoundRadius(24);
        this.J0 = a61Var;
        a61Var.setText(of6.M0(2131742841, null));
        this.H0.addView(this.J0, sye.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: dvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                xwc xwcVar = this.b;
                switch (b42) {
                    case 0:
                        xwcVar.Q0();
                        break;
                    case 1:
                        xwcVar.presentFragment(new odc(6, null));
                        break;
                    case 2:
                        xwcVar.C0();
                        break;
                    case 3:
                        xwcVar.D0();
                        break;
                    default:
                        xwcVar.E0();
                        break;
                }
            }
        });
        a61 a61Var2 = new a61(this.resourceProvider, context, true);
        a61Var2.setRoundRadius(24);
        this.K0 = a61Var2;
        a61Var2.setText(of6.M0(2131742639, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        final byte b6 = 4;
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: dvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b6;
                xwc xwcVar = this.b;
                switch (b42) {
                    case 0:
                        xwcVar.Q0();
                        break;
                    case 1:
                        xwcVar.presentFragment(new odc(6, null));
                        break;
                    case 2:
                        xwcVar.C0();
                        break;
                    case 3:
                        xwcVar.D0();
                        break;
                    default:
                        xwcVar.E0();
                        break;
                }
            }
        });
        this.H0.addView(this.K0, sye.m(1.0f, 0, 48, 4, 0, 0));
        d1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        dzc dzcVar2 = new dzc(this, this.e, new pib(this, sg6Var, (byte) 6), null);
        this.p0 = dzcVar2;
        sg6Var.addView(dzcVar2, sye.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new uvc(this, context, b);
        is1 is1Var = new is1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = is1Var;
        is1Var.setAllowDisallowInterceptTouch(false);
        byte b7 = 11;
        this.x0.setAdapter(new yn0(b7, context, this));
        this.glassEngine.c(this.x0);
        uoc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, wtb.G6, i, i3, i2);
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        lm0 l = h0e.l(this.resourceProvider);
        uoc uocVar = this.m0;
        gm0 c = baseSimpleGlass.c.c(uocVar, null, false);
        c.q(l);
        c.s(ol.M(20.0f));
        uocVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(ol.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        szc szcVar = new szc(context, this.m0, this.resourceProvider, new jvc(this, b), new jvc(this, (byte) 1), new jvc(this, b3));
        this.o0 = szcVar;
        szcVar.setClipChildren(false);
        szc szcVar2 = this.o0;
        gm0 c2 = baseSimpleGlass.c.c(szcVar2, null, false);
        c2.q(l);
        c2.s(ol.M(20.0f));
        szcVar2.y = c2;
        szcVar2.invalidate();
        this.n0.addView(this.o0, sye.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        j1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        dzc dzcVar3 = this.p0;
        viewGroup.addView(frameLayout4, dzcVar3 != null ? viewGroup.indexOfChild(dzcVar3) : viewGroup.getChildCount(), sye.e(-1, 40, 48));
        R0(this.l0);
        g65 g65Var2 = this.M0;
        if (g65Var2 != null) {
            this.p0.a0(g65Var2);
        }
        this.a.j(new p6b(this, b7));
        kfc kfcVar = this.a.g3;
        kfcVar.r = false;
        kfcVar.O(false);
        twc twcVar2 = new twc(this);
        this.y0 = twcVar2;
        twcVar2.b(this.a);
        Z0();
        this.L0.i();
        this.simpleActionBar.post(new fvc(this, (byte) 15));
        this.a.post(new fvc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(float[] fArr) {
        float f;
        if (this.J0 == null || this.K0 == null) {
            return;
        }
        float f2 = syc.j(getThemedColor(wtb.a7))[0];
        boolean z = f2 < 0.6f;
        int themedColor = getThemedColor(wtb.Fi);
        float f3 = 0.0f;
        if (fArr != null && fArr.length >= 18) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                int i2 = i << 2;
                float f4 = fArr[i2 + 10];
                iArr[i] = f4 < 0.0f ? themedColor : syc.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
            }
            themedColor = lo2.f(fArr[8], iArr[0], iArr[1]);
        }
        if (z) {
            f3 = f2 + 0.25f;
            f = 1.0f;
        } else {
            f = f2 - 0.2f;
        }
        float[] j = syc.j(themedColor);
        float f5 = j[0];
        if (f5 < f3 || f5 > f) {
            themedColor = (themedColor & (-16777216)) | (syc.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
        }
        if (themedColor != this.W0) {
            this.W0 = themedColor;
            int themedColor2 = lo2.h(themedColor) <= 0.550000011920929d ? getThemedColor(wtb.Ji) : -16777216;
            a61[] a61VarArr = {this.J0, this.K0};
            for (int i3 = 0; i3 < 2; i3++) {
                a61 a61Var = a61VarArr[i3];
                a61Var.setColor(themedColor);
                a61Var.setTextColor(themedColor2);
            }
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wa waVar;
        kfc kfcVar;
        if (i2 == this.currentAccount) {
            if (i == ds7.c4 && this.B0 != null) {
                Z0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == ds7.z3) {
                m1();
                return;
            }
            if (i == ds7.e4) {
                k1();
                return;
            }
            byte b = 0;
            if (i == ds7.q0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        wa waVar2 = this.a;
                        if (waVar2 == null || (kfcVar = waVar2.g3) == null) {
                            return;
                        }
                        kfcVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new pc(b), new z9b(this, (byte) 11));
                return;
            }
            if (i != ds7.d4 || objArr.length <= 0) {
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
            f1(true);
        }
    }

    public final void e1() {
        wa waVar = this.a;
        if (waVar == null || this.e == null) {
            return;
        }
        float b = waVar.E2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
    }

    public final void f1(boolean z) {
        boolean T0 = T0();
        wa waVar = this.a;
        pfc[] pfcVarArr = this.z0;
        if (waVar != null && this.w0 != T0) {
            this.w0 = T0;
            waVar.G0();
            for (pfc pfcVar : pfcVarArr) {
                if (pfcVar != null) {
                    pfcVar.G0();
                }
            }
            this.a.g3.O(false);
            this.a.f3.g1(0, 0);
            this.a.post(new fvc(this, (byte) 16));
        }
        if (T0) {
            return;
        }
        for (pfc pfcVar2 : pfcVarArr) {
            if (pfcVar2 != null) {
                g1(pfcVar2, z);
            }
        }
        uvc uvcVar = this.t0;
        if (uvcVar != null) {
            uvcVar.post(new fvc(this, (byte) 8));
            this.t0.post(new fvc(this, (byte) 9));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1(int i) {
        pfc pfcVar = this.z0[i];
        if (pfcVar != null) {
            wa waVar = this.a;
            int paddingTop = (waVar != null ? waVar.getPaddingTop() : 0) + this.u0 + (i == 1 ? ol.M(4.0f) : 0);
            wa waVar2 = this.a;
            int paddingBottom = (waVar2 != null ? waVar2.getPaddingBottom() : 0) + (i == 1 ? ol.M(12.0f) : 0);
            if (pfcVar.getPaddingTop() == paddingTop && pfcVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = pfcVar.canScrollVertically(-1);
            if (i == 1) {
                pfcVar.setPadding(ol.M(9.0f), paddingTop, ol.M(9.0f), paddingBottom);
            } else {
                pfcVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            pfcVar.f3.g1(0, 0);
        }
    }

    public final void i0(boolean z) {
        ol.r(this.T0);
        float f = z ? 1.0f : 0.0f;
        if (this.R0 == f) {
            return;
        }
        this.R0 = f;
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        b1();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q0, f);
        this.S0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.S0.setInterpolator(z ? new j63(0.05d, 0.7d, 0.1d, 1.0d) : new j63(0.4d, 0.0d, 0.2d, 1.0d));
        this.S0.addUpdateListener(new ivc(this, (byte) 1));
        this.S0.addListener(new jfb(this, (byte) 27));
        this.S0.start();
    }

    public final void i1() {
        uvc uvcVar;
        if (this.n0 != null) {
            boolean v0 = v0();
            if (this.v0 != v0 && (uvcVar = this.t0) != null) {
                this.v0 = v0;
                uvcVar.invalidate();
            }
            View view = t0() ? (View) this.t0.getParent() : null;
            boolean z = view != null && (this.r0 > 0.0f || this.s0 != null);
            this.n0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            ara araVar = this.simpleActionBar;
            int height = araVar != null ? araVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + ol.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + ol.M(2.0f);
                float M = (ol.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.r0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            m0(this.S);
            m0(this.H0);
            m0(this.i0);
            View view3 = this.P0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.P0.getLayoutParams().height = height;
            this.P0.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ara araVar;
        if (this.F == null || (araVar = this.simpleActionBar) == null || !(araVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            ol.C2(this.F);
            this.simpleActionBar.addView(this.F, sye.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new fvc(this, (byte) 16));
    }

    public final void j1() {
        szc szcVar = this.o0;
        if (szcVar == null || this.x0 == null || szcVar.x == 0.0f) {
            return;
        }
        szcVar.x = 0.0f;
        szcVar.c.setVisibility(8);
        szcVar.invalidate();
    }

    public final void k1() {
        wa waVar;
        kfc kfcVar;
        z0d z0dVar;
        y65 c = y65.c(this.currentAccount);
        boolean U0 = U0();
        if (U0 && (z0dVar = this.c0) != null) {
            z0dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        m1();
        if (U0 == this.d0 || (waVar = this.a) == null || (kfcVar = waVar.g3) == null) {
            return;
        }
        kfcVar.O(true);
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ol.M(16.0f), ol.M(14.0f), ol.M(16.0f), ol.M(14.0f));
        int i = wtb.i6;
        eg0 f0 = wtb.f0(getThemedColor(i), 2, -1);
        qub M = uub.M(i);
        rtb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        uub.j(frameLayout, f0, null, M, resourceProvider);
        uub.X(textView, wtb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(19);
        frameLayout.addView(textView, sye.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        uub.s(imageView, wtb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, sye.e(-2, -2, 21));
        frameLayout.setOnClickListener(new bn3(runnable, (byte) 9));
        textView.setDuplicateParentStateEnabled(true);
        d5f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, sye.o(-1, -2));
        return frameLayout;
    }

    public final void l1() {
        y65 c;
        TL_wallet.walletStakingInfo b;
        fvc fvcVar = this.e0;
        ol.r(fvcVar);
        if (this.b0 == null || (b = (c = y65.c(this.currentAccount)).b()) == null || b.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        mo2 mo2Var = new mo2(R.drawable.mini_gram_16, 0);
        mo2Var.d = false;
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
        spannableStringBuilder.setSpan(new zq4(wtb.Fi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int k = c.k();
        this.b0.setText(k > 0 ? of6.V(null, null, 2131742574, spannableStringBuilder, y65.a(k)) : of6.V(null, null, 2131742573, spannableStringBuilder));
        if (k > 0) {
            ol.e3(fvcVar, 1000L);
        }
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

    public final void m1() {
        long j;
        if (this.T == null) {
            return;
        }
        c D = c.D(this.currentAccount);
        boolean z = false;
        boolean z2 = this.T.isAttachedToWindow() && this.T.isLaidOut();
        iwc iwcVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        iwcVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(D.j)) ? false : true, z2);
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
                k65 k65Var = (k65) obj;
                if (!k65Var.e) {
                    long j2 = k65Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.X.setText(q0(2131742698, j));
        }
        this.T.j(this.W, z3, z2);
        long j3 = b3b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.Z.setText(q0(2131742736, j3));
        }
        this.T.j(this.Y, z4, z2);
        TL_wallet.walletStakingInfo b = y65.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z = true;
        }
        l1();
        this.T.j(this.a0, z, z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        t49 t49Var = this.V0;
        if (t49Var != null) {
            if (z) {
                t49Var.e();
            }
            return false;
        }
        szc szcVar = this.o0;
        if (szcVar == null || !szcVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            szcVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        twc twcVar = this.y0;
        if (twcVar != null) {
            twcVar.c();
        }
        wa waVar = this.a;
        if (waVar != null) {
            waVar.G0();
        }
        pfc r0 = r0();
        if (r0 != null) {
            r0.G0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (axc.k0.compareAndSet(false, true)) {
            axc.l0.postRunnable(new yg1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ds7.c4);
        getNotificationCenter().b(this, ds7.z3);
        getNotificationCenter().b(this, ds7.d4);
        getNotificationCenter().b(this, ds7.e4);
        getNotificationCenter().b(this, ds7.q0);
        c D = c.D(this.currentAccount);
        g65 B = D.B();
        this.M0 = B;
        fvc fvcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(fvcVar)) {
            arrayList.add(fvcVar);
        }
        en3 en3Var = this.c1;
        if (en3Var != null) {
            en3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new en3((Object) D, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new pc(b), new z9b(this, (byte) 11));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        t49 t49Var = this.V0;
        if (t49Var != null) {
            t49Var.g();
            ol.C2(this.V0);
            this.V0 = null;
        }
        ol.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dzc dzcVar = this.p0;
        if (dzcVar != null) {
            dzcVar.p();
        }
        lwc lwcVar = this.e;
        if (lwcVar != null) {
            lwcVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        g65 g65Var = this.M0;
        if (g65Var != null) {
            g65Var.d.remove(this.O0);
        }
        X0();
        twc twcVar = this.y0;
        if (twcVar != null) {
            twcVar.b(null);
        }
        getNotificationCenter().n(this, ds7.c4);
        getNotificationCenter().n(this, ds7.z3);
        getNotificationCenter().n(this, ds7.d4);
        getNotificationCenter().n(this, ds7.e4);
        getNotificationCenter().n(this, ds7.q0);
        ol.r(this.e0);
        ol.C2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        en3 en3Var = this.c1;
        if (en3Var != null) {
            en3Var.run();
            this.c1 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (this.t0 != null) {
            h1(0);
            h1(1);
            this.t0.requestLayout();
        }
        ma6 ma6Var = this.f0;
        if (ma6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ma6Var.getLayoutParams();
            layoutParams.bottomMargin = ol.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        t49 t49Var = this.V0;
        if (t49Var != null) {
            t49Var.g();
            ol.C2(this.V0);
            this.V0 = null;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i != 44 || getParentActivity() == null) {
            return;
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            Q0();
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = ol.T2(of6.M0(2131746217, null));
        alertDialog$Builder.j(of6.M0(2131747014, null), new gvc(this));
        alertDialog$Builder.g(of6.M0(2131751729, null), null);
        int i2 = wtb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, wtb.w0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ara araVar = this.simpleActionBar;
        if (araVar != null) {
            araVar.post(new fvc(this, (byte) 15));
        }
        c.D(this.currentAccount).M();
        if (this.M0 != null && c.D(this.currentAccount).P()) {
            this.M0.d();
        }
        Z0();
        if (this.a != null) {
            f1(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            if (this.B0 != null && this.C0 != null && this.e != null) {
                c1(this.F0);
            }
            lwc lwcVar = this.e;
            if (lwcVar != null && this.J0 != null && this.K0 != null) {
                d1(lwcVar.getStickerStyle());
            }
            ma6 ma6Var = this.f0;
            if (ma6Var != null) {
                ma6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            iwc iwcVar = this.T;
            if (iwcVar != null) {
                iwcVar.invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ara araVar = this.simpleActionBar;
        if (araVar != null && araVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(ol.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, sye.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        ara araVar2 = this.simpleActionBar;
        if (araVar2 != null) {
            araVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(ol.M(20.0f));
        }
        getBaseSimpleGlass().o = new js0(this, (byte) 12);
    }

    public final CharSequence q0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        mo2 mo2Var = new mo2(R.drawable.mini_gram_16, 0);
        mo2Var.d = false;
        spannableStringBuilder.setSpan(mo2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new zq4(wtb.Fi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return of6.V(null, null, i, spannableStringBuilder);
    }

    public final pfc r0() {
        if (t0()) {
            is1 is1Var = this.x0;
            View currentView = is1Var == null ? null : is1Var.getCurrentView();
            if (currentView instanceof pfc) {
                return (pfc) currentView;
            }
        }
        return null;
    }

    public final boolean t0() {
        uvc uvcVar;
        if (this.w0 || (uvcVar = this.t0) == null || !uvcVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.t0.getParent();
        wa waVar = this.a;
        return parent == waVar.f3.m(waVar.g3.E.size() - 1);
    }

    public final boolean u0() {
        View m;
        wa waVar = this.a;
        return waVar != null && (m = waVar.f3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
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
        uvc uvcVar = this.t0;
        return uvcVar != null && this.a != null && (uvcVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y0(Context context, hra hraVar, View view) {
        c D = c.D(this.currentAccount);
        final by5 L = by5.L(this, view);
        L.d0(0.0f, -ol.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        by5 M = L.M();
        M.b(R.drawable.ic_ab_back, of6.M0(2131742829, null), new wo1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        lvc lvcVar = new lvc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, sye.o(-1, ds7.U5));
        L.b(R.drawable.wallet_globe, of6.M0(2131742785, null), new tyb((Object) lvcVar, (Object) L, (Object) M, (byte) 23), false);
        a8 B = L.B();
        r63 r63Var = D.h;
        String i = r63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.M0(2131748522, null));
            spannableStringBuilder.setSpan(new xe6(ol.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final lvc lvcVar2 = new lvc(D, new boolean[]{r63Var.f() != null}, B, lvcVar);
        this.Y0.add(lvcVar2);
        lvcVar.run();
        L.b(R.drawable.wallet_lock, of6.M0(2131747371, null), new Runnable(this) { // from class: mvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                by5 by5Var = L;
                xwc xwcVar = this.b;
                xwcVar.getClass();
                switch (b3) {
                    case 0:
                        by5Var.v();
                        xwcVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        by5Var.v();
                        xwcVar.presentFragment(new mzc());
                        break;
                    case 2:
                        by5Var.v();
                        xwcVar.presentFragment(new h1d());
                        break;
                    default:
                        by5Var.v();
                        xwc.N0(xwcVar.getParentActivity(), xwcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, of6.M0(2131742716, null), new Runnable(this) { // from class: mvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                by5 by5Var = L;
                xwc xwcVar = this.b;
                xwcVar.getClass();
                switch (b3) {
                    case 0:
                        by5Var.v();
                        xwcVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        by5Var.v();
                        xwcVar.presentFragment(new mzc());
                        break;
                    case 2:
                        by5Var.v();
                        xwcVar.presentFragment(new h1d());
                        break;
                    default:
                        by5Var.v();
                        xwc.N0(xwcVar.getParentActivity(), xwcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        boolean z = !D.g.d.isEmpty();
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, of6.M0(2131742793, null), new Runnable(this) { // from class: mvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                by5 by5Var = L;
                xwc xwcVar = this.b;
                xwcVar.getClass();
                switch (b32) {
                    case 0:
                        by5Var.v();
                        xwcVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        by5Var.v();
                        xwcVar.presentFragment(new mzc());
                        break;
                    case 2:
                        by5Var.v();
                        xwcVar.presentFragment(new h1d());
                        break;
                    default:
                        by5Var.v();
                        xwc.N0(xwcVar.getParentActivity(), xwcVar.getResourceProvider());
                        break;
                }
            }
        }, z);
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, of6.M0(2131742504, null), new Runnable(this) { // from class: mvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                by5 by5Var = L;
                xwc xwcVar = this.b;
                xwcVar.getClass();
                switch (b32) {
                    case 0:
                        by5Var.v();
                        xwcVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        by5Var.v();
                        xwcVar.presentFragment(new mzc());
                        break;
                    case 2:
                        by5Var.v();
                        xwcVar.presentFragment(new h1d());
                        break;
                    default:
                        by5Var.v();
                        xwc.N0(xwcVar.getParentActivity(), xwcVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        jra simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(ol.M(20.0f));
            ViewGroup viewGroup = L.F;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ara araVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                jra menuOverlay = araVar.getMenuOverlay();
                if (menuOverlay != null && hraVar.getParent() == araVar.d) {
                    menuOverlay.f(araVar, hraVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new zx0(simpleMenuOverlay, b4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: kvc
                        public final /* synthetic */ xwc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            lvc lvcVar3 = lvcVar2;
                            xwc xwcVar = this.b;
                            switch (b5) {
                                case 0:
                                    xwcVar.Y0.remove(lvcVar3);
                                    break;
                                default:
                                    xwcVar.Y0.remove(lvcVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: kvc
            public final /* synthetic */ xwc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                lvc lvcVar3 = lvcVar2;
                xwc xwcVar = this.b;
                switch (b5) {
                    case 0:
                        xwcVar.Y0.remove(lvcVar3);
                        break;
                    default:
                        xwcVar.Y0.remove(lvcVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void z0() {
        k11.u(getParentActivity(), c.D(this.currentAccount).j);
    }
}
