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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.tlgen.TLMethod_wallet_getTransactionsByIDs;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ycd extends ltc implements r28 {
    public static Typeface h1;
    public eu1 A0;
    public tcd B0;
    public LinearLayout D0;
    public kp E0;
    public kp F0;
    public idd G0;
    public View H;
    public ocd H0;
    public b9c I;
    public float I0;
    public boolean J;
    public float J0;
    public r7c K0;
    public float L0;
    public d81 M0;
    public d81 N0;
    public b O0;
    public pe5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public ubd V;
    public ValueAnimator V0;
    public icd W;
    public FrameLayout X;
    public c4b X0;
    public TextView Y;
    public dg9 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public lcd e;
    public TextView e0;
    public boolean e1;
    public jcd f;
    public bhd f0;
    public l53 f1;
    public boolean g0;
    public i4b g1;
    public int h;
    public tj6 i0;
    public jcd j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public mcd n;
    public boolean o0;
    public n4d p0;
    public FrameLayout q0;
    public int r;
    public ufd r0;
    public boolean s;
    public dfd s0;
    public float u0;
    public ValueAnimator v0;
    public ubd w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final l2b w = new l2b((Object) this, (byte) 17);
    public final a04 x = new a04(this, 3);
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
    public final gbd h0 = new gbd(this, 5);
    public int n0 = 0;
    public String t0 = "";
    public final ptc[] C0 = new ptc[2];
    public final gbd R0 = new gbd(this, 6);
    public final gbd W0 = new gbd(this, 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = h1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface r1 = cn.r1("fonts/rmono.ttf");
            h1 = r1;
            return r1;
        }
        bm.e();
        Typeface build = new Typeface.Builder(context.getAssets(), "fonts/rmono_var.ttf").setFontVariationSettings("'wght' 500").setWeight(500).build();
        h1 = build;
        return build;
    }

    public static boolean E0(String str) {
        if (str != null) {
            return "t.me".equalsIgnoreCase(str) || "telegram.me".equalsIgnoreCase(str) || "telegram.dog".equalsIgnoreCase(str);
        }
        return false;
    }

    public static boolean F0(Uri uri) {
        String scheme = uri.getScheme();
        if (!"ton".equalsIgnoreCase(scheme) && !"tc".equalsIgnoreCase(scheme)) {
            if (("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme)) && E0(uri.getHost())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || (!"sendgrams".equalsIgnoreCase(pathSegments.get(0)) && z1(uri) == null)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [o4d, xbd] */
    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, xwc xwcVar, vwc vwcVar, byte[] bArr, pk2 pk2Var, z6c z6cVar) {
        TL_wallet.nftItem nftitem;
        az7[] az7VarArr;
        View[] viewArr;
        vwc vwcVar2;
        LinearLayout r0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ndb ndbVar = new ndb(context, i, 0L, z6cVar, null);
                ndbVar.j3 = wallettransaction;
                c98 c = c98.c(wallettransaction);
                ndbVar.Z1.setStatusPill(c != null ? c.e() : null);
                ndbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                ndbVar.show();
                return;
            }
        }
        az7[] az7VarArr2 = new az7[1];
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
        if (xwcVar == null && pk2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? xbdVar = new xbd(context, z6cVar, arrayList, J, i, rect, viewArr);
            xbdVar.setPosition(i2);
            az7VarArr = az7VarArr2;
            xbdVar.setAdapter(new ybd(arrayList, context, z6cVar, rect, i, az7VarArr2));
            vwcVar2 = vwcVar;
            r0 = xbdVar;
        } else {
            az7VarArr = az7VarArr2;
            viewArr = viewArr2;
            vwcVar2 = vwcVar;
            r0 = r0(context, i, wallettransaction, xwcVar, vwcVar, bArr, pk2Var, z6cVar, az7VarArr, false);
        }
        az7[] az7VarArr3 = az7VarArr;
        zbd zbdVar = new zbd(context, r0, z6cVar, r0, viewArr, context);
        az7VarArr3[0] = zbdVar;
        if ((r0 instanceof o4d) && vwcVar2 != null) {
            zbdVar.m(new l9d(vwcVar2, wallettransaction, (byte) 7));
        }
        az7VarArr3[0].r0(xwcVar != null);
        az7 az7Var = az7VarArr3[0];
        az7Var.U0 = false;
        az7Var.show();
    }

    public static void X0(Context context, z6c z6cVar) {
        h01 h = hd9.h(1, z6cVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cn.M(16.0f);
        int i = d7c.b5;
        Drawable Z = d7c.Z(M, d7c.u0(i, z6cVar));
        b8c M2 = f8c.M(i);
        frameLayout.setBackground(Z);
        f8c.j(frameLayout, Z, M2, null, z6cVar);
        frameLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, eff.c(-2.0f, -1));
        linearLayout.addView(new ded(v28.p2, context, false), eff.t(v28.p2, v28.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131742539, null));
        f8c.X(textView, d7c.d5, z6cVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(cn.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(uo6.M0(2131742538, null));
        int i2 = d7c.t6;
        f8c.X(l, i2, z6cVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(cn.M(1.0f), 1.0f);
        linearLayout.addView(l, eff.t(-1, -2, 1, 0, 0, 0, 24));
        qcd qcdVar = new qcd(context, z6cVar);
        qcdVar.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        qcdVar.a(R.drawable.wallet_learn_instant, uo6.M0(2131742441, null), uo6.M0(2131742440, null));
        linearLayout.addView(qcdVar, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        qcd qcdVar2 = new qcd(context, z6cVar);
        qcdVar2.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        qcdVar2.a(R.drawable.wallet_learn_fees, uo6.M0(2131742510, null), uo6.M0(2131742509, null));
        linearLayout.addView(qcdVar2, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        qcd qcdVar3 = new qcd(context, z6cVar);
        qcdVar3.setPadding(cn.M(0.0f), cn.M(8.0f), cn.M(0.0f), cn.M(8.0f));
        qcdVar3.a(R.drawable.wallet_learn_verified, uo6.M0(2131742626, null), uo6.M0(2131742625, null));
        linearLayout.addView(qcdVar3, eff.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        d81 g = bxb.g(24, z6cVar, context, true);
        g.setText(uo6.M0(2131742543, null));
        linearLayout.addView(g, eff.t(-1, 48, 1, 0, 0, 0, 0));
        slf.b(g, 0.02f, 1.1f);
        tj6 tj6Var = new tj6(context, null);
        f8c.X(tj6Var, i2, z6cVar);
        tj6Var.setTextSize(1, 13.0f);
        tj6Var.setGravity(17);
        tj6Var.setText(j1(uo6.M0(2131742366, null), d7c.Rc, z6cVar, new zi1(context, (byte) 26)));
        linearLayout.addView(tj6Var, eff.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        h01[] h01VarArr = {h};
        h01VarArr[0].n0(true);
        h01VarArr[0].E();
        g.setOnClickListener(new g5(h01VarArr, (byte) 8));
        h01VarArr[0].show();
    }

    public static void Y0(int i, z6c z6cVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, z6cVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final m98 m98Var, final z6c z6cVar) {
        final h01 h01Var = new h01(1, z6cVar, context, false);
        h01Var.o0(-12207881);
        h01Var.F(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new xcd());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, eff.f(-2.0f, -1, 55, cn.M(12.0f), cn.M(30.0f), cn.M(12.0f), cn.M(12.0f) + cn.n));
        wcd wcdVar = new wcd(context, str);
        if (!z) {
            wcdVar.b.setText(uo6.M0(2131746064, null));
        }
        linearLayout.addView(wcdVar, eff.r(v28.K4, v28.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131742463, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(cn.M(1.0f), 1.0f);
        linearLayout.addView(textView, eff.t(-1, -2, 1, 24, 0, 24, 20));
        final d81 d81Var = new d81(null, context, true);
        d81Var.setRoundRadius(24);
        d81Var.setColor(-1);
        d81Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new nr2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131742624, null));
        } else {
            nr2 nr2Var = new nr2(R.drawable.mini_gram_24, 0);
            nr2Var.c(cn.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(nr2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) uo6.M0(2131742439, null));
        }
        d81Var.setText(spannableStringBuilder);
        linearLayout.addView(d81Var, eff.t(-1, 48, 1, 0, 0, 0, 0));
        byte b = 8;
        if (!z) {
            textView.setVisibility(8);
            d81Var.setVisibility(m98Var != null ? 0 : 8);
        }
        View l = pl4.l(context, R.drawable.ic_close_white);
        l.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        l.setContentDescription(uo6.M0(2131751964, null));
        slf.a(l);
        frameLayout.addView(l, eff.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        h01Var.Q = frameLayout;
        h01Var.w = true;
        h01Var.w0 = false;
        h01Var.x0 = false;
        h01Var.F(-12207881);
        l.setOnClickListener(new mi(h01Var, (byte) 7));
        wcdVar.f = new nz2(str, b);
        h01Var.show();
        h01Var.t0(-12207881);
        cn.s3(h01Var, -12207881, false, null);
        cn.m3(h01Var, false);
        if (Build.VERSION.SDK_INT >= 29 && h01Var.getWindow() != null) {
            h01Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        d81Var.setOnClickListener(new View.OnClickListener() { // from class: ibd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                h01 h01Var2 = h01Var;
                if (!z2) {
                    h01Var2.dismiss();
                    m98Var.run();
                    return;
                }
                d81 d81Var2 = d81Var;
                if (d81Var2.U) {
                    return;
                }
                d81Var2.setLoading(true);
                nbd nbdVar = new nbd(d81Var2, h01Var2, z6cVar, (byte) 0);
                int i2 = i;
                c F = c.F(i2);
                F.H0(new vcc(i2, nbdVar, F, (byte) 5));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, z6c z6cVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new jj1(i, z6cVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0621  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x054d  */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout r0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, xwc xwcVar, vwc vwcVar, byte[] bArr, pk2 pk2Var, final z6c z6cVar, az7[] az7VarArr, boolean z) {
        String A;
        String str;
        acd acdVar;
        TextView textView;
        ImageView imageView;
        float f;
        byte b;
        int i2;
        l2c l2cVar;
        SpannableString[] spannableStringArr;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        TL_wallet.walletTransaction wallettransaction2;
        ImageView imageView2;
        TextView[] textViewArr;
        bcd bcdVar;
        int i3;
        dcd dcdVar;
        final az7[] az7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        float f2;
        z6c z6cVar2 = z6cVar;
        boolean z2 = xwcVar != null;
        final ?? j = hd9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, eff.o(-1, 56));
        int i4 = d7c.A6;
        d7c.u0(i4, z6cVar2);
        int i5 = d7c.c6;
        int u0 = d7c.u0(i5, z6cVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView3, i4, z6cVar2, mode);
        k3a d0 = d7c.d0(u0, 1, -1);
        b8c M = f8c.M(i5);
        imageView3.setBackground(d0);
        f8c.j(imageView3, d0, null, M, z6cVar2);
        imageView3.setContentDescription(uo6.M0(2131751964, null));
        frameLayout.addView(imageView3, eff.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        f8c.s(imageView4, i4, z6cVar2, mode);
        k3a d02 = d7c.d0(u0, 1, -1);
        b8c M2 = f8c.M(i5);
        imageView4.setBackground(d02);
        f8c.j(imageView4, d02, null, M2, z6cVar2);
        imageView4.setContentDescription(uo6.M0(2131754834, null));
        imageView4.setVisibility(xwcVar != null ? 8 : 0);
        frameLayout.addView(imageView4, eff.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, eff.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        ded dedVar = new ded(v28.E1, context, z);
        dedVar.setTag(ded.class);
        linearLayout2.addView(dedVar, eff.t(v28.E1, v28.E1, 1, 0, 0, 0, -8));
        acd acdVar2 = new acd(context);
        acdVar2.setSingleLine(true);
        acdVar2.setGravity(17);
        acdVar2.setIncludeFontPadding(false);
        acdVar2.setTextSize(1, 40.0f);
        acdVar2.setTypeface(cn.o());
        linearLayout2.addView(acdVar2, eff.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = d7c.t6;
        f8c.X(textView2, i6, z6cVar2);
        linearLayout2.addView(textView2, eff.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(d7c.J(cn.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, eff.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, eff.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(uo6.M0(2131742523, null));
            pl4.w(textView3, i4, z6cVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, eff.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            yg0 yg0Var = new yg0(context);
            yg0Var.setRoundRadius(cn.M(12.0f));
            yg0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            f8c.x(yg0Var, mutate, i6, z6cVar2, mode);
            tz5 c = eq2.c(nftitem, false);
            if (c != null) {
                yg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                yg0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(yg0Var, eff.r(v28.E1, v28.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? uo6.M0(2131742619, null) : nftitem.name);
            pl4.w(textView4, i4, z6cVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, eff.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (xwcVar != null) {
                    float f3 = 15.0f;
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            f8b f8bVar = new f8b(z6cVar2, context, false);
                            f8bVar.r = false;
                            f8bVar.setTextSize(1, 15.0f);
                            f8c.X(f8bVar, i4, z6cVar2);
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
                            v5c v5cVar = new v5c();
                            v5cVar.a |= 256;
                            spannableString.setSpan(new w5c(v5cVar, 0), 0, spannableString.length(), 33);
                            f8bVar.setText(spannableString);
                            qg7 qg7Var = new qg7(0, false, false, null);
                            qg7Var.x = false;
                            qg7Var.w = Integer.valueOf(d7c.u0(d7c.Sl, z6cVar2));
                            f8bVar.setBackground(qg7Var);
                            f8bVar.setPadding(cn.M(19.0f), cn.M(6.0f), cn.M(f2), cn.M(11.0f));
                            linearLayout2.addView(f8bVar, eff.t(-2, -2, 1, 32, 15, 32, 0));
                            slf.a(f8bVar);
                            i2 = 1;
                            acdVar = acdVar2;
                            textView = textView2;
                            imageView = imageView4;
                            b = 8;
                            z6cVar2 = z6cVar;
                            f8bVar.setOnClickListener(new ob3(new boolean[]{false}, az7VarArr, z6cVar, f8bVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            l2c l2cVar2 = new l2c(context, z6cVar2);
                            j.addView(l2cVar2, eff.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (xwcVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = cn.M(22.0f);
                                int M4 = cn.M(22.0f);
                                int i8 = d7c.U6;
                                ShapeDrawable a0 = d7c.a0(M3, M4, d7c.u0(i8, z6cVar2));
                                b8c M5 = f8c.M(i8);
                                frameLayout3.setBackground(a0);
                                f8c.j(frameLayout3, a0, M5, null, z6cVar2);
                                final l9d l9dVar = new l9d(textViewArr2, spannableStringArr2, b);
                                final Runnable[] runnableArr = new Runnable[1];
                                z6c z6cVar3 = z6cVar2;
                                l2cVar = l2cVar2;
                                final zm0 zm0Var = new zm0(runnableArr, textViewArr2, i, z6cVar3, wallettransaction, strArr2, zArr2, bArr);
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                bcd bcdVar2 = new bcd(context, z6cVar3);
                                bcdVar2.setHint(uo6.M0(2131742482, null));
                                bcdVar2.setText(strArr2[0]);
                                bcdVar2.setPadding(cn.M(16.0f), cn.M(f), cn.M(64.0f), cn.M(12.0f));
                                int i9 = d7c.A6;
                                f8c.X(bcdVar2, i9, z6cVar3);
                                b8c K = f8c.K(0.65f, i9);
                                spannableStringArr = spannableStringArr2;
                                f8c.n(bcdVar2, 1, K.a, -1, 2, K.d, z6cVar);
                                z6cVar2 = z6cVar;
                                bcdVar2.setMaxLines(4);
                                frameLayout3.addView(bcdVar2, eff.d(-1, -2.0f, v28.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                bcdVar2.addTextChangedListener(new ccd(strArr2, l9dVar, runnableArr, zm0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = j;
                                    bcdVar = bcdVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    slf.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, eff.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    f8c.s(imageView6, zArr2[0] ? d7c.xi : d7c.t6, z6cVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i10 = d7c.c6;
                                    strArr = strArr2;
                                    k3a d03 = d7c.d0(d7c.u0(i10, z6cVar2), 1, -1);
                                    b8c M6 = f8c.M(i10);
                                    imageView6.setBackground(d03);
                                    f8c.j(imageView6, d03, null, M6, z6cVar2);
                                    final ss5[] ss5VarArr = new ss5[1];
                                    bcdVar = bcdVar2;
                                    imageView2 = imageView3;
                                    zArr = zArr2;
                                    r1 = j;
                                    viewGroup = frameLayout3;
                                    z6cVar2 = z6cVar;
                                    frameLayout4.setOnClickListener(new View.OnClickListener() { // from class: pbd
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new sb1(imageView6, new AtomicBoolean(), zArr3, z6cVar, (byte) 1));
                                            duration.setInterpolator(k93.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            ss5[] ss5VarArr2 = ss5VarArr;
                                            ss5 ss5Var = ss5VarArr2[0];
                                            if (ss5Var != null) {
                                                ss5Var.f(true);
                                                ss5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                ss5 ss5Var2 = new ss5(context, 3);
                                                ss5VarArr2[0] = ss5Var2;
                                                ss5Var2.t();
                                                ss5Var2.setPadding(cn.M(10.0f), 0, cn.M(10.0f), 0);
                                                ss5Var2.v(uo6.M0(zArr3[0] ? 2131742470 : 2131742464, null));
                                                ss5Var2.setTranslationY(-(cn.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                ss5Var2.q(1.0f, -cn.M(26.0f));
                                                ss5Var2.s(20.0f);
                                                ss5Var2.u(cn.M(12.0f), cn.M(4.0f), d7c.q1(0.25f, -16777216));
                                                frameLayout5.addView(ss5Var2, eff.e(-1, v28.d3, 87));
                                                ss5Var2.y();
                                                ss5Var2.u0 = new pi(ss5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            l9dVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            zm0 zm0Var2 = zm0Var;
                                            cn.r(zm0Var2);
                                            cn.h3(zm0Var2, 1000L);
                                        }
                                    });
                                    viewGroup.addView(frameLayout4, eff.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, eff.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                l2cVar = l2cVar2;
                                spannableStringArr = spannableStringArr2;
                                linearLayout = j;
                                strArr = strArr2;
                                zArr = zArr2;
                                wallettransaction2 = wallettransaction;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                bcdVar = null;
                            }
                            d81 g = bxb.g(24, z6cVar2, context, true);
                            g.setText(uo6.M0(2131747396, null));
                            linearLayout.addView(g, eff.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b2 = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            js5 js5Var = new js5(linearLayout, acdVar, textView, az7VarArr, z6cVar2, i, l2cVar, xwcVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new l9d(js5Var, wallettransactionArr, (byte) 9));
                            js5Var.a(wallettransaction2);
                            if (z2) {
                                i3 = i;
                                dcdVar = null;
                            } else {
                                i3 = i;
                                dcd dcdVar2 = new dcd(i3, wallettransactionArr, js5Var);
                                if (wallettransaction2.preview) {
                                    c F = c.F(i3);
                                    String str2 = wallettransaction2.id;
                                    z08 z08Var = new z08((Object) wallettransaction2, (Object) js5Var, (Object) wallettransactionArr, (byte) 17);
                                    HashMap hashMap = F.O;
                                    b bVar = F.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i11 = 0;
                                        while (i11 < size) {
                                            Object obj = arrayList.get(i11);
                                            i11++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                z08Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        z08Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        TLMethod_wallet_getTransactionsByIDs tLMethod_wallet_getTransactionsByIDs = new TLMethod_wallet_getTransactionsByIDs();
                                        tLMethod_wallet_getTransactionsByIDs.id.add(str2);
                                        ConnectionsManager.getInstance(F.a).sendRequestTyped(tLMethod_wallet_getTransactionsByIDs, new oc(b2), new o((Object) F, (Object) z08Var, (Object) str2, (byte) 15));
                                    }
                                }
                                dcdVar = dcdVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new ecd(js5Var, wallettransactionArr, dcdVar, i3, vwcVar, az7VarArr, strArr3, zArr3));
                            if (xwcVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                g.setText(uo6.V(null, null, 2131742443, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? uo6.M0(2131742619, null) : wallettransaction2.nft.name : c.y(Math.abs(wallettransaction2.amount), false)));
                                az7VarArr2 = az7VarArr;
                                g.setOnClickListener(new li5(g, bcdVar, xwcVar, strArr3, zArr3, az7VarArr2, z6cVar, (byte) 2));
                            } else {
                                az7VarArr2 = az7VarArr;
                                if (pk2Var != null) {
                                    g.setText(uo6.M0(2131742483, null));
                                    g.setOnClickListener(new i1c(pk2Var, az7VarArr2, (byte) 20));
                                } else {
                                    g.setOnClickListener(new View.OnClickListener() { // from class: obd
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b2;
                                            az7[] az7VarArr3 = az7VarArr2;
                                            switch (b3) {
                                                case 0:
                                                    az7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    az7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b3 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: obd
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b32 = b3;
                                    az7[] az7VarArr3 = az7VarArr2;
                                    switch (b32) {
                                        case 0:
                                            az7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            az7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new xf(az7VarArr2, z6cVar, i, imageView7, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        f8b f8bVar2 = new f8b(context);
                        f8bVar2.setTextSize(1, 15.0f);
                        f8c.X(f8bVar2, i4, z6cVar2);
                        f = 11.0f;
                        f8bVar2.setText(s24.m(wallettransaction.comment, f8bVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        f8bVar2.setTextIsSelectable(true);
                        qg7 qg7Var2 = new qg7(0, false, false, null);
                        qg7Var2.x = false;
                        qg7Var2.w = Integer.valueOf(d7c.u0(d7c.Sl, z6cVar2));
                        f8bVar2.setBackground(qg7Var2);
                        f8bVar2.setPadding(cn.M(19.0f), cn.M(9.0f), cn.M(15.0f), cn.M(8.0f));
                        linearLayout2.addView(f8bVar2, eff.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    acdVar = acdVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    acdVar = acdVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                b = 8;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                l2c l2cVar22 = new l2c(context, z6cVar2);
                j.addView(l2cVar22, eff.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (xwcVar != null) {
                }
                d81 g2 = bxb.g(24, z6cVar2, context, true);
                g2.setText(uo6.M0(2131747396, null));
                linearLayout.addView(g2, eff.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b22 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                js5 js5Var2 = new js5(linearLayout, acdVar, textView, az7VarArr, z6cVar2, i, l2cVar, xwcVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new l9d(js5Var2, wallettransactionArr2, (byte) 9));
                js5Var2.a(wallettransaction2);
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new ecd(js5Var2, wallettransactionArr2, dcdVar, i3, vwcVar, az7VarArr, strArr32, zArr32));
                if (xwcVar != null) {
                }
                final byte b32 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: obd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b322 = b32;
                        az7[] az7VarArr3 = az7VarArr2;
                        switch (b322) {
                            case 0:
                                az7VarArr3[0].dismiss();
                                break;
                            default:
                                az7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new xf(az7VarArr2, z6cVar, i, imageView72, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            A = walletTransactionPeer.address;
        } else {
            A = c.F(i).A();
        }
        str = A;
        if (xwcVar != null) {
        }
        i2 = 1;
        b = 8;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        l2c l2cVar222 = new l2c(context, z6cVar2);
        j.addView(l2cVar222, eff.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (xwcVar != null) {
        }
        d81 g22 = bxb.g(24, z6cVar2, context, true);
        g22.setText(uo6.M0(2131747396, null));
        linearLayout.addView(g22, eff.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b222 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        js5 js5Var22 = new js5(linearLayout, acdVar, textView, az7VarArr, z6cVar2, i, l2cVar, xwcVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new l9d(js5Var22, wallettransactionArr22, (byte) 9));
        js5Var22.a(wallettransaction2);
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new ecd(js5Var22, wallettransactionArr22, dcdVar, i3, vwcVar, az7VarArr, strArr322, zArr322));
        if (xwcVar != null) {
        }
        final byte b322 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: obd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3222 = b322;
                az7[] az7VarArr3 = az7VarArr2;
                switch (b3222) {
                    case 0:
                        az7VarArr3[0].dismiss();
                        break;
                    default:
                        az7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new xf(az7VarArr2, z6cVar, i, imageView722, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
    }

    public static void r1(ptc ptcVar, boolean z) {
        boolean canScrollVertically = ptcVar.canScrollVertically(-1);
        ptcVar.j3.O(z);
        ptcVar.e0();
        if (canScrollVertically) {
            return;
        }
        ptcVar.i3.g1(0, 0);
    }

    public static String v0(String str) {
        StringBuilder sb = new StringBuilder((str.length() / 4) + str.length());
        for (int i = 0; i < str.length(); i++) {
            if (i > 0 && i % 4 == 0) {
                sb.append(' ');
            }
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static CharSequence w0(String str, Runnable runnable) {
        if (TextUtils.isEmpty(str)) {
            return uo6.M0(2131742333, null);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        while (true) {
            char c = '\n';
            if (i >= str.length()) {
                spannableStringBuilder.setSpan(new q1((Object) str, runnable, (byte) c), 0, spannableStringBuilder.length(), 33);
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

    public static SpannableStringBuilder x0(int i, long j, z6c z6cVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        nr2 nr2Var = new nr2(R.drawable.wallet_gram_small, 2);
        nr2Var.d = false;
        nr2Var.c(cn.M(16.0f));
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new dx4(d7c.t6, z6cVar), length, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static Uri y1(String str) {
        Uri parse = Uri.parse(str.trim());
        if (parse.getScheme() == null) {
            Uri parse2 = Uri.parse("https://" + str.trim());
            if (E0(parse2.getHost())) {
                return parse2;
            }
        }
        return parse;
    }

    public static String z1(Uri uri) {
        if (!E0(uri.getHost())) {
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

    public final boolean B0() {
        ubd ubdVar;
        if (this.z0 || (ubdVar = this.w0) == null || !ubdVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.w0.getParent();
        za zaVar = this.a;
        return parent == zaVar.i3.m(zaVar.j3.H.size() - 1);
    }

    public final boolean C0() {
        View m;
        za zaVar = this.a;
        return zaVar != null && (m = zaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean D0() {
        ubd ubdVar = this.w0;
        return ubdVar != null && this.a != null && (ubdVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(Context context, c4b c4bVar, View view) {
        c F = c.F(this.currentAccount);
        final d76 L = d76.L(this, view);
        L.d0(0.0f, -cn.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        d76 M = L.M();
        M.b(R.drawable.ic_ab_back, uo6.M0(2131742636, null), new wq1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        u7d u7dVar = new u7d(this, linearLayout, F, L, (byte) 3);
        M.r(scrollView, eff.o(-1, v28.U5));
        L.b(R.drawable.wallet_globe, uo6.M0(2131742591, null), new l1d(u7dVar, L, M, (byte) 8), false);
        c8 B = L.B();
        s93 s93Var = F.h;
        String i = s93Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(uo6.M0(2131748418, null));
            spannableStringBuilder.setSpan(new do6(cn.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final u7d u7dVar2 = new u7d(F, new boolean[]{s93Var.f() != null}, B, u7dVar, (byte) 4);
        this.b1.add(u7dVar2);
        u7dVar.run();
        L.b(R.drawable.wallet_lock, uo6.M0(2131747222, null), new Runnable(this) { // from class: mbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                d76 d76Var = L;
                ycd ycdVar = this.b;
                ycdVar.getClass();
                switch (b3) {
                    case 0:
                        d76Var.v();
                        ycdVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        d76Var.v();
                        ycdVar.presentFragment(new pfd());
                        break;
                    case 2:
                        d76Var.v();
                        ycdVar.presentFragment(new jhd());
                        break;
                    default:
                        d76Var.v();
                        ycd.X0(ycdVar.getParentActivity(), ycdVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, uo6.M0(2131742522, null), new Runnable(this) { // from class: mbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                d76 d76Var = L;
                ycd ycdVar = this.b;
                ycdVar.getClass();
                switch (b3) {
                    case 0:
                        d76Var.v();
                        ycdVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        d76Var.v();
                        ycdVar.presentFragment(new pfd());
                        break;
                    case 2:
                        d76Var.v();
                        ycdVar.presentFragment(new jhd());
                        break;
                    default:
                        d76Var.v();
                        ycd.X0(ycdVar.getParentActivity(), ycdVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, uo6.M0(2131742599, null), new Runnable(this) { // from class: mbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                d76 d76Var = L;
                ycd ycdVar = this.b;
                ycdVar.getClass();
                switch (b32) {
                    case 0:
                        d76Var.v();
                        ycdVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        d76Var.v();
                        ycdVar.presentFragment(new pfd());
                        break;
                    case 2:
                        d76Var.v();
                        ycdVar.presentFragment(new jhd());
                        break;
                    default:
                        d76Var.v();
                        ycd.X0(ycdVar.getParentActivity(), ycdVar.getResourceProvider());
                        break;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, uo6.M0(2131742306, null), new Runnable(this) { // from class: mbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                d76 d76Var = L;
                ycd ycdVar = this.b;
                ycdVar.getClass();
                switch (b32) {
                    case 0:
                        d76Var.v();
                        ycdVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        d76Var.v();
                        ycdVar.presentFragment(new pfd());
                        break;
                    case 2:
                        d76Var.v();
                        ycdVar.presentFragment(new jhd());
                        break;
                    default:
                        d76Var.v();
                        ycd.X0(ycdVar.getParentActivity(), ycdVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        e4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(cn.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                v3b v3bVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                e4b menuOverlay = v3bVar.getMenuOverlay();
                if (menuOverlay != null && c4bVar.getParent() == v3bVar.d) {
                    menuOverlay.h(v3bVar, c4bVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new wz0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: lbd
                        public final /* synthetic */ ycd b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            u7d u7dVar3 = u7dVar2;
                            ycd ycdVar = this.b;
                            switch (b5) {
                                case 0:
                                    ycdVar.b1.remove(u7dVar3);
                                    break;
                                default:
                                    ycdVar.b1.remove(u7dVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: lbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                u7d u7dVar3 = u7dVar2;
                ycd ycdVar = this.b;
                switch (b5) {
                    case 0:
                        ycdVar.b1.remove(u7dVar3);
                        break;
                    default:
                        ycdVar.b1.remove(u7dVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        k31.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
        if (d == null || d.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            gf5 gf5Var = new gf5();
            gf5Var.action = new TL_wallet.walletStakingActionWithdraw();
            wallettransaction.peer = gf5Var;
            wallettransaction.incoming = true;
            wallettransaction.amount = d.pending_ton;
        }
        TL_wallet.walletTransaction wallettransaction2 = wallettransaction;
        if (wallettransaction2 != null) {
            V0(getParentActivity(), this.currentAccount, wallettransaction2, null, null, null, null, getResourceProvider());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0223  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        String str;
        int i;
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
        if (d == null || d.staked <= 0) {
            dhd.i(getParentActivity(), this.currentAccount, getResourceProvider(), new gbd(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        z6c resourceProvider = getResourceProvider();
        gbd gbdVar = new gbd(this, (byte) 10);
        gbd gbdVar2 = new gbd(this, (byte) 11);
        TL_wallet.walletStakingInfo d2 = hf5.e(i2).d();
        if (d2 == null) {
            return;
        }
        h01 j = k09.j(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout h = dhd.h(2131742369, resourceProvider, parentActivity);
        frameLayout.addView(h, eff.c(-2.0f, -1));
        l2c l2cVar = new l2c(parentActivity, resourceProvider);
        l2cVar.g(uo6.M0(2131742386, null), dhd.j(i2, dhd.f(dhd.d(d2.staked), false), d2.staked, false, resourceProvider), null, null);
        if (d2.hasEarnedTotal()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dhd.f(dhd.e(d2.earned_total, true), false));
            if (d2.earned_total > 0) {
                spannableStringBuilder.setSpan(new dx4(d7c.dk, resourceProvider), 1, spannableStringBuilder.length(), 33);
            }
            l2cVar.g(uo6.M0(2131742392, null), dhd.j(i2, spannableStringBuilder, d2.earned_total, false, resourceProvider), null, null);
        }
        l2cVar.g(uo6.M0(2131742389, null), uo6.a0(null, null, 2131742398, dhd.b(d2.apr)), null, null);
        if (d2.hasDailyProfit() && d2.daily_profit > 0) {
            String M0 = uo6.M0(2131742391, null);
            long j2 = d2.daily_profit;
            l2cVar.g(M0, dhd.j(i2, dhd.f(dhd.e(j2, false), false), j2, true, resourceProvider), null, null);
        }
        if (d2.hasMonthlyProfit() && d2.monthly_profit > 0) {
            String M02 = uo6.M0(2131742390, null);
            long j3 = d2.monthly_profit;
            l2cVar.g(M02, dhd.j(i2, dhd.f(dhd.e(j3, false), false), j3, true, resourceProvider), null, null);
        }
        h.addView(l2cVar, eff.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (d2.halted) {
            i = 2131742405;
        } else {
            if (!d2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    f8c.X(textView, d7c.t6, resourceProvider);
                    textView.setText(str);
                    h.addView(textView, eff.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (d2.halted) {
                    LinearLayout m = pl4.m(parentActivity, 0);
                    h.addView(m, eff.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    d81 d81Var = new d81(resourceProvider, parentActivity, true);
                    byte b = 24;
                    d81Var.setRoundRadius(24);
                    int i3 = d7c.fk;
                    d81Var.setColor(d7c.u0(i3, resourceProvider));
                    d81Var.i(dhd.k(d7c.u0(i3, resourceProvider), uo6.M0(2131742374, null), false), false, true);
                    d81Var.setOnClickListener(new i1c(j, gbdVar, (byte) 23));
                    m.addView(d81Var, eff.m(1.0f, 0, 48, 0, d2.deposits_closed ? 0 : 5, 0));
                    if (!d2.deposits_closed) {
                        d81 d81Var2 = new d81(resourceProvider, parentActivity, true);
                        d81Var2.setRoundRadius(24);
                        d81Var2.i(dhd.k(d7c.u0(d7c.xi, resourceProvider), uo6.M0(2131742381, null), true), false, true);
                        d81Var2.setOnClickListener(new i1c(j, gbdVar2, b));
                        m.addView(d81Var2, eff.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    h.setPadding(h.getPaddingLeft(), h.getPaddingTop(), h.getPaddingRight(), cn.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                f8c.s(imageView, d7c.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i4 = d7c.c6;
                k3a d0 = d7c.d0(d7c.u0(i4, resourceProvider), 1, -1);
                b8c M = f8c.M(i4);
                imageView.setBackground(d0);
                f8c.j(imageView, d0, null, M, resourceProvider);
                imageView.setContentDescription(uo6.M0(2131751964, null));
                imageView.setOnClickListener(new mi(j, (byte) 9));
                frameLayout.addView(imageView, eff.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                j.Q = frameLayout;
                j.show();
            }
            i = 2131742416;
        }
        str = uo6.M0(i, null);
        if (str != null) {
        }
        if (d2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        f8c.s(imageView2, d7c.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i42 = d7c.c6;
        k3a d02 = d7c.d0(d7c.u0(i42, resourceProvider), 1, -1);
        b8c M2 = f8c.M(i42);
        imageView2.setBackground(d02);
        f8c.j(imageView2, d02, null, M2, resourceProvider);
        imageView2.setContentDescription(uo6.M0(2131751964, null));
        imageView2.setOnClickListener(new mi(j, (byte) 9));
        frameLayout.addView(imageView2, eff.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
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
        d81 d81Var = this.N0;
        if (d81Var.U) {
            return;
        }
        d81Var.setLoading(true);
        boolean z = false;
        F.H0(new dd1((Object) F, (Object) new ut9(this, F, (byte) 29), z, z, (byte) 3));
    }

    public final void N0(String str, c cVar, d76 d76Var, LinearLayout linearLayout, TL_wallet.currencyRate currencyrate) {
        if (currencyrate == null) {
            return;
        }
        c8 c8Var = new c8(2, this.resourceProvider, getParentActivity(), false, false);
        c8Var.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
        c8Var.setText(currencyrate.currency);
        c8Var.setSubtext(!TextUtils.isEmpty(currencyrate.translatedTitle) ? currencyrate.translatedTitle : currencyrate.title);
        boolean equals = TextUtils.equals(str, currencyrate.currency);
        c8Var.b.setPadding(0, 0, cn.M(equals ? 42.0f : 0.0f), 0);
        c8Var.setChecked(equals);
        c8Var.setOnClickListener(new o75(cVar, currencyrate, d76Var, (byte) 27));
        linearLayout.addView(c8Var, eff.o(v28.d3, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, d76 d76Var) {
        TL_wallet.currencyRate currencyrate;
        ycd ycdVar;
        ArrayList<TL_wallet.currencyRate> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        TL_wallet.currencyRates f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                nt4 nt4Var = new nt4(getParentActivity(), getResourceProvider());
                nt4Var.setIsSingleCell(true);
                nt4Var.setViewType(31);
                linearLayout2.addView(nt4Var, eff.o(v28.d3, -2));
            }
            return;
        }
        s93 s93Var = cVar2.h;
        s93Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        TL_wallet.currencyRates f2 = s93Var.f();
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
            currencyrate2 = s93.e();
        }
        arrayList2.add(currencyrate2);
        if (currencyrate != null) {
            arrayList2.add(currencyrate);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(s93Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    s93.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            s93.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
            s93.a(linkedHashSet, cq7.w1(s93Var.a).r4.g0.f);
            s93.c(linkedHashSet, uo6.D0().y);
            s93.c(linkedHashSet, uo6.D0().z);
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
                N0(g, cVar2, d76Var, linearLayout2, currencyrate7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            ycdVar = this;
        } else {
            ycdVar = this;
            linearLayout2.addView(new l8(getParentActivity(), ycdVar.resourceProvider), eff.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            TL_wallet.currencyRate currencyrate8 = f.rates.get(i5);
            if (currencyrate8 != null && !hashSet.contains(currencyrate8.currency)) {
                ycdVar.N0(g, cVar, d76Var, linearLayout2, currencyrate8);
            }
            i5++;
            ycdVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            cq7.w1(i).e2().a(z1, null, new ht0(i, (Object) new kbd(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new ij6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
                return;
            }
            cn.g3(new gbd(this, (byte) 18));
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
        z6c resourceProvider = getResourceProvider();
        Pattern pattern = fwc.a;
        zvc zvcVar = new zvc(parentActivity, str, resourceProvider, true, i);
        TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
        TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
        tL_inputCollectibleUsername.username = str;
        tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new hd5(zvcVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        ptc ptcVar = this.C0[0];
        if (ptcVar == null || !ptcVar.K || (bVar = this.O0) == null || bVar.l || bVar.i || ptcVar.i3.M0() < ptcVar.j3.H.size() - 3) {
            return;
        }
        this.O0.i();
    }

    public final CharSequence T0(int i) {
        kp kpVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                kpVar = this.E0;
                f = 100.0f;
            } else {
                kpVar = this.F0;
                f = 50.0f;
            }
            do6 do6Var = new do6(cn.M(f), kpVar);
            do6Var.a(d7c.q1(0.45f, -1), d7c.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(do6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (hf5.e(this.currentAccount).i()) {
            yw2.v(null, 2131742373, b61.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new ahd(z));
        }
    }

    public final void W0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        String str = null;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            ndb ndbVar = new ndb(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            ndbVar.g3 = nftitem;
            if (this.s0 != null) {
                ndbVar.h3 = new gcd(this, tL_starGiftUnique, nftitem);
                ndbVar.i3 = new hcd(this, nftitem);
            }
            ndbVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(ndbVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        z6c resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = fwc.l(yuc.w0, nftitem);
            byte b = 2;
            boolean z = false;
            if (l != null) {
                int i = yuc.w0;
                zvc zvcVar = new zvc(parentActivity, l, resourceProvider, z, i);
                TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = l;
                tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new hd5(zvcVar, b));
                return;
            }
            int i2 = d7c.U6;
            int u0 = d7c.u0(i2, resourceProvider);
            int i3 = d7c.A6;
            d7c.u0(i3, resourceProvider);
            vbd vbdVar = new vbd(1, resourceProvider, parentActivity, false);
            vbdVar.d0 = i2;
            vbdVar.o0(u0);
            vbdVar.F(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(cn.M(12.0f), cn.M(28.0f), cn.M(12.0f), cn.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            yg0 yg0Var = new yg0(parentActivity);
            yg0Var.setRoundRadius(cn.M(12.0f));
            yg0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i4 = d7c.t6;
            f8c.x(yg0Var, mutate, i4, resourceProvider, PorterDuff.Mode.SRC_IN);
            tz5 c = eq2.c(nftitem, false);
            if (c != null) {
                yg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                yg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(yg0Var, eff.r(v28.E1, v28.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? uo6.M0(2131742619, null) : nftitem.name);
            pl4.w(textView, i3, resourceProvider, 1, 17.0f);
            int i5 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, eff.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            f8c.X(textView2, i4, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, eff.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, eff.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i6 = 0;
            while (i6 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i5);
                int M = cn.M(16.0f);
                int i7 = d7c.X5;
                int u02 = d7c.u0(i7, resourceProvider);
                int i8 = d7c.c6;
                int u03 = d7c.u0(i8, resourceProvider);
                k3a h0 = d7c.h0(M, M, M, M, u02, u03, u03);
                b8c M2 = f8c.M(i7);
                b8c M3 = f8c.M(i8);
                linearLayout3.setBackground(h0);
                f8c.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = uo6.M0(i6 == 0 ? 2131742341 : 2131742445, str);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i6 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i9 = d7c.A6;
                f8c.s(imageView, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, eff.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                pl4.w(textView3, i9, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, eff.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, eff.m(1.0f, 0, -1, i6 == 0 ? 0 : 4, i6 == 0 ? 4 : 0, 0));
                i6++;
                f = f2;
                i5 = 17;
                str = null;
            }
            ArrayList<TL_wallet.nftAttribute> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                l2c l2cVar = new l2c(parentActivity, resourceProvider);
                int M4 = cn.M(10.0f);
                int i10 = d7c.X5;
                ShapeDrawable Z = d7c.Z(M4, d7c.u0(i10, resourceProvider));
                b8c M5 = f8c.M(i10);
                l2cVar.setBackground(Z);
                f8c.j(l2cVar, Z, M5, null, resourceProvider);
                ArrayList<TL_wallet.nftAttribute> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    TL_wallet.nftAttribute nftattribute = arrayList2.get(i11);
                    i11++;
                    TL_wallet.nftAttribute nftattribute2 = nftattribute;
                    l2cVar.g(nftattribute2.trait_type, nftattribute2.value, null, null);
                }
                linearLayout.addView(l2cVar, eff.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            d81 d81Var = new d81(resourceProvider, parentActivity, true);
            d81Var.setRoundRadius(24);
            d81Var.setText(uo6.M0(2131742505, null));
            linearLayout.addView(d81Var, eff.o(-1, 48));
            vbdVar.Q = scrollView;
            vbdVar.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new i1c(vbdVar, nftitem, (byte) 19));
            linearLayout2.getChildAt(1).setOnClickListener(new wmc(parentActivity, (byte) 3));
            d81Var.setOnClickListener(new wmc(vbdVar, (byte) 4));
            vbdVar.show();
            vbdVar.F(u0);
            cn.s3(vbdVar, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() == null || this.Y0 != null || this.X0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.Y0 = dg9.k(this, this.X0, new vb((byte) 14), new kbd(this, (byte) 3), new gbd(this, (byte) 14));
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
            this.A0.n(false);
        }
        if (!z2 || this.u0 == f) {
            c1(f);
            this.A0.n(false);
        } else {
            this.q0.setVisibility(0);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.u0, f);
            this.v0 = ofFloat;
            ofFloat.setDuration(250L);
            this.v0.setInterpolator(k93.h);
            this.v0.addUpdateListener(new jbd(this, (byte) 0));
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
        int round = Math.round(cn.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        dfd dfdVar = this.s0;
        return (dfdVar == null || !dfdVar.t0) && super.canBeginSlide();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ltc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        i1();
        tcd tcdVar = this.B0;
        if (tcdVar != null) {
            tcdVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        ptc[] ptcVarArr = this.C0;
        final byte b = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        ptcVarArr[0] = null;
        byte b2 = 1;
        ptcVarArr[1] = null;
        pe5 pe5Var = this.P0;
        boolean z = (pe5Var == null || pe5Var.a.isEmpty()) ? false : true;
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        } else if (this.Q0) {
            this.n0 = 1;
        }
        dfd dfdVar = this.s0;
        if (dfdVar != null) {
            dfdVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        ucd ucdVar = new ucd(this, context);
        ucdVar.addView(createView, eff.c(-1.0f, -1));
        this.fragmentView = ucdVar;
        f8c.h(d7c.U6, getResourceProvider(), ucdVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        b4b F = this.simpleActionBar.F();
        final byte b3 = 2;
        c4b a = F.a(2, R.drawable.scan_qr);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: dbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                ycd ycdVar = this.b;
                switch (b4) {
                    case 0:
                        ycdVar.a1();
                        break;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        break;
                    case 2:
                        ycdVar.K0();
                        break;
                    case 3:
                        ycdVar.L0();
                        break;
                    default:
                        ycdVar.M0();
                        break;
                }
            }
        });
        c4b a2 = F.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new o75(this, context, a2, (byte) 26));
        ubd ubdVar = new ubd(this, context, b2);
        this.V = ubdVar;
        ubdVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(4.0f));
        icd icdVar = new icd(this, context);
        this.W = icdVar;
        icdVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new gbd(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(uo6.M0(2131742308, null));
        this.X = s0(this.Y, new gbd(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = s0(textView2, new gbd(this, objArr5 == true ? 1 : 0));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = s0(textView3, new gbd(this, b2));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = s0(textView4, new gbd(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.f0 = new bhd(context, getResourceProvider(), new gbd(this, b4), new gbd(this, b5));
        this.V.addView(this.W, eff.c(-2.0f, -1));
        tj6 tj6Var = new tj6(context, null);
        this.i0 = tj6Var;
        this.k0 = false;
        tj6Var.setAlpha(0.0f);
        tj6 tj6Var2 = this.i0;
        int i = d7c.t6;
        f8c.X(tj6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(uo6.M0(2131742366, null), d7c.Rc, this.resourceProvider, new zi1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, eff.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        jcd jcdVar = new jcd(this, context, objArr4 == true ? 1 : 0);
        this.j0 = jcdVar;
        jcdVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = d7c.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = d7c.c6;
        k3a X = d7c.X(themedColor, d7c.s(themedColor2, getThemedColor(i3)), 16, 16);
        b8c M = f8c.M(i2);
        b8c p = f8c.p(i2, i3);
        z6c resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        f8c.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, eff.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = cn.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new kcd());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.m0.addView(imageView, eff.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        f8c.X(textView5, d7c.k7, this.resourceProvider);
        yw2.q(16.0f, 1, 2131742466, textView5, null);
        this.m0.addView(textView5, eff.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.m0.setOnClickListener(new View.OnClickListener(this) { // from class: dbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                ycd ycdVar = this.b;
                switch (b42) {
                    case 0:
                        ycdVar.a1();
                        break;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        break;
                    case 2:
                        ycdVar.K0();
                        break;
                    case 3:
                        ycdVar.L0();
                        break;
                    default:
                        ycdVar.M0();
                        break;
                }
            }
        });
        slf.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, eff.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, eff.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        b9c b9cVar = new b9c(this, context);
        this.I = b9cVar;
        b9cVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        lcd lcdVar = new lcd(this, context);
        this.e = lcdVar;
        lcdVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: dbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                ycd ycdVar = this.b;
                switch (b42) {
                    case 0:
                        ycdVar.a1();
                        break;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        break;
                    case 2:
                        ycdVar.K0();
                        break;
                    case 3:
                        ycdVar.L0();
                        break;
                    default:
                        ycdVar.M0();
                        break;
                }
            }
        });
        this.a.H2.b.add(this.x);
        jcd jcdVar2 = new jcd(this, context, (byte) 1);
        this.f = jcdVar2;
        jcdVar2.setImportantForAccessibility(2);
        mcd mcdVar = new mcd(this, context);
        this.n = mcdVar;
        mcdVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, eff.c(-2.0f, -1));
        ucdVar.addView(this.n, eff.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(lvc.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        r7c r7cVar = new r7c((byte) 23, context, this);
        this.K0 = r7cVar;
        r7cVar.setOrientation(0);
        this.K0.setPadding(cn.M(16.0f), 0, cn.M(16.0f), cn.M(12.0f));
        d81 d81Var = new d81(this.resourceProvider, context, true);
        d81Var.setRoundRadius(24);
        this.M0 = d81Var;
        d81Var.setText(uo6.M0(2131742648, null));
        this.K0.addView(this.M0, eff.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: dbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                ycd ycdVar = this.b;
                switch (b42) {
                    case 0:
                        ycdVar.a1();
                        break;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        break;
                    case 2:
                        ycdVar.K0();
                        break;
                    case 3:
                        ycdVar.L0();
                        break;
                    default:
                        ycdVar.M0();
                        break;
                }
            }
        });
        d81 d81Var2 = new d81(this.resourceProvider, context, true);
        d81Var2.setRoundRadius(24);
        this.N0 = d81Var2;
        d81Var2.setText(uo6.M0(2131742444, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: dbd
            public final /* synthetic */ ycd b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                ycd ycdVar = this.b;
                switch (b42) {
                    case 0:
                        ycdVar.a1();
                        break;
                    case 1:
                        ycdVar.presentFragment(new lrc(6, null));
                        break;
                    case 2:
                        ycdVar.K0();
                        break;
                    case 3:
                        ycdVar.L0();
                        break;
                    default:
                        ycdVar.M0();
                        break;
                }
            }
        });
        this.K0.addView(this.N0, eff.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        dfd dfdVar2 = new dfd(this, this.e, new t7b(this, ucdVar, objArr3 == true ? 1 : 0, (byte) 8), null);
        this.s0 = dfdVar2;
        ucdVar.addView(dfdVar2, eff.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new ubd(this, context, objArr2 == true ? 1 : 0);
        eu1 eu1Var = new eu1(this, context, this.resourceProvider, (byte) 10);
        this.A0 = eu1Var;
        eu1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new zp0((byte) 11, context, this));
        this.glassEngine.c(this.A0);
        n4d m = this.A0.m(-2, true);
        this.p0 = m;
        m.i(i, d7c.A6, i, i3, i2);
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        mo0 m2 = che.m(this.resourceProvider);
        n4d n4dVar = this.p0;
        ho0 c = baseSimpleGlass.c.c(n4dVar, null, false);
        c.q(m2);
        c.s(cn.M(20.0f));
        n4dVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(cn.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        ufd ufdVar = new ufd(context, this.p0, this.resourceProvider, new kbd(this, objArr == true ? 1 : 0), new kbd(this, (byte) 1), new kbd(this, b3));
        this.r0 = ufdVar;
        ufdVar.setClipChildren(false);
        ufd ufdVar2 = this.r0;
        ho0 c2 = baseSimpleGlass.c.c(ufdVar2, null, false);
        c2.q(m2);
        c2.s(cn.M(20.0f));
        ufdVar2.y = c2;
        ufdVar2.invalidate();
        this.q0.addView(this.r0, eff.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        dfd dfdVar3 = this.s0;
        viewGroup.addView(frameLayout4, dfdVar3 != null ? viewGroup.indexOfChild(dfdVar3) : viewGroup.getChildCount(), eff.e(-1, 40, 48));
        b1(this.o0);
        pe5 pe5Var2 = this.P0;
        if (pe5Var2 != null) {
            this.s0.a0(pe5Var2);
        }
        this.a.l(new wbb(this, (byte) 16));
        jtc jtcVar = this.a.j3;
        jtcVar.r = false;
        jtcVar.O(false);
        tcd tcdVar2 = new tcd(this);
        this.B0 = tcdVar2;
        tcdVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new gbd(this, (byte) 15));
        this.a.post(new gbd(this, (byte) 16));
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        za zaVar;
        jtc jtcVar;
        if (i2 == this.currentAccount) {
            if (i == v28.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == v28.E3) {
                x1();
                return;
            }
            if (i == v28.k4) {
                v1();
                return;
            }
            byte b = 0;
            if (i == v28.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof TL_account.Password) {
                        this.d1 = true;
                        this.e1 = ((TL_account.Password) obj).has_password;
                        za zaVar2 = this.a;
                        if (zaVar2 == null || (jtcVar = zaVar2.j3) == null) {
                            return;
                        }
                        jtcVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new TLMethod_account_getPassword(), new oc(b), new aib(this, (byte) 15));
                return;
            }
            if (i != v28.j4 || objArr.length <= 0) {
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

    public final boolean e1() {
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
        if (d == null) {
            return false;
        }
        if (d.staked <= 0) {
            return (d.halted || d.deposits_closed) ? false : true;
        }
        return true;
    }

    public final void f1(long j) {
        if (this.a != null) {
            ufd ufdVar = this.r0;
            if (ufdVar != null) {
                ufdVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, k93.h);
                    return;
                }
                return;
            }
            this.a.I0();
            p0(true);
            gbd gbdVar = this.W0;
            cn.r(gbdVar);
            if (j > 0) {
                cn.h3(gbdVar, j + 260);
            }
        }
    }

    @Override // ltc
    public final void g0(ArrayList arrayList, jtc jtcVar) {
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(yrc.m(this.V));
        this.h = arrayList.size();
        jcd jcdVar = this.f;
        yrc yrcVar = new yrc(-4);
        yrcVar.c = jcdVar;
        yrcVar.A = -1;
        yrcVar.e = true;
        arrayList.add(yrcVar);
        arrayList.add(yrc.m(this.K0));
        boolean z = this.f0 != null && e1();
        this.g0 = z;
        if (z) {
            hf5 e = hf5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.i());
            arrayList.add(yrc.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = uo6.M0(2131742441, null);
            String M02 = uo6.M0(2131742440, null);
            int i = pcd.b;
            yrc M = yrc.M(pcd.class);
            M.k = R.drawable.wallet_learn_instant;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = uo6.M0(2131742510, null);
            String M04 = uo6.M0(2131742509, null);
            yrc M2 = yrc.M(pcd.class);
            M2.k = R.drawable.wallet_learn_fees;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = uo6.M0(2131742626, null);
            String M06 = uo6.M0(2131742625, null);
            yrc M3 = yrc.M(pcd.class);
            M3.k = R.drawable.wallet_learn_verified;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(yrc.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(yrc.k(this.l0));
            }
            arrayList.add(yrc.r(this.w0, true));
        }
        tj6 tj6Var = this.i0;
        if (tj6Var != null) {
            this.k0 = false;
            tj6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final void g1(d76 d76Var, View view) {
        e4b simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null) {
            d76Var.c0();
            return;
        }
        simpleMenuOverlay.setOutlineProvider(null);
        simpleMenuOverlay.setTranslationZ(cn.M(20.0f));
        i4b i4bVar = this.g1;
        if (i4bVar == null || i4bVar.H != simpleMenuOverlay) {
            i4bVar = new i4b(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new si0(this, (byte) 7));
            float O = cn.O(3.33f);
            float M = cn.M(4.0f);
            float M2 = cn.M(11.0f);
            i4bVar.J = O;
            i4bVar.K = M;
            i4bVar.L = M2;
            this.g1 = i4bVar;
        }
        e4b e4bVar = i4bVar.H;
        if (!e4bVar.L) {
            if (e4bVar.g(i4bVar)) {
                e4bVar.a(false);
            }
            i4bVar.M = view;
            if (!i4bVar.f) {
                i4bVar.e = view;
            }
            ViewGroup viewGroup = d76Var.H;
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), TLObject.FLAG_31), 0);
            int M3 = cn.M(6.0f) + viewGroup.getMeasuredHeight();
            e4bVar.c(((View) e4bVar.getParent()).getHeight());
            e4bVar.b(view);
            float f = e4bVar.r0;
            float[] fArr = e4bVar.t0;
            float height = f - (fArr[1] + view.getHeight());
            i4bVar.N = height < ((float) M3) && fArr[1] - ((float) e4bVar.q0) > height;
            d76Var.G0 = e4bVar;
            d76Var.H0 = i4bVar;
            d76Var.c0();
        }
        View view2 = this.fragmentView;
        if (view2 instanceof ucd) {
            ucd ucdVar = (ucd) view2;
            ucdVar.R();
            ucdVar.c0 = d76Var;
            ucdVar.d0 = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // ltc
    public final CharSequence h0() {
        return uo6.M0(2131742363, null);
    }

    public final void h1() {
        this.Q0 = false;
        ufd ufdVar = this.r0;
        if (ufdVar != null) {
            ufdVar.b(false);
        }
        this.n0 = 0;
        eu1 eu1Var = this.A0;
        if (eu1Var != null) {
            eu1Var.setPosition(0);
        }
    }

    @Override // ltc
    public final void i0(yrc yrcVar, View view) {
        pe5 pe5Var;
        Object obj = yrcVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            W0((TL_wallet.nftItem) obj);
            return;
        }
        if (yrcVar.d == -10001 && (pe5Var = this.P0) != null) {
            pe5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) yrcVar.H, null, null, null, null, getResourceProvider());
        }
    }

    public final void i1() {
        this.s = false;
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        lcd lcdVar = this.e;
        if (lcdVar != null) {
            lcdVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // ltc
    public final boolean j0(yrc yrcVar, View view) {
        TL_wallet.nftItem nftitem;
        final String l;
        dfd dfdVar;
        final byte b = 1;
        if ((view instanceof qed) && (dfdVar = this.s0) != null) {
            dfdVar.T((qed) view);
            return true;
        }
        final byte b2 = 0;
        if (view instanceof eq2) {
            Object obj = yrcVar.H;
            if ((obj instanceof TL_wallet.nftItem) && (l = fwc.l(this.currentAccount, (nftitem = (TL_wallet.nftItem) obj))) != null) {
                final String p = jz6.p(cq7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                d76 K = d76.K(this, view);
                K.b(R.drawable.msg_mention, uo6.M0(2131750432, null), new Runnable(this) { // from class: qbd
                    public final /* synthetic */ ycd b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        String str = l;
                        ycd ycdVar = this.b;
                        switch (b3) {
                            case 0:
                                ycdVar.R0(str);
                                break;
                            case 1:
                                cn.g(str);
                                b61.b0(ycdVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = ycdVar.getParentActivity();
                                z6c resourceProvider = ycdVar.getResourceProvider();
                                String str2 = l;
                                ycdVar.showDialog(new jwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_link, uo6.M0(2131751685, null), new Runnable(this) { // from class: qbd
                    public final /* synthetic */ ycd b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        String str = p;
                        ycd ycdVar = this.b;
                        switch (b3) {
                            case 0:
                                ycdVar.R0(str);
                                break;
                            case 1:
                                cn.g(str);
                                b61.b0(ycdVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = ycdVar.getParentActivity();
                                z6c resourceProvider = ycdVar.getResourceProvider();
                                String str2 = p;
                                ycdVar.showDialog(new jwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                final byte b3 = 2;
                K.b(R.drawable.msg_share, uo6.M0(2131745015, null), new Runnable(this) { // from class: qbd
                    public final /* synthetic */ ycd b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        String str = p;
                        ycd ycdVar = this.b;
                        switch (b32) {
                            case 0:
                                ycdVar.R0(str);
                                break;
                            case 1:
                                cn.g(str);
                                b61.b0(ycdVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = ycdVar.getParentActivity();
                                z6c resourceProvider = ycdVar.getResourceProvider();
                                String str2 = p;
                                ycdVar.showDialog(new jwa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.menu_transfer, uo6.M0(2131742341, null), new l9d(this, nftitem, (byte) 10), false);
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
        hf5.e(this.currentAccount).j(false);
        v1();
        pe5 pe5Var = this.P0;
        if (pe5Var != null && !pe5Var.h && !pe5Var.i && pe5Var.m == null) {
            pe5Var.f();
        }
        String A = F.A();
        if (TextUtils.isEmpty(A)) {
            return;
        }
        this.e.setCardNumber(v0(A.toUpperCase()));
    }

    public final void l1() {
        float[] fArr;
        float[] fArr2;
        Rect rect = this.K;
        if (rect.isEmpty() || !this.H.isAttachedToWindow()) {
            return;
        }
        lcd lcdVar = this.e;
        b9c b9cVar = this.I;
        Matrix matrix = this.L;
        if (lcdVar.g(b9cVar, matrix)) {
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
            b9c b9cVar2 = this.I;
            int[] iArr = this.S;
            b9cVar2.getLocationInWindow(iArr);
            View view = this.H;
            int[] iArr2 = this.R;
            view.getLocationInWindow(iArr2);
            this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float f4 = bs1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float V1 = cn.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                float[] fArr3 = this.Q;
                fArr3[i5] = V1;
                int i6 = i5 + 1;
                fArr3[i6] = cn.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
            }
            Matrix matrix2 = this.N;
            boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
            Matrix matrix3 = this.M;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.I.invalidate();
            }
            lcd lcdVar2 = this.e;
            Matrix matrix4 = lcdVar2.c;
            Matrix matrix5 = lcdVar2.e;
            Matrix matrix6 = lcdVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!lcdVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    lcdVar2.n = true;
                    lcdVar2.R.invalidate();
                }
            }
            float V12 = cn.V1(1.0f, 1.0952381f, this.I0);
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
        b9c b9cVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.D0 == null || this.H == null || (b9cVar = this.I) == null || this.simpleActionBar == null) {
            return;
        }
        b9cVar.bringToFront();
        View m = this.a.i3.m(this.h);
        float i = m == null ? this.a.i3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.J0 = i;
        float f2 = this.U0;
        boolean z = f2 > 0.0f || this.T0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.T0) * i;
        }
        float M = cn.M(z ? 15.0f : 20.0f);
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
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + cn.M(24.0f)) * this.I0 : 0.0f;
        float V1 = cn.V1(1.0f, 0.8f, this.I0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(V1);
        this.e.setScaleY(V1);
        this.e.setAlpha(1.0f - Utilities.l(cn.B1(i, 0.75f, 1.0f)));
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
            float M2 = (cn.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M2 = jz6.c(0.9f - f4, this.e.getHeight(), 2.0f, M2);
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
                    cn.r(this.W0);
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
                width = cn.V1(width, width2, l);
                M2 = cn.V1(M2, y, l);
                f4 = cn.V1(f4, 1.0f, l);
                f3 = cn.V1(f3, 1.0f, l);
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
            cn.F2(this.D0);
            this.J = z3;
            if (z3) {
                this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.D0.layout(0, 0, rect.width(), rect.height());
                l1();
            } else {
                lcd lcdVar = this.e;
                lcdVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = lcdVar.Q;
                cn.F2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                hdd hddVar = lcdVar.S;
                hddVar.setScaleX(1.0f);
                hddVar.setScaleY(1.0f);
                lcdVar.I.addView(linearLayout2, lcdVar.U);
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
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-cn.M(8.0f)));
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(d7c.A6);
        this.E0.setTextColor(cn.f2(f, -1, themedColor));
        kp kpVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = mr2.f(fArr[8], red.q(-7868417, 0, fArr), red.q(-7868417, 3, fArr));
        }
        kpVar.setTextColor(cn.f2(f, i, mr2.p(themedColor, v28.Y1)));
        idd iddVar = this.G0;
        if (iddVar != null) {
            iddVar.y = cn.f2(f, -1, getThemedColor(d7c.xi));
        }
        ocd ocdVar = this.H0;
        if (ocdVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = mr2.f(fArr2[8], red.q(-9577217, 0, fArr2), red.q(-9577217, 3, fArr2));
            }
            ocdVar.a = mr2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        float f;
        float f2;
        if (this.M0 == null || this.N0 == null) {
            return;
        }
        float f3 = red.k(getThemedColor(d7c.U6))[0];
        boolean z = f3 < 0.6f;
        int c = red.c(getThemedColor(d7c.xi), fArr);
        if (z) {
            f2 = f3 + 0.25f;
            f = 1.0f;
        } else {
            f = f3 - 0.2f;
            f2 = 0.0f;
        }
        float[] k = red.k(c);
        float f4 = k[0];
        if (f4 < f2 || f4 > f) {
            c = (c & (-16777216)) | (red.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
        }
        if (c != this.Z0) {
            this.Z0 = c;
            int themedColor = mr2.h(c) <= 0.550000011920929d ? getThemedColor(d7c.Bi) : -16777216;
            d81[] d81VarArr = {this.M0, this.N0};
            for (int i = 0; i < 2; i++) {
                d81 d81Var = d81VarArr[i];
                d81Var.setColor(c);
                d81Var.setTextColor(themedColor);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        dg9 dg9Var = this.Y0;
        if (dg9Var != null) {
            if (z) {
                dg9Var.e();
            }
            return false;
        }
        ufd ufdVar = this.r0;
        if (ufdVar == null || !ufdVar.H) {
            return super.onBackPressed(z);
        }
        if (z) {
            ufdVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        tcd tcdVar = this.B0;
        if (tcdVar != null) {
            tcdVar.c();
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.I0();
        }
        ptc z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (add.k0.compareAndSet(false, true)) {
            add.l0.postRunnable(new zi1(context, (byte) 27));
        }
        getNotificationCenter().b(this, v28.i4);
        getNotificationCenter().b(this, v28.E3);
        getNotificationCenter().b(this, v28.j4);
        getNotificationCenter().b(this, v28.k4);
        getNotificationCenter().b(this, v28.s0);
        c F = c.F(this.currentAccount);
        pe5 D = F.D();
        this.P0 = D;
        gbd gbdVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(gbdVar)) {
            arrayList.add(gbdVar);
        }
        l53 l53Var = this.f1;
        if (l53Var != null) {
            l53Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new l53((Object) F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new TLMethod_account_getPassword(), new oc(b), new aib(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        dg9 dg9Var = this.Y0;
        if (dg9Var != null) {
            dg9Var.g();
            cn.F2(this.Y0);
            this.Y0 = null;
        }
        cn.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        dfd dfdVar = this.s0;
        if (dfdVar != null) {
            dfdVar.p();
        }
        lcd lcdVar = this.e;
        if (lcdVar != null) {
            lcdVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        pe5 pe5Var = this.P0;
        if (pe5Var != null) {
            pe5Var.d.remove(this.R0);
        }
        i1();
        tcd tcdVar = this.B0;
        if (tcdVar != null) {
            tcdVar.b(null);
        }
        getNotificationCenter().n(this, v28.i4);
        getNotificationCenter().n(this, v28.E3);
        getNotificationCenter().n(this, v28.j4);
        getNotificationCenter().n(this, v28.k4);
        getNotificationCenter().n(this, v28.s0);
        cn.r(this.h0);
        cn.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        l53 l53Var = this.f1;
        if (l53Var != null) {
            l53Var.run();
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
        tj6 tj6Var = this.i0;
        if (tj6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) tj6Var.getLayoutParams();
            layoutParams.bottomMargin = cn.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        dg9 dg9Var = this.Y0;
        if (dg9Var != null) {
            dg9Var.g();
            cn.F2(this.Y0);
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
        alertDialog$Builder.a.X = cn.W2(uo6.M0(2131746067, null));
        alertDialog$Builder.j(uo6.M0(2131746865, null), new hbd(this));
        alertDialog$Builder.g(uo6.M0(2131751695, null), null);
        int i2 = d7c.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, d7c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.post(new gbd(this, (byte) 15));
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
            lcd lcdVar = this.e;
            if (lcdVar != null && this.M0 != null && this.N0 != null) {
                o1(lcdVar.getStickerStyle());
            }
            tj6 tj6Var = this.i0;
            if (tj6Var != null) {
                tj6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            icd icdVar = this.W;
            if (icdVar != null) {
                icdVar.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null && v3bVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(cn.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, eff.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        v3b v3bVar2 = this.simpleActionBar;
        if (v3bVar2 != null) {
            v3bVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(cn.M(20.0f));
        }
        getBaseSimpleGlass().p = new ud0(this, (byte) 13);
    }

    public final void p0(boolean z) {
        cn.r(this.W0);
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
        this.V0.setInterpolator(z ? new k93(0.05d, 0.7d, 0.1d, 1.0d) : new k93(0.4d, 0.0d, 0.2d, 1.0d));
        this.V0.addUpdateListener(new jbd(this, (byte) 1));
        this.V0.addListener(new e8d(this, (byte) 6));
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
        v3b v3bVar;
        if (this.I == null || (v3bVar = this.simpleActionBar) == null || !(v3bVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.I.getParent() != this.simpleActionBar) {
            cn.F2(this.I);
            this.simpleActionBar.addView(this.I, eff.c(56.0f, -1));
        }
        this.I.bringToFront();
        this.I.post(new gbd(this, (byte) 16));
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        za zaVar = this.a;
        ptc[] ptcVarArr = this.C0;
        if (zaVar != null && this.z0 != d1) {
            this.z0 = d1;
            zaVar.I0();
            for (ptc ptcVar : ptcVarArr) {
                if (ptcVar != null) {
                    ptcVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new gbd(this, (byte) 16));
        }
        if (d1) {
            return;
        }
        for (ptc ptcVar2 : ptcVarArr) {
            if (ptcVar2 != null) {
                r1(ptcVar2, z);
            }
        }
        ubd ubdVar = this.w0;
        if (ubdVar != null) {
            ubdVar.post(new gbd(this, (byte) 8));
            this.w0.post(new gbd(this, (byte) 9));
        }
    }

    public final FrameLayout s0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(16.0f), cn.M(14.0f), cn.M(16.0f), cn.M(14.0f));
        int i = d7c.c6;
        k3a d0 = d7c.d0(getThemedColor(i), 2, -1);
        b8c M = f8c.M(i);
        z6c resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        f8c.j(frameLayout, d0, null, M, resourceProvider);
        f8c.X(textView, d7c.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(19);
        frameLayout.addView(textView, eff.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        f8c.s(imageView, d7c.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, eff.e(-2, -2, 21));
        frameLayout.setOnClickListener(new or3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        slf.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, eff.o(-1, -2));
        return frameLayout;
    }

    public final void s1(int i) {
        ptc ptcVar = this.C0[i];
        if (ptcVar != null) {
            za zaVar = this.a;
            int paddingTop = (zaVar != null ? zaVar.getPaddingTop() : 0) + this.x0 + (i == 1 ? cn.M(4.0f) : 0);
            za zaVar2 = this.a;
            int paddingBottom = (zaVar2 != null ? zaVar2.getPaddingBottom() : 0) + (i == 1 ? cn.M(12.0f) : 0);
            if (ptcVar.getPaddingTop() == paddingTop && ptcVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = ptcVar.canScrollVertically(-1);
            if (i == 1) {
                ptcVar.setPadding(cn.M(9.0f), paddingTop, cn.M(9.0f), paddingBottom);
            } else {
                ptcVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            ptcVar.i3.g1(0, 0);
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
        ubd ubdVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (ubdVar = this.w0) != null) {
                this.y0 = D0;
                ubdVar.invalidate();
            }
            View view = B0() ? (View) this.w0.getParent() : null;
            boolean z = view != null && (this.u0 > 0.0f || this.v0 != null);
            this.q0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            v3b v3bVar = this.simpleActionBar;
            int height = v3bVar != null ? v3bVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + cn.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + cn.M(2.0f);
                float M = (cn.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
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
        ufd ufdVar = this.r0;
        if (ufdVar == null || this.A0 == null || ufdVar.x == 0.0f) {
            return;
        }
        ufdVar.x = 0.0f;
        ufdVar.c.setVisibility(8);
        ufdVar.invalidate();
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
        jtc jtcVar;
        TL_wallet.walletStakingInfo d;
        bhd bhdVar;
        hf5 e = hf5.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (bhdVar = this.f0) != null) {
            bhdVar.a(e.d(), c.F(this.currentAccount).C(), e.i());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            hf5 e2 = hf5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d2 = e2.d();
            long j = 0;
            long max = d2 == null ? 0L : Math.max(0L, d2.staked);
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.c1 == null) {
                this.c1 = new SpannableString("G");
                lcd lcdVar = this.e;
                lcdVar.getClass();
                idd iddVar = new idd(lcdVar);
                this.G0 = iddVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(iddVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) kdd.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749175, null));
            ocd ocdVar = this.H0;
            if (ocdVar == null) {
                ocdVar = new ocd();
                ocdVar.a = -9577217;
                this.H0 = ocdVar;
            }
            spannableStringBuilder.setSpan(ocdVar, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            kp kpVar = this.F0;
            if (isEmpty) {
                kpVar.setText(T0(1));
            } else {
                kpVar.setText(s);
            }
            n1(this.I0);
            lcd lcdVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            lcdVar2.k(max, j);
        }
        x1();
        if (e1 == this.g0 || (zaVar = this.a) == null || (jtcVar = zaVar.j3) == null) {
            return;
        }
        jtcVar.O(true);
    }

    public final void w1() {
        hf5 e;
        TL_wallet.walletStakingInfo d;
        gbd gbdVar = this.h0;
        cn.r(gbdVar);
        if (this.e0 == null || (d = (e = hf5.e(this.currentAccount)).d()) == null || d.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        nr2 nr2Var = new nr2(R.drawable.mini_gram_16, 0);
        nr2Var.d = false;
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
        spannableStringBuilder.setSpan(new dx4(d7c.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int n = e.n();
        this.e0.setText(n > 0 ? uo6.V(null, null, 2131742376, spannableStringBuilder, hf5.c(n)) : uo6.V(null, null, 2131742375, spannableStringBuilder));
        if (n > 0) {
            cn.h3(gbdVar, 1000L);
        }
    }

    public final void x1() {
        long j;
        if (this.W == null) {
            return;
        }
        c F = c.F(this.currentAccount);
        boolean z = false;
        boolean z2 = this.W.isAttachedToWindow() && this.W.isLaidOut();
        icd icdVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        icdVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(F.j)) ? false : true, z2);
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
                te5 te5Var = (te5) obj;
                if (!te5Var.e) {
                    long j2 = te5Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.a0.setText(y0(2131742504, j));
        }
        this.W.j(this.Z, z3, z2);
        long j3 = zfb.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.c0.setText(y0(2131742542, j3));
        }
        this.W.j(this.b0, z4, z2);
        TL_wallet.walletStakingInfo d = hf5.e(this.currentAccount).d();
        if (d != null && d.pending_ton > 0) {
            z = true;
        }
        w1();
        this.W.j(this.d0, z, z2);
    }

    public final CharSequence y0(int i, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((char) 65532);
        nr2 nr2Var = new nr2(R.drawable.mini_gram_16, 0);
        nr2Var.d = false;
        spannableStringBuilder.setSpan(nr2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new dx4(d7c.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return uo6.V(null, null, i, spannableStringBuilder);
    }

    public final ptc z0() {
        if (B0()) {
            eu1 eu1Var = this.A0;
            View currentView = eu1Var == null ? null : eu1Var.getCurrentView();
            if (currentView instanceof ptc) {
                return (ptc) currentView;
            }
        }
        return null;
    }
}
