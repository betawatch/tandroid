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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class wyc extends jhc implements ut7 {
    public static Typeface d1;
    public LinearLayout A0;
    public ao B0;
    public ao C0;
    public hzc D0;
    public View E;
    public nyc E0;
    public mxb F;
    public float F0;
    public boolean G;
    public float G0;
    public gwb H0;
    public float I0;
    public g61 J0;
    public g61 K0;
    public b L0;
    public w65 M0;
    public boolean N0;
    public View P0;
    public float Q0;
    public float R0;
    public txc S;
    public ValueAnimator S0;
    public hyc T;
    public FrameLayout U;
    public hta U0;
    public TextView V;
    public m69 V0;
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
    public w2d c0;
    public kn3 c1;
    public boolean d0;
    public kyc e;
    public iyc f;
    public db6 f0;
    public iyc g0;
    public int h;
    public boolean h0;
    public FrameLayout i0;
    public FrameLayout j0;
    public boolean l0;
    public sqc m0;
    public lyc n;
    public FrameLayout n0;
    public o1d o0;
    public a1d p0;
    public int r;
    public float r0;
    public boolean s;
    public ValueAnimator s0;
    public txc t0;
    public int u0;
    public boolean v0;
    public boolean w0;
    public os1 x0;
    public FrameLayout y;
    public syc y0;
    public final jra w = new jra((Object) this, (byte) 16);
    public final ov3 x = new ov3(this, 3);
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
    public final dxc e0 = new dxc(this, 5);
    public int k0 = 0;
    public String q0 = "";
    public final mhc[] z0 = new mhc[2];
    public final dxc O0 = new dxc(this, 6);
    public final dxc T0 = new dxc(this, 7);
    public final CharSequence[] X0 = new CharSequence[2];
    public final HashSet Y0 = new HashSet();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [tqc, wxc] */
    public static void L0(Context context, int i, TL_wallet.walletTransaction wallettransaction, hkc hkcVar, fkc fkcVar, byte[] bArr, dm1 dm1Var, nvb nvbVar) {
        TL_wallet.nftItem nftitem;
        dq7[] dq7VarArr;
        View[] viewArr;
        fkc fkcVar2;
        LinearLayout k0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                m2b m2bVar = new m2b(context, i, 0L, nvbVar, null);
                m2bVar.Z2 = wallettransaction;
                xz7 c = xz7.c(wallettransaction);
                m2bVar.W1.setStatusPill(c != null ? c.e() : null);
                m2bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                m2bVar.show();
                return;
            }
        }
        dq7[] dq7VarArr2 = new dq7[1];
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
        if (hkcVar == null && dm1Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? wxcVar = new wxc(context, nvbVar, arrayList, H, i, rect, viewArr);
            wxcVar.setPosition(i2);
            dq7VarArr = dq7VarArr2;
            wxcVar.setAdapter(new xxc(arrayList, context, nvbVar, rect, i, dq7VarArr2));
            fkcVar2 = fkcVar;
            k0 = wxcVar;
        } else {
            dq7VarArr = dq7VarArr2;
            viewArr = viewArr2;
            fkcVar2 = fkcVar;
            k0 = k0(context, i, wallettransaction, hkcVar, fkcVar, bArr, dm1Var, nvbVar, dq7VarArr, false);
        }
        dq7[] dq7VarArr3 = dq7VarArr;
        yxc yxcVar = new yxc(context, k0, nvbVar, k0, viewArr, context);
        dq7VarArr3[0] = yxcVar;
        if ((k0 instanceof tqc) && fkcVar2 != null) {
            yxcVar.n(new bnc(fkcVar2, wallettransaction, (byte) 27));
        }
        dq7VarArr3[0].r0(hkcVar != null);
        dq7 dq7Var = dq7VarArr3[0];
        dq7Var.R0 = false;
        dq7Var.show();
    }

    public static void N0(Context context, nvb nvbVar) {
        qy0 h = to9.h(1, nvbVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = ul.M(16.0f);
        int i = svb.h5;
        Drawable b0 = svb.b0(M, svb.w0(i, nvbVar));
        mwb M2 = qwb.M(i);
        frameLayout.setBackground(b0);
        qwb.j(frameLayout, b0, M2, null, nvbVar);
        frameLayout.setPadding(ul.M(36.0f), 0, ul.M(36.0f), ul.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, n0f.c(-2.0f, -1));
        linearLayout.addView(new c0d(yt7.p2, context, false), n0f.t(yt7.p2, yt7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131742689, null));
        qwb.X(textView, svb.j5, nvbVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(ul.p1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 1, 0, 0, 0, 6), context);
        m.setText(fg6.M0(2131742688, null));
        int i2 = svb.z6;
        qwb.X(m, i2, nvbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        m.setLineSpacing(ul.M(1.0f), 1.0f);
        linearLayout.addView(m, n0f.t(-1, -2, 1, 0, 0, 0, 24));
        pyc pycVar = new pyc(context, nvbVar);
        pycVar.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
        pycVar.a(R.drawable.wallet_learn_instant, fg6.M0(2131742592, null), fg6.M0(2131742591, null));
        linearLayout.addView(pycVar, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        pyc pycVar2 = new pyc(context, nvbVar);
        pycVar2.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
        pycVar2.a(R.drawable.wallet_learn_fees, fg6.M0(2131742660, null), fg6.M0(2131742659, null));
        linearLayout.addView(pycVar2, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        pyc pycVar3 = new pyc(context, nvbVar);
        pycVar3.setPadding(ul.M(0.0f), ul.M(8.0f), ul.M(0.0f), ul.M(8.0f));
        pycVar3.a(R.drawable.wallet_learn_verified, fg6.M0(2131742775, null), fg6.M0(2131742774, null));
        linearLayout.addView(pycVar3, n0f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        g61 i3 = pvb.i(24, nvbVar, context, true);
        i3.setText(fg6.M0(2131742693, null));
        linearLayout.addView(i3, n0f.t(-1, 48, 1, 0, 0, 0, 0));
        b7f.b(i3, 0.02f, 1.1f);
        db6 db6Var = new db6(context, null);
        qwb.X(db6Var, i2, nvbVar);
        db6Var.setTextSize(1, 13.0f);
        db6Var.setGravity(17);
        db6Var.setText(Y0(fg6.M0(2131742520, null), svb.Xc, nvbVar, new eh1(context, (byte) 26)));
        linearLayout.addView(db6Var, n0f.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.N = frameLayout;
        qy0[] qy0VarArr = {h};
        qy0VarArr[0].n0(true);
        qy0VarArr[0].F();
        i3.setOnClickListener(new g5(qy0VarArr, (byte) 9));
        qy0VarArr[0].show();
    }

    public static void O0(int i, nvb nvbVar, Context context) {
        c D = c.D(i);
        if (D.P()) {
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                return;
            }
            P0(context, i, y, true, null, nvbVar);
        }
    }

    public static void P0(Context context, final int i, String str, final boolean z, final ic8 ic8Var, final nvb nvbVar) {
        final qy0 qy0Var = new qy0(1, nvbVar, context, false);
        qy0Var.o0(-12207881);
        qy0Var.G(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new vyc());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, n0f.f(-2.0f, -1, 55, ul.M(12.0f), ul.M(30.0f), ul.M(12.0f), ul.M(12.0f) + ul.n));
        uyc uycVar = new uyc(context, str);
        if (!z) {
            uycVar.b.setText(fg6.M0(2131746175, null));
        }
        linearLayout.addView(uycVar, n0f.r(yt7.K4, yt7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131742614, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(ul.M(1.0f), 1.0f);
        linearLayout.addView(textView, n0f.t(-1, -2, 1, 24, 0, 24, 20));
        final g61 g61Var = new g61(null, context, true);
        g61Var.setRoundRadius(24);
        g61Var.setColor(-1);
        g61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new ro2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131742773, null));
        } else {
            ro2 ro2Var = new ro2(R.drawable.mini_gram_24, 0);
            ro2Var.c(ul.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(ro2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fg6.M0(2131742590, null));
        }
        g61Var.setText(spannableStringBuilder);
        linearLayout.addView(g61Var, n0f.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            g61Var.setVisibility(ic8Var != null ? 0 : 8);
        }
        View k = xg4.k(context, R.drawable.ic_close_white);
        k.setPadding(ul.M(12.0f), ul.M(12.0f), ul.M(12.0f), ul.M(12.0f));
        k.setContentDescription(fg6.M0(2131751999, null));
        b7f.a(k);
        frameLayout.addView(k, n0f.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        qy0Var.N = frameLayout;
        qy0Var.w = true;
        qy0Var.t0 = false;
        qy0Var.u0 = false;
        qy0Var.G(-12207881);
        k.setOnClickListener(new fh(qy0Var, (byte) 7));
        uycVar.f = new sw2(str, b);
        qy0Var.show();
        qy0Var.t0(-12207881);
        ul.q3(qy0Var, -12207881, false, null);
        ul.k3(qy0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && qy0Var.getWindow() != null) {
            qy0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        g61Var.setOnClickListener(new View.OnClickListener() { // from class: fxc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                qy0 qy0Var2 = qy0Var;
                if (!z2) {
                    qy0Var2.dismiss();
                    ic8Var.run();
                    return;
                }
                g61 g61Var2 = g61Var;
                if (g61Var2.R) {
                    return;
                }
                g61Var2.setLoading(true);
                lxc lxcVar = new lxc(g61Var2, qy0Var2, nvbVar, (byte) 0);
                int i2 = i;
                c D = c.D(i2);
                D.D0(new fjc(i2, lxcVar, D));
            }
        });
    }

    public static SpannableStringBuilder Y0(String str, int i, nvb nvbVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new oh1(i, nvbVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void g1(mhc mhcVar, boolean z) {
        boolean canScrollVertically = mhcVar.canScrollVertically(-1);
        mhcVar.h3.O(z);
        mhcVar.c0();
        if (canScrollVertically) {
            return;
        }
        mhcVar.g3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0548  */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout k0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, hkc hkcVar, fkc fkcVar, byte[] bArr, dm1 dm1Var, nvb nvbVar, dq7[] dq7VarArr, boolean z) {
        String y;
        String str;
        zxc zxcVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        SpannableString[] spannableStringArr;
        zqb zqbVar;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        ayc aycVar;
        int i3;
        cyc cycVar;
        final dq7[] dq7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final nvb nvbVar2 = nvbVar;
        boolean z2 = hkcVar != null;
        final ?? j = to9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, n0f.o(-1, 56));
        int i4 = svb.G6;
        svb.w0(i4, nvbVar2);
        int i5 = svb.i6;
        int w0 = svb.w0(i5, nvbVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView3, i4, nvbVar2, mode);
        kg0 f0 = svb.f0(w0, 1, -1);
        mwb M = qwb.M(i5);
        imageView3.setBackground(f0);
        qwb.j(imageView3, f0, null, M, nvbVar2);
        imageView3.setContentDescription(fg6.M0(2131751999, null));
        frameLayout.addView(imageView3, n0f.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        qwb.s(imageView4, i4, nvbVar2, mode);
        kg0 f02 = svb.f0(w0, 1, -1);
        mwb M2 = qwb.M(i5);
        imageView4.setBackground(f02);
        qwb.j(imageView4, f02, null, M2, nvbVar2);
        imageView4.setContentDescription(fg6.M0(2131754834, null));
        imageView4.setVisibility(hkcVar != null ? 8 : 0);
        frameLayout.addView(imageView4, n0f.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, n0f.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        c0d c0dVar = new c0d(yt7.E1, context, z);
        c0dVar.setTag(c0d.class);
        linearLayout2.addView(c0dVar, n0f.t(yt7.E1, yt7.E1, 1, 0, 0, 0, -8));
        zxc zxcVar2 = new zxc(context);
        zxcVar2.setSingleLine(true);
        zxcVar2.setGravity(17);
        zxcVar2.setIncludeFontPadding(false);
        zxcVar2.setTextSize(1, 40.0f);
        zxcVar2.setTypeface(ul.o());
        linearLayout2.addView(zxcVar2, n0f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = svb.z6;
        qwb.X(textView2, i6, nvbVar2);
        linearLayout2.addView(textView2, n0f.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(svb.L(ul.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, n0f.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, n0f.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(fg6.M0(2131742673, null));
            xg4.w(textView3, i4, nvbVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, n0f.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            gf0 gf0Var = new gf0(context);
            gf0Var.setRoundRadius(ul.M(12.0f));
            gf0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            qwb.x(gf0Var, mutate, i6, nvbVar2, mode);
            sr5 c = kn2.c(nftitem, false);
            if (c != null) {
                gf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                gf0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(gf0Var, n0f.r(yt7.E1, yt7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? fg6.M0(2131742769, null) : nftitem.name);
            xg4.w(textView4, i4, nvbVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, n0f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (hkcVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            hxa hxaVar = new hxa(nvbVar2, context, false);
                            hxaVar.r = false;
                            hxaVar.setTextSize(1, 15.0f);
                            qwb.X(hxaVar, i4, nvbVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i7 = 0;
                            for (int i8 = 25; i7 < i8; i8 = 25) {
                                sb.append("a");
                                i7++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            jub jubVar = new jub();
                            jubVar.a |= 256;
                            spannableString.setSpan(new kub(jubVar, 0), 0, spannableString.length(), 33);
                            hxaVar.setText(spannableString);
                            j87 j87Var = new j87(0, false, false, null);
                            j87Var.x = false;
                            j87Var.w = Integer.valueOf(svb.w0(svb.Yl, nvbVar2));
                            hxaVar.setBackground(j87Var);
                            hxaVar.setPadding(ul.M(19.0f), ul.M(6.0f), ul.M(15.0f), ul.M(11.0f));
                            linearLayout2.addView(hxaVar, n0f.t(-2, -2, 1, 32, 15, 32, 0));
                            b7f.a(hxaVar);
                            i2 = 1;
                            zxcVar = zxcVar2;
                            textView = textView2;
                            imageView = imageView4;
                            nvbVar2 = nvbVar;
                            hxaVar.setOnClickListener(new p83(new boolean[]{false}, dq7VarArr, nvbVar, hxaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            zqb zqbVar2 = new zqb(context, nvbVar2);
                            j.addView(zqbVar2, n0f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (hkcVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = ul.M(22.0f);
                                int M4 = ul.M(22.0f);
                                int i9 = svb.a7;
                                ShapeDrawable c0 = svb.c0(M3, M4, svb.w0(i9, nvbVar2));
                                mwb M5 = qwb.M(i9);
                                frameLayout3.setBackground(c0);
                                qwb.j(frameLayout3, c0, M5, null, nvbVar2);
                                final bnc bncVar = new bnc(textViewArr2, spannableStringArr2, (byte) 28);
                                final Runnable[] runnableArr = new Runnable[1];
                                nvb nvbVar3 = nvbVar2;
                                spannableStringArr = spannableStringArr2;
                                final el0 el0Var = new el0(runnableArr, textViewArr2, i, nvbVar3, wallettransaction, strArr2, zArr2, bArr);
                                zqbVar = zqbVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                ayc aycVar2 = new ayc(context, nvbVar3);
                                aycVar2.setHint(fg6.M0(2131742632, null));
                                aycVar2.setText(strArr2[0]);
                                aycVar2.setPadding(ul.M(16.0f), ul.M(f), ul.M(64.0f), ul.M(12.0f));
                                int i10 = svb.G6;
                                qwb.X(aycVar2, i10, nvbVar3);
                                mwb K = qwb.K(0.65f, i10);
                                qwb.n(aycVar2, 1, K.a, -1, 2, K.d, nvbVar);
                                nvbVar2 = nvbVar;
                                aycVar2.setMaxLines(4);
                                frameLayout3.addView(aycVar2, n0f.d(-1, -2.0f, yt7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                aycVar2.addTextChangedListener(new byc(strArr2, bncVar, runnableArr, el0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = j;
                                    aycVar = aycVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    b7f.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, n0f.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    qwb.s(imageView6, zArr2[0] ? svb.Di : svb.z6, nvbVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = svb.i6;
                                    strArr = strArr2;
                                    kg0 f03 = svb.f0(svb.w0(i11, nvbVar2), 1, -1);
                                    mwb M6 = qwb.M(i11);
                                    imageView6.setBackground(f03);
                                    qwb.j(imageView6, f03, null, M6, nvbVar2);
                                    final uk5[] uk5VarArr = new uk5[1];
                                    aycVar = aycVar2;
                                    imageView2 = imageView3;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: nxc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new v91(imageView6, new AtomicBoolean(), zArr3, nvbVar2, (byte) 1));
                                            duration.setInterpolator(n63.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            uk5[] uk5VarArr2 = uk5VarArr;
                                            uk5 uk5Var = uk5VarArr2[0];
                                            if (uk5Var != null) {
                                                uk5Var.f(true);
                                                uk5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                uk5 uk5Var2 = new uk5(context, 3);
                                                uk5VarArr2[0] = uk5Var2;
                                                uk5Var2.s();
                                                uk5Var2.setPadding(ul.M(10.0f), 0, ul.M(10.0f), 0);
                                                uk5Var2.u(fg6.M0(zArr3[0] ? 2131742620 : 2131742615, null));
                                                uk5Var2.setTranslationY(-(ul.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                uk5Var2.p(1.0f, -ul.M(26.0f));
                                                uk5Var2.r(20.0f);
                                                uk5Var2.t(ul.M(12.0f), ul.M(4.0f), svb.r1(0.25f, -16777216));
                                                frameLayout5.addView(uk5Var2, n0f.e(-1, yt7.d3, 87));
                                                uk5Var2.w();
                                                uk5Var2.r0 = new ih(uk5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            bncVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            el0 el0Var2 = el0Var;
                                            ul.r(el0Var2);
                                            ul.f3(el0Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = j;
                                    viewGroup = frameLayout3;
                                    nvbVar2 = nvbVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, n0f.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, n0f.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                spannableStringArr = spannableStringArr2;
                                zqbVar = zqbVar2;
                                linearLayout = j;
                                strArr = strArr2;
                                zArr = zArr2;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                aycVar = null;
                            }
                            g61 i12 = pvb.i(24, nvbVar2, context, true);
                            i12.setText(fg6.M0(2131747506, null));
                            linearLayout.addView(i12, n0f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            lk5 lk5Var = new lk5(linearLayout, zxcVar, textView, dq7VarArr, nvbVar2, i, zqbVar, hkcVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new bnc(lk5Var, wallettransactionArr, (byte) 29));
                            lk5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                cycVar = null;
                            } else {
                                i3 = i;
                                cyc cycVar2 = new cyc(i3, wallettransactionArr, lk5Var);
                                if (wallettransaction2.preview) {
                                    c D = c.D(i3);
                                    String str2 = wallettransaction2.id;
                                    ds7 ds7Var = new ds7((Object) wallettransaction2, (Object) lk5Var, (Object) wallettransactionArr, (byte) 14);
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
                                                ds7Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        ds7Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TL_wallet.getTransactionsByIDs gettransactionsbyids = new TL_wallet.getTransactionsByIDs();
                                        gettransactionsbyids.id.add(str2);
                                        ConnectionsManager.getInstance(D.a).sendRequestTyped(gettransactionsbyids, new sc(b), new p((Object) D, (Object) ds7Var, (Object) str2, (byte) 15));
                                    }
                                }
                                cycVar = cycVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new dyc(lk5Var, wallettransactionArr, cycVar, i3, fkcVar, dq7VarArr, strArr3, zArr3));
                            if (hkcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                i12.setText(fg6.V(null, null, 2131742594, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? fg6.M0(2131742769, null) : wallettransaction2.nft.name : c.w(Math.abs(wallettransaction2.amount), false)));
                                dq7VarArr2 = dq7VarArr;
                                i12.setOnClickListener(new ia5(i12, aycVar, hkcVar, strArr3, zArr3, dq7VarArr2, nvbVar, (byte) 2));
                            } else {
                                dq7VarArr2 = dq7VarArr;
                                if (dm1Var != null) {
                                    i12.setText(fg6.M0(2131742633, null));
                                    i12.setOnClickListener(new vpb(dm1Var, dq7VarArr2, (byte) 20));
                                } else {
                                    i12.setOnClickListener(new View.OnClickListener() { // from class: mxc
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b2 = b;
                                            dq7[] dq7VarArr3 = dq7VarArr2;
                                            switch (b2) {
                                                case 0:
                                                    dq7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    dq7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b2 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: mxc
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b22 = b2;
                                    dq7[] dq7VarArr3 = dq7VarArr2;
                                    switch (b22) {
                                        case 0:
                                            dq7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            dq7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new pe(dq7VarArr2, nvbVar, imageView7, i, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        hxa hxaVar2 = new hxa(context);
                        hxaVar2.setTextSize(1, 15.0f);
                        qwb.X(hxaVar2, i4, nvbVar2);
                        f = 11.0f;
                        hxaVar2.setText(yx3.m(wallettransaction.comment, hxaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        hxaVar2.setTextIsSelectable(true);
                        j87 j87Var2 = new j87(0, false, false, null);
                        j87Var2.x = false;
                        j87Var2.w = Integer.valueOf(svb.w0(svb.Yl, nvbVar2));
                        hxaVar2.setBackground(j87Var2);
                        hxaVar2.setPadding(ul.M(19.0f), ul.M(9.0f), ul.M(15.0f), ul.M(8.0f));
                        linearLayout2.addView(hxaVar2, n0f.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    zxcVar = zxcVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    zxcVar = zxcVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                zqb zqbVar22 = new zqb(context, nvbVar2);
                j.addView(zqbVar22, n0f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (hkcVar != null) {
                }
                g61 i122 = pvb.i(24, nvbVar2, context, true);
                i122.setText(fg6.M0(2131747506, null));
                linearLayout.addView(i122, n0f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b3 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                lk5 lk5Var2 = new lk5(linearLayout, zxcVar, textView, dq7VarArr, nvbVar2, i, zqbVar, hkcVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new bnc(lk5Var2, wallettransactionArr2, (byte) 29));
                lk5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new dyc(lk5Var2, wallettransactionArr2, cycVar, i3, fkcVar, dq7VarArr, strArr32, zArr32));
                if (hkcVar != null) {
                }
                final byte b22 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: mxc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b222 = b22;
                        dq7[] dq7VarArr3 = dq7VarArr2;
                        switch (b222) {
                            case 0:
                                dq7VarArr3[0].dismiss();
                                break;
                            default:
                                dq7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new pe(dq7VarArr2, nvbVar, imageView72, i, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            y = walletTransactionPeer.address;
        } else {
            y = c.D(i).y();
        }
        str = y;
        if (hkcVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        zqb zqbVar222 = new zqb(context, nvbVar2);
        j.addView(zqbVar222, n0f.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (hkcVar != null) {
        }
        g61 i1222 = pvb.i(24, nvbVar2, context, true);
        i1222.setText(fg6.M0(2131747506, null));
        linearLayout.addView(i1222, n0f.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b32 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        lk5 lk5Var22 = new lk5(linearLayout, zxcVar, textView, dq7VarArr, nvbVar2, i, zqbVar, hkcVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new bnc(lk5Var22, wallettransactionArr22, (byte) 29));
        lk5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new dyc(lk5Var22, wallettransactionArr22, cycVar, i3, fkcVar, dq7VarArr, strArr322, zArr322));
        if (hkcVar != null) {
        }
        final byte b222 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: mxc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2222 = b222;
                dq7[] dq7VarArr3 = dq7VarArr2;
                switch (b2222) {
                    case 0:
                        dq7VarArr3[0].dismiss();
                        break;
                    default:
                        dq7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new pe(dq7VarArr2, nvbVar, imageView722, i, wallettransactionArr22, context, (byte) 5));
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
            return fg6.M0(2131742487, null);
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

    public static SpannableStringBuilder p0(int i, long j, nvb nvbVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        ro2 ro2Var = new ro2(R.drawable.wallet_gram_small, 2);
        ro2Var.d = false;
        ro2Var.c(ul.M(16.0f));
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence q = c.D(i).q(j, true);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(q);
            spannableStringBuilder.setSpan(new lr4(svb.z6, nvbVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Typeface s0(Context context) {
        Typeface typeface = d1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface p1 = ul.p1("fonts/rmono.ttf");
            d1 = p1;
            return p1;
        }
        uk.e();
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
        TL_wallet.walletStakingInfo b = o75.c(this.currentAccount).b();
        if (b == null || b.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            n75 n75Var = new n75();
            n75Var.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = n75Var;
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
    /* JADX WARN: Removed duplicated region for block: B:29:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        String str;
        int i;
        TL_wallet.walletStakingInfo b = o75.c(this.currentAccount).b();
        if (b == null || b.staked <= 0) {
            y2d.h(getParentActivity(), this.currentAccount, getResourceProvider(), new dxc(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        nvb resourceProvider = getResourceProvider();
        dxc dxcVar = new dxc(this, (byte) 10);
        dxc dxcVar2 = new dxc(this, (byte) 11);
        TL_wallet.walletStakingInfo b2 = o75.c(i2).b();
        if (b2 == null) {
            return;
        }
        qy0 i3 = er8.i(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout g = y2d.g(2131742523, resourceProvider, parentActivity);
        frameLayout.addView(g, n0f.c(-2.0f, -1));
        zqb zqbVar = new zqb(parentActivity, resourceProvider);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y2d.e(y2d.d(b2.staked), false));
        CharSequence q = c.D(i2).q(b2.staked, false);
        if (!TextUtils.isEmpty(q)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) " ≈").append(q);
            spannableStringBuilder.setSpan(new lr4(svb.z6, resourceProvider), length, spannableStringBuilder.length(), 33);
        }
        zqbVar.g(fg6.M0(2131742540, null), spannableStringBuilder, null, null);
        zqbVar.g(fg6.M0(2131742543, null), fg6.a0(null, null, 2131742549, y2d.b(b2.apr)), null, null);
        g.addView(zqbVar, n0f.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (b2.halted) {
            i = 2131742556;
        } else {
            if (!b2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    qwb.X(textView, svb.z6, resourceProvider);
                    textView.setText(str);
                    g.addView(textView, n0f.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (b2.halted) {
                    LinearLayout l = gu2.l(parentActivity, 0);
                    g.addView(l, n0f.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    g61 g61Var = new g61(resourceProvider, parentActivity, true);
                    byte b3 = 24;
                    g61Var.setRoundRadius(24);
                    int i4 = svb.lk;
                    g61Var.setColor(svb.w0(i4, resourceProvider));
                    g61Var.i(y2d.i(svb.w0(i4, resourceProvider), fg6.M0(2131742528, null), false), false, true);
                    g61Var.setOnClickListener(new vpb(i3, dxcVar, (byte) 23));
                    l.addView(g61Var, n0f.m(1.0f, 0, 48, 0, b2.deposits_closed ? 0 : 5, 0));
                    if (!b2.deposits_closed) {
                        g61 g61Var2 = new g61(resourceProvider, parentActivity, true);
                        g61Var2.setRoundRadius(24);
                        g61Var2.i(y2d.i(svb.w0(svb.Di, resourceProvider), fg6.M0(2131742535, null), true), false, true);
                        g61Var2.setOnClickListener(new vpb(i3, dxcVar2, b3));
                        l.addView(g61Var2, n0f.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    g.setPadding(g.getPaddingLeft(), g.getPaddingTop(), g.getPaddingRight(), ul.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                qwb.s(imageView, svb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i5 = svb.i6;
                kg0 f0 = svb.f0(svb.w0(i5, resourceProvider), 1, -1);
                mwb M = qwb.M(i5);
                imageView.setBackground(f0);
                qwb.j(imageView, f0, null, M, resourceProvider);
                imageView.setContentDescription(fg6.M0(2131751999, null));
                imageView.setOnClickListener(new fh(i3, (byte) 9));
                frameLayout.addView(imageView, n0f.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                i3.N = frameLayout;
                i3.show();
            }
            i = 2131742567;
        }
        str = fg6.M0(i, null);
        if (str != null) {
        }
        if (b2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        qwb.s(imageView2, svb.G6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i52 = svb.i6;
        kg0 f02 = svb.f0(svb.w0(i52, resourceProvider), 1, -1);
        mwb M2 = qwb.M(i52);
        imageView2.setBackground(f02);
        qwb.j(imageView2, f02, null, M2, resourceProvider);
        imageView2.setContentDescription(fg6.M0(2131751999, null));
        imageView2.setOnClickListener(new fh(i3, (byte) 9));
        frameLayout.addView(imageView2, n0f.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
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
        g61 g61Var = this.K0;
        if (g61Var.R) {
            return;
        }
        g61Var.setLoading(true);
        boolean z = false;
        D.D0(new hb1((Object) D, (Object) new iy9(this, D, (byte) 21), z, z, (byte) 3));
    }

    public final void F0(String str, c cVar, sy5 sy5Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        c8Var.setText(currencyrate.currency);
        c8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        c8Var.b.setPadding(0, 0, ul.M(equals ? 42.0f : 0.0f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new j05(cVar, currencyrate, sy5Var, (byte) 27));
        linearLayout.addView(c8Var, n0f.o(yt7.d3, -2));
    }

    public final void G0(LinearLayout linearLayout, c cVar, sy5 sy5Var) {
        TL_wallet.currencyRate currencyrate;
        wyc wycVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                wn4 wn4Var = new wn4(getParentActivity(), getResourceProvider());
                wn4Var.setIsSingleCell(true);
                wn4Var.setViewType(31);
                linearLayout2.addView(wn4Var, n0f.o(yt7.d3, -2));
            }
            return;
        }
        v63 v63Var = cVar2.h;
        v63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = v63Var.f();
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
            currencyrate2 = v63.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(v63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    v63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            v63.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            v63.a(linkedHashSet, qh7.s1(v63Var.a).n4.b0.f);
            v63.c(linkedHashSet, fg6.D0().y);
            v63.c(linkedHashSet, fg6.D0().z);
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
                F0(g, cVar2, sy5Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            wycVar = this;
        } else {
            wycVar = this;
            linearLayout2.addView(new l8(getParentActivity(), wycVar.resourceProvider), n0f.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                wycVar.F0(g, cVar, sy5Var, linearLayout2, currencyrate8);
            }
            i5++;
            wycVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void H0(String str) {
        Uri n1 = n1(str);
        String o1 = o1(n1);
        if (o1 != null) {
            int i = this.currentAccount;
            qh7.s1(i).a2().a(o1, null, new mr0(i, (Object) new hxc(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new sa6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(n1)) {
                return;
            }
            ul.e3(new dxc(this, (byte) 17));
        }
    }

    public final void I0() {
        b bVar;
        mhc mhcVar = this.z0[0];
        if (mhcVar == null || !mhcVar.H || (bVar = this.L0) == null || bVar.l || bVar.i || mhcVar.g3.M0() < mhcVar.h3.E.size() - 3) {
            return;
        }
        this.L0.i();
    }

    public final CharSequence J0(int i) {
        ao aoVar;
        float f;
        CharSequence[] charSequenceArr = this.X0;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                aoVar = this.B0;
                f = 100.0f;
            } else {
                aoVar = this.C0;
                f = 50.0f;
            }
            of6 of6Var = new of6(ul.M(f), aoVar);
            of6Var.a(svb.r1(0.45f, -1), svb.r1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(of6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void K0(boolean z) {
        if (o75.c(this.currentAccount).f()) {
            gu2.u(null, 2131742527, h41.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new u2d(z));
        }
    }

    public final void M0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            m2b m2bVar = new m2b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            m2bVar.W2 = nftitem;
            if (this.p0 != null) {
                m2bVar.X2 = new fyc(this, tL_starGiftUnique, nftitem);
                m2bVar.Y2 = new gyc(this, nftitem);
            }
            m2bVar.h2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(m2bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        nvb resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            int i = svb.a7;
            int w0 = svb.w0(i, resourceProvider);
            int i2 = svb.G6;
            svb.w0(i2, resourceProvider);
            uxc uxcVar = new uxc(1, resourceProvider, parentActivity, false);
            uxcVar.a0 = i;
            uxcVar.o0(w0);
            uxcVar.G(w0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            linearLayout.setPadding(ul.M(12.0f), ul.M(28.0f), ul.M(12.0f), ul.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            gf0 gf0Var = new gf0(parentActivity);
            gf0Var.setRoundRadius(ul.M(12.0f));
            gf0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i3 = svb.z6;
            qwb.x(gf0Var, mutate, i3, resourceProvider, PorterDuff.Mode.SRC_IN);
            sr5 c = kn2.c(nftitem, false);
            if (c != null) {
                gf0Var.n(c, "120_120", mutate, nftitem);
            } else {
                gf0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(gf0Var, n0f.r(yt7.E1, yt7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? fg6.M0(2131742769, null) : nftitem.name);
            xg4.w(textView, i2, resourceProvider, 1, 17.0f);
            int i4 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, n0f.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            qwb.X(textView2, i3, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, n0f.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, n0f.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i5 = 0;
            while (i5 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i4);
                int M = ul.M(16.0f);
                int i6 = svb.d6;
                int w02 = svb.w0(i6, resourceProvider);
                int i7 = svb.i6;
                int w03 = svb.w0(i7, resourceProvider);
                kg0 i0 = svb.i0(M, M, M, M, w02, w03, w03);
                mwb M2 = qwb.M(i6);
                mwb M3 = qwb.M(i7);
                linearLayout3.setBackground(i0);
                qwb.j(linearLayout3, i0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = fg6.M0(i5 == 0 ? 2131742495 : 2131742596, null);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i5 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i8 = svb.G6;
                qwb.s(imageView, i8, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, n0f.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                xg4.w(textView3, i8, resourceProvider, 1, 12.0f);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, n0f.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, n0f.m(1.0f, 0, -1, i5 == 0 ? 0 : 4, i5 == 0 ? 4 : 0, 0));
                i5++;
                i4 = 17;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                zqb zqbVar = new zqb(parentActivity, resourceProvider);
                int M4 = ul.M(10.0f);
                int i9 = svb.d6;
                ShapeDrawable b0 = svb.b0(M4, svb.w0(i9, resourceProvider));
                mwb M5 = qwb.M(i9);
                zqbVar.setBackground(b0);
                qwb.j(zqbVar, b0, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i10);
                    i10++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    zqbVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(zqbVar, n0f.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            g61 g61Var = new g61(resourceProvider, parentActivity, true);
            g61Var.setRoundRadius(24);
            g61Var.setText(fg6.M0(2131742655, null));
            linearLayout.addView(g61Var, n0f.o(-1, 48));
            uxcVar.N = scrollView;
            uxcVar.R0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new vpb(uxcVar, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new mya(parentActivity, (byte) 25));
            g61Var.setOnClickListener(new mya(uxcVar, (byte) 26));
            uxcVar.show();
            uxcVar.G(w0);
            ul.q3(uxcVar, w0, false, null);
        }
    }

    public final void Q0() {
        if (getParentActivity() == null || this.V0 != null || this.U0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.V0 = m69.k(this, this.U0, new ub((byte) 14), new hxc(this, (byte) 3), new dxc(this, (byte) 14));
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
            this.s0.setInterpolator(n63.h);
            this.s0.addUpdateListener(new gxc(this, (byte) 0));
            this.s0.addListener(new v7(this, f, (byte) 8));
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
        int round = Math.round(ul.M(46.0f) * f);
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
        TL_wallet.walletStakingInfo b = o75.c(this.currentAccount).b();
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
            o1d o1dVar = this.o0;
            if (o1dVar != null) {
                o1dVar.a();
            }
            if (this.R0 <= 0.0f && u0()) {
                int top = this.a.g3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.G0();
                if (top < 0) {
                    this.a.A0(0, top, n63.h);
                    return;
                }
                return;
            }
            this.a.G0();
            i0(true);
            dxc dxcVar = this.T0;
            ul.r(dxcVar);
            if (j > 0) {
                ul.f3(dxcVar, j + 260);
            }
        }
    }

    public final void W0() {
        this.N0 = false;
        o1d o1dVar = this.o0;
        if (o1dVar != null) {
            o1dVar.b(false);
        }
        this.k0 = 0;
        os1 os1Var = this.x0;
        if (os1Var != null) {
            os1Var.setPosition(0);
        }
    }

    public final void X0() {
        this.s = false;
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.E2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        kyc kycVar = this.e;
        if (kycVar != null) {
            kycVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // jhc
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        c D = c.D(this.currentAccount);
        m1();
        arrayList.add(yfc.m(this.S));
        this.h = arrayList.size();
        iyc iycVar = this.f;
        yfc yfcVar = new yfc(-4);
        yfcVar.c = iycVar;
        yfcVar.A = -1;
        yfcVar.e = true;
        arrayList.add(yfcVar);
        arrayList.add(yfc.m(this.H0));
        boolean z = this.c0 != null && U0();
        this.d0 = z;
        if (z) {
            o75 c = o75.c(this.currentAccount);
            this.c0.a(c.b(), D.A(), c.f());
            arrayList.add(yfc.m(this.c0));
        }
        boolean T0 = T0();
        this.w0 = T0;
        if (T0) {
            String M0 = fg6.M0(2131742592, null);
            String M02 = fg6.M0(2131742591, null);
            int i = oyc.b;
            yfc L = yfc.L(oyc.class);
            L.k = R.drawable.wallet_learn_instant;
            L.m = M0;
            L.n = M02;
            arrayList.add(L);
            String M03 = fg6.M0(2131742660, null);
            String M04 = fg6.M0(2131742659, null);
            yfc L2 = yfc.L(oyc.class);
            L2.k = R.drawable.wallet_learn_fees;
            L2.m = M03;
            L2.n = M04;
            arrayList.add(L2);
            String M05 = fg6.M0(2131742775, null);
            String M06 = fg6.M0(2131742774, null);
            yfc L3 = yfc.L(oyc.class);
            L3.k = R.drawable.wallet_learn_verified;
            L3.m = M05;
            L3.n = M06;
            arrayList.add(L3);
            arrayList.add(yfc.m(this.g0));
        } else if (this.t0 != null) {
            if (this.a1 && !this.b1 && D.A() > 500000000) {
                arrayList.add(yfc.k(this.i0));
            }
            arrayList.add(yfc.r(this.t0, true));
        }
        db6 db6Var = this.f0;
        if (db6Var != null) {
            this.h0 = false;
            db6Var.animate().cancel();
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
            kyc kycVar = this.e;
            kycVar.getClass();
            hzc hzcVar = new hzc(kycVar);
            this.D0 = hzcVar;
            SpannableString spannableString = this.Z0;
            spannableString.setSpan(hzcVar, 0, spannableString.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) this.Z0);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) jzc.e(A));
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) fg6.M0(2131749280, null));
        nyc nycVar = this.E0;
        if (nycVar == null) {
            nycVar = new nyc();
            nycVar.a = -9577217;
            this.E0 = nycVar;
        }
        spannableStringBuilder.setSpan(nycVar, length, spannableStringBuilder.length(), 33);
        this.B0.setText(spannableStringBuilder);
        CharSequence q = c.D(this.currentAccount).q(A, false);
        boolean isEmpty = TextUtils.isEmpty(q);
        ao aoVar = this.C0;
        if (isEmpty) {
            aoVar.setText(J0(1));
        } else {
            aoVar.setText(q);
        }
        c1(this.F0);
        o75.c(this.currentAccount).g(false);
        k1();
        w65 w65Var = this.M0;
        if (w65Var != null && !w65Var.h && !w65Var.i && w65Var.m == null) {
            w65Var.e();
        }
        String y = D.y();
        if (TextUtils.isEmpty(y)) {
            return;
        }
        this.e.setCardNumber(n0(y.toUpperCase()));
    }

    @Override // jhc
    public final CharSequence a0() {
        return fg6.M0(2131742517, null);
    }

    public final void a1() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.H;
        if (rect.isEmpty() || !this.E.isAttachedToWindow()) {
            return;
        }
        kyc kycVar = this.e;
        mxb mxbVar = this.F;
        Matrix matrix = this.I;
        if (kycVar.g(mxbVar, matrix)) {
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
            mxb mxbVar2 = this.F;
            int[] iArr = this.P;
            mxbVar2.getLocationInWindow(iArr);
            View view = this.E;
            int[] iArr2 = this.O;
            view.getLocationInWindow(iArr2);
            this.e.i(this.F0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float h = iq1.h(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float T1 = ul.T1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.F0);
                float[] fArr3 = this.N;
                fArr3[i5] = T1;
                int i6 = i5 + 1;
                fArr3[i6] = ul.T1(fArr2[i6], (fArr[i6] * 0.7826087f) + h, this.F0);
            }
            Matrix matrix2 = this.K;
            boolean polyToPoly = matrix2.setPolyToPoly(this.L, 0, this.N, 0, 4);
            Matrix matrix3 = this.J;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.F.invalidate();
            }
            kyc kycVar2 = this.e;
            Matrix matrix4 = kycVar2.c;
            Matrix matrix5 = kycVar2.e;
            Matrix matrix6 = kycVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!kycVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    kycVar2.n = true;
                    kycVar2.O.invalidate();
                }
            }
            float T12 = ul.T1(1.0f, 1.0952381f, this.F0);
            this.C0.setPivotX(0.0f);
            this.C0.setPivotY(0.0f);
            this.C0.setScaleX(T12);
            this.C0.setScaleY(T12);
        }
    }

    @Override // jhc
    public final void b0(yfc yfcVar, View view) {
        w65 w65Var;
        Object obj = yfcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            M0((TL_wallet.nftItem) obj);
            return;
        }
        if (yfcVar.d == -10001 && (w65Var = this.M0) != null) {
            w65Var.e();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            L0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) yfcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final void b1() {
        mxb mxbVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.A0 == null || this.E == null || (mxbVar = this.F) == null || this.simpleActionBar == null) {
            return;
        }
        mxbVar.bringToFront();
        View m = this.a.g3.m(this.h);
        float i = m == null ? this.a.g3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.G0 = i;
        float f2 = this.R0;
        boolean z = f2 > 0.0f || this.Q0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.Q0) * i;
        }
        this.F0 = i;
        e1();
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + ul.M(24.0f)) * this.F0 : 0.0f;
        float T1 = ul.T1(1.0f, 0.8f, this.F0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(T1);
        this.e.setScaleY(T1);
        this.e.setAlpha(1.0f - Utilities.l(ul.z1(i, 0.75f, 1.0f)));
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
            float M = (ul.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M = ez6.d(0.9f - f4, this.e.getHeight(), 2.0f, M);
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
                    ul.r(this.T0);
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
                width = ul.T1(width, width2, l);
                M = ul.T1(M, y, l);
                f4 = ul.T1(f4, 1.0f, l);
                f3 = ul.T1(f3, 1.0f, l);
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
            ul.D2(this.A0);
            this.G = z3;
            if (z3) {
                this.F.addView(this.A0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.A0.layout(0, 0, rect.width(), rect.height());
                a1();
            } else {
                kyc kycVar = this.e;
                kycVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = kycVar.N;
                ul.D2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                gzc gzcVar = kycVar.P;
                gzcVar.setScaleX(1.0f);
                gzcVar.setScaleY(1.0f);
                kycVar.F.addView(linearLayout2, kycVar.Q);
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
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-ul.M(8.0f)));
        }
    }

    @Override // jhc
    public final boolean c0(yfc yfcVar, View view) {
        a1d a1dVar;
        if (!(view instanceof o0d) || (a1dVar = this.p0) == null) {
            return false;
        }
        a1dVar.T((o0d) view);
        return true;
    }

    public final void c1(float f) {
        int themedColor = getThemedColor(svb.G6);
        this.B0.setTextColor(ul.d2(f, -1, themedColor));
        ao aoVar = this.C0;
        float[] fArr = this.e.b0;
        int i = -7868417;
        if (fArr != null) {
            i = qo2.f(fArr[8], p0d.p(-7868417, 0, fArr), p0d.p(-7868417, 3, fArr));
        }
        aoVar.setTextColor(ul.d2(f, i, qo2.o(themedColor, yt7.Y1)));
        hzc hzcVar = this.D0;
        if (hzcVar != null) {
            hzcVar.y = ul.d2(f, -1, getThemedColor(svb.Di));
        }
        nyc nycVar = this.E0;
        if (nycVar != null) {
            float[] fArr2 = this.e.b0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = qo2.f(fArr2[8], p0d.p(-9577217, 0, fArr2), p0d.p(-9577217, 3, fArr2));
            }
            nycVar.a = qo2.o(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.B0.invalidate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        a1d a1dVar = this.p0;
        return (a1dVar == null || !a1dVar.q0) && super.canBeginSlide();
    }

    @Override // jhc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.s0;
        if (valueAnimator != null) {
            this.s0 = null;
            valueAnimator.cancel();
        }
        X0();
        syc sycVar = this.y0;
        if (sycVar != null) {
            sycVar.b(null);
        }
        this.f = null;
        this.T = null;
        this.S = null;
        this.t0 = null;
        this.x0 = null;
        mhc[] mhcVarArr = this.z0;
        final byte b = 0;
        mhcVarArr[0] = null;
        byte b2 = 1;
        mhcVarArr[1] = null;
        w65 w65Var = this.M0;
        boolean z = (w65Var == null || w65Var.a.isEmpty()) ? false : true;
        this.l0 = z;
        if (!z) {
            this.k0 = 0;
        } else if (this.N0) {
            this.k0 = 1;
        }
        a1d a1dVar = this.p0;
        if (a1dVar != null) {
            a1dVar.p();
        }
        this.p0 = null;
        View createView = super.createView(context);
        jh6 jh6Var = new jh6(this, context);
        jh6Var.addView(createView, n0f.c(-1.0f, -1));
        this.fragmentView = jh6Var;
        qwb.h(svb.a7, getResourceProvider(), jh6Var);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        gta D = this.simpleActionBar.D();
        final byte b3 = 2;
        hta a = D.a(2, R.drawable.scan_qr);
        this.U0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: bxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                wyc wycVar = this.b;
                switch (b4) {
                    case 0:
                        wycVar.Q0();
                        break;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        break;
                    case 2:
                        wycVar.C0();
                        break;
                    case 3:
                        wycVar.D0();
                        break;
                    default:
                        wycVar.E0();
                        break;
                }
            }
        });
        hta a2 = D.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new j05(this, context, a2, (byte) 26));
        txc txcVar = new txc(this, context, b2);
        this.S = txcVar;
        txcVar.setClipToPadding(false);
        this.S.setClipChildren(false);
        this.S.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(4.0f));
        hyc hycVar = new hyc(this, context);
        this.T = hycVar;
        hycVar.setDefaultRadiusDp(22);
        this.T.setOnAnimatedHeightChangedListener(new dxc(this, (byte) 18));
        TextView textView = new TextView(context);
        this.V = textView;
        textView.setText(fg6.M0(2131742462, null));
        this.U = l0(this.V, new dxc(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.X = textView2;
        this.W = l0(textView2, new dxc(this, b));
        TextView textView3 = new TextView(context);
        this.Z = textView3;
        this.Y = l0(textView3, new dxc(this, b2));
        TextView textView4 = new TextView(context);
        this.b0 = textView4;
        this.a0 = l0(textView4, new dxc(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.c0 = new w2d(context, getResourceProvider(), new dxc(this, b4), new dxc(this, b5));
        this.S.addView(this.T, n0f.c(-2.0f, -1));
        db6 db6Var = new db6(context, null);
        this.f0 = db6Var;
        this.h0 = false;
        db6Var.setAlpha(0.0f);
        db6 db6Var2 = this.f0;
        int i = svb.z6;
        qwb.X(db6Var2, i, this.resourceProvider);
        this.f0.setTextSize(1, 13.0f);
        this.f0.setGravity(17);
        this.f0.setText(Y0(fg6.M0(2131742520, null), svb.Xc, this.resourceProvider, new eh1(context, (byte) 25)));
        this.f0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.f0, n0f.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        iyc iycVar = new iyc(this, context, b);
        this.g0 = iycVar;
        iycVar.setImportantForAccessibility(2);
        this.i0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.j0 = frameLayout;
        int i2 = svb.d6;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = svb.i6;
        kg0 Z = svb.Z(themedColor, svb.v(themedColor2, getThemedColor(i3)), 16, 16);
        mwb M = qwb.M(i2);
        mwb p = qwb.p(i2, i3);
        nvb resourceProvider = getResourceProvider();
        frameLayout.setBackground(Z);
        qwb.j(frameLayout, Z, M, p, resourceProvider);
        this.i0.addView(this.j0, n0f.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = ul.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new jyc());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.j0.addView(imageView, n0f.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        qwb.X(textView5, svb.q7, this.resourceProvider);
        gu2.q(16.0f, 1, 2131742617, textView5, null);
        this.j0.addView(textView5, n0f.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.j0.setOnClickListener(new View.OnClickListener(this) { // from class: bxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                wyc wycVar = this.b;
                switch (b42) {
                    case 0:
                        wycVar.Q0();
                        break;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        break;
                    case 2:
                        wycVar.C0();
                        break;
                    case 3:
                        wycVar.D0();
                        break;
                    default:
                        wycVar.E0();
                        break;
                }
            }
        });
        b7f.b(this.j0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, n0f.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.E = view;
        this.y.addView(view, n0f.e(1, 1, 19));
        this.G = false;
        this.H.setEmpty();
        this.J.reset();
        mxb mxbVar = new mxb(this, context);
        this.F = mxbVar;
        mxbVar.setClipChildren(false);
        this.F.setClipToPadding(false);
        kyc kycVar = new kyc(this, context);
        this.e = kycVar;
        kycVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: bxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                wyc wycVar = this.b;
                switch (b42) {
                    case 0:
                        wycVar.Q0();
                        break;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        break;
                    case 2:
                        wycVar.C0();
                        break;
                    case 3:
                        wycVar.D0();
                        break;
                    default:
                        wycVar.E0();
                        break;
                }
            }
        });
        this.a.E2.b.add(this.x);
        iyc iycVar2 = new iyc(this, context, (byte) 1);
        this.f = iycVar2;
        iycVar2.setImportantForAccessibility(2);
        lyc lycVar = new lyc(this, context);
        this.n = lycVar;
        lycVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, n0f.c(-2.0f, -1));
        jh6Var.addView(this.n, n0f.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.A0 = this.e.getBalanceLayout();
        this.B0 = this.e.getBalanceView();
        this.C0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(ijc.r(getUserConfig().f()).toUpperCase());
        this.I0 = 0.0f;
        gwb gwbVar = new gwb((byte) 24, context, this);
        this.H0 = gwbVar;
        gwbVar.setOrientation(0);
        this.H0.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(12.0f));
        g61 g61Var = new g61(this.resourceProvider, context, true);
        g61Var.setRoundRadius(24);
        this.J0 = g61Var;
        g61Var.setText(fg6.M0(2131742797, null));
        this.H0.addView(this.J0, n0f.m(1.0f, 0, 48, 0, 4, 0));
        this.J0.setOnClickListener(new View.OnClickListener(this) { // from class: bxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                wyc wycVar = this.b;
                switch (b42) {
                    case 0:
                        wycVar.Q0();
                        break;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        break;
                    case 2:
                        wycVar.C0();
                        break;
                    case 3:
                        wycVar.D0();
                        break;
                    default:
                        wycVar.E0();
                        break;
                }
            }
        });
        g61 g61Var2 = new g61(this.resourceProvider, context, true);
        g61Var2.setRoundRadius(24);
        this.K0 = g61Var2;
        g61Var2.setText(fg6.M0(2131742595, null));
        this.K0.setEnabled(c.D(this.currentAccount).e());
        this.K0.setOnClickListener(new View.OnClickListener(this) { // from class: bxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                wyc wycVar = this.b;
                switch (b42) {
                    case 0:
                        wycVar.Q0();
                        break;
                    case 1:
                        wycVar.presentFragment(new lfc(6, null));
                        break;
                    case 2:
                        wycVar.C0();
                        break;
                    case 3:
                        wycVar.D0();
                        break;
                    default:
                        wycVar.E0();
                        break;
                }
            }
        });
        this.H0.addView(this.K0, n0f.m(1.0f, 0, 48, 4, 0, 0));
        d1(this.e.getStickerStyle());
        this.L0 = c.D(this.currentAccount).H();
        this.a.setDescendantFocusability(131072);
        a1d a1dVar2 = new a1d(this, this.e, new bec(this, jh6Var, b5), null);
        this.p0 = a1dVar2;
        jh6Var.addView(a1dVar2, n0f.c(-1.0f, -1));
        this.q0 = "";
        this.t0 = new txc(this, context, b);
        os1 os1Var = new os1(this, context, this.resourceProvider, (byte) 10);
        this.x0 = os1Var;
        os1Var.setAllowDisallowInterceptTouch(false);
        this.x0.setAdapter(new eo0((byte) 11, context, this));
        this.glassEngine.c(this.x0);
        sqc k = this.x0.k(-2, true);
        this.m0 = k;
        k.h(i, svb.G6, i, i3, i2);
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        rm0 l = c2e.l(this.resourceProvider);
        sqc sqcVar = this.m0;
        lm0 c = baseSimpleGlass.c.c(sqcVar, null, false);
        c.q(l);
        c.s(ul.M(20.0f));
        sqcVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.n0 = frameLayout3;
        frameLayout3.setTranslationZ(ul.M(20.0f));
        this.n0.setClipChildren(false);
        this.n0.setClipToPadding(false);
        o1d o1dVar = new o1d(context, this.m0, this.resourceProvider, new hxc(this, b), new hxc(this, (byte) 1), new hxc(this, b3));
        this.o0 = o1dVar;
        o1dVar.setClipChildren(false);
        o1d o1dVar2 = this.o0;
        lm0 c2 = baseSimpleGlass.c.c(o1dVar2, null, false);
        c2.q(l);
        c2.s(ul.M(20.0f));
        o1dVar2.y = c2;
        o1dVar2.invalidate();
        this.n0.addView(this.o0, n0f.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.x0.setPosition(this.k0);
        j1();
        this.t0.addView(this.x0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.n0;
        a1d a1dVar3 = this.p0;
        viewGroup.addView(frameLayout4, a1dVar3 != null ? viewGroup.indexOfChild(a1dVar3) : viewGroup.getChildCount(), n0f.e(-1, 40, 48));
        R0(this.l0);
        w65 w65Var2 = this.M0;
        if (w65Var2 != null) {
            this.p0.a0(w65Var2);
        }
        this.a.j(new y6b(this, (byte) 12));
        hhc hhcVar = this.a.h3;
        hhcVar.r = false;
        hhcVar.O(false);
        syc sycVar2 = new syc(this);
        this.y0 = sycVar2;
        sycVar2.b(this.a);
        Z0();
        this.L0.i();
        this.simpleActionBar.post(new dxc(this, (byte) 15));
        this.a.post(new dxc(this, (byte) 16));
        return this.fragmentView;
    }

    public final void d1(float[] fArr) {
        float f;
        if (this.J0 == null || this.K0 == null) {
            return;
        }
        float f2 = p0d.j(getThemedColor(svb.a7))[0];
        boolean z = f2 < 0.6f;
        int themedColor = getThemedColor(svb.Di);
        float f3 = 0.0f;
        if (fArr != null && fArr.length >= 18) {
            int[] iArr = new int[2];
            for (int i = 0; i < 2; i++) {
                int i2 = i << 2;
                float f4 = fArr[i2 + 10];
                iArr[i] = f4 < 0.0f ? themedColor : p0d.n(themedColor, (int) f4, (int) fArr[i2 + 11]);
            }
            themedColor = qo2.f(fArr[8], iArr[0], iArr[1]);
        }
        if (z) {
            f3 = f2 + 0.25f;
            f = 1.0f;
        } else {
            f = f2 - 0.2f;
        }
        float[] j = p0d.j(themedColor);
        float f5 = j[0];
        if (f5 < f3 || f5 > f) {
            themedColor = (themedColor & (-16777216)) | (p0d.l(Math.max(f3, Math.min(f, f5)), j[1], j[2]) & 16777215);
        }
        if (themedColor != this.W0) {
            this.W0 = themedColor;
            int themedColor2 = qo2.h(themedColor) <= 0.550000011920929d ? getThemedColor(svb.Hi) : -16777216;
            g61[] g61VarArr = {this.J0, this.K0};
            for (int i3 = 0; i3 < 2; i3++) {
                g61 g61Var = g61VarArr[i3];
                g61Var.setColor(themedColor);
                g61Var.setTextColor(themedColor2);
            }
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ya yaVar;
        hhc hhcVar;
        if (i2 == this.currentAccount) {
            if (i == yt7.e4 && this.B0 != null) {
                Z0();
                Iterator it = this.Y0.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == yt7.B3) {
                m1();
                return;
            }
            if (i == yt7.g4) {
                k1();
                return;
            }
            byte b = 0;
            if (i == yt7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.a1 = true;
                        this.b1 = ((TL_account.Password) obj).has_password;
                        ya yaVar2 = this.a;
                        if (yaVar2 == null || (hhcVar = yaVar2.h3) == null) {
                            return;
                        }
                        hhcVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new sc(b), new x6b(this, (byte) 12));
                return;
            }
            if (i != yt7.f4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.L0;
            if (obj2 != bVar || (yaVar = this.a) == null || yaVar.h3 == null) {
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
        ya yaVar = this.a;
        if (yaVar == null || this.e == null) {
            return;
        }
        float b = yaVar.E2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.F0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.F0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.E2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.F0, 0.33000001311302185d)));
    }

    public final void f1(boolean z) {
        boolean T0 = T0();
        ya yaVar = this.a;
        mhc[] mhcVarArr = this.z0;
        if (yaVar != null && this.w0 != T0) {
            this.w0 = T0;
            yaVar.G0();
            for (mhc mhcVar : mhcVarArr) {
                if (mhcVar != null) {
                    mhcVar.G0();
                }
            }
            this.a.h3.O(false);
            this.a.g3.g1(0, 0);
            this.a.post(new dxc(this, (byte) 16));
        }
        if (T0) {
            return;
        }
        for (mhc mhcVar2 : mhcVarArr) {
            if (mhcVar2 != null) {
                g1(mhcVar2, z);
            }
        }
        txc txcVar = this.t0;
        if (txcVar != null) {
            txcVar.post(new dxc(this, (byte) 8));
            this.t0.post(new dxc(this, (byte) 9));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h1(int i) {
        mhc mhcVar = this.z0[i];
        if (mhcVar != null) {
            ya yaVar = this.a;
            int paddingTop = (yaVar != null ? yaVar.getPaddingTop() : 0) + this.u0 + (i == 1 ? ul.M(4.0f) : 0);
            ya yaVar2 = this.a;
            int paddingBottom = (yaVar2 != null ? yaVar2.getPaddingBottom() : 0) + (i == 1 ? ul.M(12.0f) : 0);
            if (mhcVar.getPaddingTop() == paddingTop && mhcVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = mhcVar.canScrollVertically(-1);
            if (i == 1) {
                mhcVar.setPadding(ul.M(9.0f), paddingTop, ul.M(9.0f), paddingBottom);
            } else {
                mhcVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            mhcVar.g3.g1(0, 0);
        }
    }

    public final void i0(boolean z) {
        ul.r(this.T0);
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
        byte b = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Q0, f);
        this.S0 = ofFloat;
        ofFloat.setDuration(z ? 260L : 120L);
        this.S0.setInterpolator(z ? new n63(0.05d, 0.7d, 0.1d, 1.0d) : new n63(0.4d, 0.0d, 0.2d, 1.0d));
        this.S0.addUpdateListener(new gxc(this, (byte) 1));
        this.S0.addListener(new xwc(this, b));
        this.S0.start();
    }

    public final void i1() {
        txc txcVar;
        if (this.n0 != null) {
            boolean v0 = v0();
            if (this.v0 != v0 && (txcVar = this.t0) != null) {
                this.v0 = v0;
                txcVar.invalidate();
            }
            View view = t0() ? (View) this.t0.getParent() : null;
            boolean z = view != null && (this.r0 > 0.0f || this.s0 != null);
            this.n0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            ata ataVar = this.simpleActionBar;
            int height = ataVar != null ? ataVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + ul.M(2.0f);
                this.n0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + ul.M(2.0f);
                float M = (ul.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        ata ataVar;
        if (this.F == null || (ataVar = this.simpleActionBar) == null || !(ataVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.F.getParent() != this.simpleActionBar) {
            ul.D2(this.F);
            this.simpleActionBar.addView(this.F, n0f.c(56.0f, -1));
        }
        this.F.bringToFront();
        this.F.post(new dxc(this, (byte) 16));
    }

    public final void j1() {
        o1d o1dVar = this.o0;
        if (o1dVar == null || this.x0 == null || o1dVar.x == 0.0f) {
            return;
        }
        o1dVar.x = 0.0f;
        o1dVar.c.setVisibility(8);
        o1dVar.invalidate();
    }

    public final void k1() {
        ya yaVar;
        hhc hhcVar;
        w2d w2dVar;
        o75 c = o75.c(this.currentAccount);
        boolean U0 = U0();
        if (U0 && (w2dVar = this.c0) != null) {
            w2dVar.a(c.b(), c.D(this.currentAccount).A(), c.f());
        }
        m1();
        if (U0 == this.d0 || (yaVar = this.a) == null || (hhcVar = yaVar.h3) == null) {
            return;
        }
        hhcVar.O(true);
    }

    public final FrameLayout l0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ul.M(16.0f), ul.M(14.0f), ul.M(16.0f), ul.M(14.0f));
        int i = svb.i6;
        kg0 f0 = svb.f0(getThemedColor(i), 2, -1);
        mwb M = qwb.M(i);
        nvb resourceProvider = getResourceProvider();
        frameLayout.setBackground(f0);
        qwb.j(frameLayout, f0, null, M, resourceProvider);
        qwb.X(textView, svb.G6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setGravity(19);
        frameLayout.addView(textView, n0f.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        qwb.s(imageView, svb.z6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, n0f.e(-2, -2, 21));
        frameLayout.setOnClickListener(new hn3(runnable, (byte) 10));
        textView.setDuplicateParentStateEnabled(true);
        b7f.b(textView, 0.02f, 1.2f);
        this.T.addView(frameLayout, n0f.o(-1, -2));
        return frameLayout;
    }

    public final void l1() {
        o75 c;
        TL_wallet.walletStakingInfo b;
        dxc dxcVar = this.e0;
        ul.r(dxcVar);
        if (this.b0 == null || (b = (c = o75.c(this.currentAccount)).b()) == null || b.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        ro2 ro2Var = new ro2(R.drawable.mini_gram_16, 0);
        ro2Var.d = false;
        spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(b.pending_ton, false));
        spannableStringBuilder.setSpan(new lr4(svb.Di, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int k = c.k();
        this.b0.setText(k > 0 ? fg6.V(null, null, 2131742530, spannableStringBuilder, o75.a(k)) : fg6.V(null, null, 2131742529, spannableStringBuilder));
        if (k > 0) {
            ul.f3(dxcVar, 1000L);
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
        hyc hycVar = this.T;
        FrameLayout frameLayout = this.U;
        Boolean bool = D.i;
        hycVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(D.j)) ? false : true, z2);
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
                a75 a75Var = (a75) obj;
                if (!a75Var.e) {
                    long j2 = a75Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.X.setText(q0(2131742654, j));
        }
        this.T.j(this.W, z3, z2);
        long j3 = x4b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.Z.setText(q0(2131742692, j3));
        }
        this.T.j(this.Y, z4, z2);
        TL_wallet.walletStakingInfo b = o75.c(this.currentAccount).b();
        if (b != null && b.pending_ton > 0) {
            z = true;
        }
        l1();
        this.T.j(this.a0, z, z2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        m69 m69Var = this.V0;
        if (m69Var != null) {
            if (z) {
                m69Var.e();
            }
            return false;
        }
        o1d o1dVar = this.o0;
        if (o1dVar == null || !o1dVar.E) {
            return super.onBackPressed(z);
        }
        if (z) {
            o1dVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        syc sycVar = this.y0;
        if (sycVar != null) {
            sycVar.c();
        }
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.G0();
        }
        mhc r0 = r0();
        if (r0 != null) {
            r0.G0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (yyc.k0.compareAndSet(false, true)) {
            yyc.l0.postRunnable(new eh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, yt7.e4);
        getNotificationCenter().b(this, yt7.B3);
        getNotificationCenter().b(this, yt7.f4);
        getNotificationCenter().b(this, yt7.g4);
        getNotificationCenter().b(this, yt7.s0);
        c D = c.D(this.currentAccount);
        w65 B = D.B();
        this.M0 = B;
        dxc dxcVar = this.O0;
        ArrayList arrayList = B.d;
        if (!arrayList.contains(dxcVar)) {
            arrayList.add(dxcVar);
        }
        kn3 kn3Var = this.c1;
        if (kn3Var != null) {
            kn3Var.run();
        }
        int i = D.F;
        D.F = i + 1;
        HashSet hashSet = D.G;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            D.d0();
        }
        this.c1 = new kn3((Object) D, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TL_account.getPassword(), new sc(b), new x6b(this, (byte) 12));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        m69 m69Var = this.V0;
        if (m69Var != null) {
            m69Var.g();
            ul.D2(this.V0);
            this.V0 = null;
        }
        ul.r(this.T0);
        ValueAnimator valueAnimator = this.S0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        a1d a1dVar = this.p0;
        if (a1dVar != null) {
            a1dVar.p();
        }
        kyc kycVar = this.e;
        if (kycVar != null) {
            kycVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.s0;
        if (valueAnimator2 != null) {
            this.s0 = null;
            valueAnimator2.cancel();
        }
        w65 w65Var = this.M0;
        if (w65Var != null) {
            w65Var.d.remove(this.O0);
        }
        X0();
        syc sycVar = this.y0;
        if (sycVar != null) {
            sycVar.b(null);
        }
        getNotificationCenter().n(this, yt7.e4);
        getNotificationCenter().n(this, yt7.B3);
        getNotificationCenter().n(this, yt7.f4);
        getNotificationCenter().n(this, yt7.g4);
        getNotificationCenter().n(this, yt7.s0);
        ul.r(this.e0);
        ul.D2(this.F);
        b bVar = this.L0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        kn3 kn3Var = this.c1;
        if (kn3Var != null) {
            kn3Var.run();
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
        db6 db6Var = this.f0;
        if (db6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) db6Var.getLayoutParams();
            layoutParams.bottomMargin = ul.M(24.0f) + i4;
            this.f0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        m69 m69Var = this.V0;
        if (m69Var != null) {
            m69Var.g();
            ul.D2(this.V0);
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
        alertDialog$Builder.a.U = ul.U2(fg6.M0(2131746178, null));
        alertDialog$Builder.j(fg6.M0(2131746975, null), new exc(this));
        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
        int i2 = svb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, svb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ata ataVar = this.simpleActionBar;
        if (ataVar != null) {
            ataVar.post(new dxc(this, (byte) 15));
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
            kyc kycVar = this.e;
            if (kycVar != null && this.J0 != null && this.K0 != null) {
                d1(kycVar.getStickerStyle());
            }
            db6 db6Var = this.f0;
            if (db6Var != null) {
                db6Var.invalidate();
            }
            TextView textView = this.X;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.Z;
            if (textView2 != null) {
                textView2.invalidate();
            }
            hyc hycVar = this.T;
            if (hycVar != null) {
                hycVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        ata ataVar = this.simpleActionBar;
        if (ataVar != null && ataVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.P0 = view2;
            view2.setOutlineProvider(null);
            this.P0.setTranslationZ(ul.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.n0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.n0));
            }
            frameLayout.addView(this.P0, indexOfChild, n0f.e(-1, 0, 48));
            this.P0.setBackground(getBaseSimpleGlass().b(this.P0));
            this.simpleActionBar.setBackground(null);
        }
        ata ataVar2 = this.simpleActionBar;
        if (ataVar2 != null) {
            ataVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(ul.M(20.0f));
        }
        getBaseSimpleGlass().o = new ps0(this, (byte) 12);
    }

    public final CharSequence q0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        ro2 ro2Var = new ro2(R.drawable.mini_gram_16, 0);
        ro2Var.d = false;
        spannableStringBuilder.setSpan(ro2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.s(j, false));
        spannableStringBuilder.setSpan(new lr4(svb.Di, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return fg6.V(null, null, i, spannableStringBuilder);
    }

    public final mhc r0() {
        if (t0()) {
            os1 os1Var = this.x0;
            View currentView = os1Var == null ? null : os1Var.getCurrentView();
            if (currentView instanceof mhc) {
                return (mhc) currentView;
            }
        }
        return null;
    }

    public final boolean t0() {
        txc txcVar;
        if (this.w0 || (txcVar = this.t0) == null || !txcVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.t0.getParent();
        ya yaVar = this.a;
        return parent == yaVar.g3.m(yaVar.h3.E.size() - 1);
    }

    public final boolean u0() {
        View m;
        ya yaVar = this.a;
        return yaVar != null && (m = yaVar.g3.m(this.h)) != null && this.G0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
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
        txc txcVar = this.t0;
        return txcVar != null && this.a != null && (txcVar.getParent() instanceof View) && ((View) this.t0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y0(Context context, hta htaVar, View view) {
        c D = c.D(this.currentAccount);
        final sy5 L = sy5.L(this, view);
        L.d0(0.0f, -ul.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        sy5 M = L.M();
        M.b(R.drawable.ic_ab_back, fg6.M0(2131742785, null), new uo1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        jxc jxcVar = new jxc(this, linearLayout, D, L, (byte) 0);
        M.r(scrollView, n0f.o(-1, yt7.U5));
        L.b(R.drawable.wallet_globe, fg6.M0(2131742741, null), new oyb((Object) jxcVar, (Object) L, (Object) M, (byte) 25), false);
        c8 B = L.B();
        v63 v63Var = D.h;
        String i = v63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fg6.M0(2131748523, null));
            spannableStringBuilder.setSpan(new of6(ul.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final jxc jxcVar2 = new jxc(D, new boolean[]{v63Var.f() != null}, B, jxcVar);
        this.Y0.add(jxcVar2);
        jxcVar.run();
        L.b(R.drawable.wallet_lock, fg6.M0(2131747332, null), new Runnable(this) { // from class: kxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                sy5 sy5Var = L;
                wyc wycVar = this.b;
                wycVar.getClass();
                switch (b3) {
                    case 0:
                        sy5Var.v();
                        wycVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        sy5Var.v();
                        wycVar.presentFragment(new j1d());
                        break;
                    case 2:
                        sy5Var.v();
                        wycVar.presentFragment(new e3d());
                        break;
                    default:
                        sy5Var.v();
                        wyc.N0(wycVar.getParentActivity(), wycVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, fg6.M0(2131742672, null), new Runnable(this) { // from class: kxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                sy5 sy5Var = L;
                wyc wycVar = this.b;
                wycVar.getClass();
                switch (b3) {
                    case 0:
                        sy5Var.v();
                        wycVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        sy5Var.v();
                        wycVar.presentFragment(new j1d());
                        break;
                    case 2:
                        sy5Var.v();
                        wycVar.presentFragment(new e3d());
                        break;
                    default:
                        sy5Var.v();
                        wyc.N0(wycVar.getParentActivity(), wycVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        boolean z = !D.g.d.isEmpty();
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, fg6.M0(2131742749, null), new Runnable(this) { // from class: kxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                sy5 sy5Var = L;
                wyc wycVar = this.b;
                wycVar.getClass();
                switch (b32) {
                    case 0:
                        sy5Var.v();
                        wycVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        sy5Var.v();
                        wycVar.presentFragment(new j1d());
                        break;
                    case 2:
                        sy5Var.v();
                        wycVar.presentFragment(new e3d());
                        break;
                    default:
                        sy5Var.v();
                        wyc.N0(wycVar.getParentActivity(), wycVar.getResourceProvider());
                        break;
                }
            }
        }, z);
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, fg6.M0(2131742460, null), new Runnable(this) { // from class: kxc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                sy5 sy5Var = L;
                wyc wycVar = this.b;
                wycVar.getClass();
                switch (b32) {
                    case 0:
                        sy5Var.v();
                        wycVar.presentFragment(PasscodeActivity.n0());
                        break;
                    case 1:
                        sy5Var.v();
                        wycVar.presentFragment(new j1d());
                        break;
                    case 2:
                        sy5Var.v();
                        wycVar.presentFragment(new e3d());
                        break;
                    default:
                        sy5Var.v();
                        wyc.N0(wycVar.getParentActivity(), wycVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        jta simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(ul.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                ata ataVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                jta menuOverlay = ataVar.getMenuOverlay();
                if (menuOverlay != null && htaVar.getParent() == ataVar.d) {
                    menuOverlay.f(ataVar, htaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new fy0(simpleMenuOverlay, (byte) 3);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: ixc
                        public final /* synthetic */ wyc b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            jxc jxcVar3 = jxcVar2;
                            wyc wycVar = this.b;
                            switch (b5) {
                                case 0:
                                    wycVar.Y0.remove(jxcVar3);
                                    break;
                                default:
                                    wycVar.Y0.remove(jxcVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: ixc
            public final /* synthetic */ wyc b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                jxc jxcVar3 = jxcVar2;
                wyc wycVar = this.b;
                switch (b5) {
                    case 0:
                        wycVar.Y0.remove(jxcVar3);
                        break;
                    default:
                        wycVar.Y0.remove(jxcVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void z0() {
        q11.u(getParentActivity(), c.D(this.currentAccount).j);
    }
}
