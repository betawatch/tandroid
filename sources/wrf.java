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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wrf extends i8f implements ax7 {
    public static Typeface h1;
    public os1 A0;
    public rrf B0;
    public LinearLayout D0;
    public vo E0;
    public vo F0;
    public gsf G0;
    public View H;
    public mrf H0;
    public daa I;
    public float I0;
    public boolean J;
    public float J0;
    public mme K0;
    public float L0;
    public w61 M0;
    public w61 N0;
    public b O0;
    public ka5 P0;
    public boolean Q0;
    public View S0;
    public float T0;
    public float U0;
    public sqf V;
    public ValueAnimator V0;
    public grf W;
    public FrameLayout X;
    public nva X0;
    public TextView Y;
    public t99 Y0;
    public FrameLayout Z;
    public int Z0;
    public TextView a0;
    public FrameLayout b0;
    public TextView c0;
    public SpannableString c1;
    public FrameLayout d0;
    public boolean d1;
    public jrf e;
    public TextView e0;
    public boolean e1;
    public hrf f;
    public yvf f0;
    public l23 f1;
    public boolean g0;
    public tva g1;
    public int h;
    public od6 i0;
    public hrf j0;
    public boolean k0;
    public FrameLayout l0;
    public FrameLayout m0;
    public krf n;
    public boolean o0;
    public pjf p0;
    public FrameLayout q0;
    public int r;
    public quf r0;
    public boolean s;
    public auf s0;
    public float u0;
    public ValueAnimator v0;
    public sqf w0;
    public int x0;
    public FrameLayout y;
    public boolean y0;
    public boolean z0;
    public final oca w = new oca((Object) this, (byte) 21);
    public final ww3 x = new ww3(this, 3);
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
    public final eqf h0 = new eqf(this, 5);
    public int n0 = 0;
    public String t0 = "";
    public final l8f[] C0 = new l8f[2];
    public final eqf R0 = new eqf(this, 6);
    public final eqf W0 = new eqf(this, 7);
    public final CharSequence[] a1 = new CharSequence[2];
    public final HashSet b1 = new HashSet();

    public static Typeface A0(Context context) {
        Typeface typeface = h1;
        if (typeface != null) {
            return typeface;
        }
        if (Build.VERSION.SDK_INT < 26) {
            Typeface r1 = nm.r1("fonts/rmono.ttf");
            h1 = r1;
            return r1;
        }
        ml.e();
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
    /* JADX WARN: Type inference failed for: r4v4, types: [qjf, vqf] */
    public static void V0(Context context, int i, TL_wallet.walletTransaction wallettransaction, pbf pbfVar, nbf nbfVar, byte[] bArr, wh2 wh2Var, ule uleVar) {
        TL_wallet.nftItem nftitem;
        kt7[] kt7VarArr;
        View[] viewArr;
        nbf nbfVar2;
        LinearLayout s0;
        if (context == null) {
            return;
        }
        TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
        if (((walletTransactionPeer instanceof TL_wallet.walletTransactionPeerTelegramGift) || (walletTransactionPeer instanceof TL_wallet.walletTransactionPeerOnchainGift)) && (nftitem = wallettransaction.nft) != null) {
            TL_stars.StarGift starGift = nftitem.gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                v4b v4bVar = new v4b(context, i, 0L, uleVar, null);
                v4bVar.j3 = wallettransaction;
                w38 c = w38.c(wallettransaction);
                v4bVar.Z1.setStatusPill(c != null ? c.e() : null);
                v4bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
                v4bVar.show();
                return;
            }
        }
        kt7[] kt7VarArr2 = new kt7[1];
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
        if (pbfVar == null && wh2Var == null && i2 >= 0) {
            Rect rect = new Rect();
            context.getResources().getDrawable(R.drawable.sheet_shadow_round).getPadding(rect);
            viewArr = viewArr2;
            ?? vqfVar = new vqf(context, uleVar, arrayList, J, i, rect, viewArr);
            vqfVar.setPosition(i2);
            kt7VarArr = kt7VarArr2;
            vqfVar.setAdapter(new wqf(arrayList, context, uleVar, rect, i, kt7VarArr2));
            nbfVar2 = nbfVar;
            s0 = vqfVar;
        } else {
            kt7VarArr = kt7VarArr2;
            viewArr = viewArr2;
            nbfVar2 = nbfVar;
            s0 = s0(context, i, wallettransaction, pbfVar, nbfVar, bArr, wh2Var, uleVar, kt7VarArr, false);
        }
        kt7[] kt7VarArr3 = kt7VarArr;
        xqf xqfVar = new xqf(context, s0, uleVar, s0, viewArr, context);
        kt7VarArr3[0] = xqfVar;
        if ((s0 instanceof qjf) && nbfVar2 != null) {
            xqfVar.m(new lkf(nbfVar2, wallettransaction, (byte) 13));
        }
        kt7VarArr3[0].s0(pbfVar != null);
        kt7 kt7Var = kt7VarArr3[0];
        kt7Var.U0 = false;
        kt7Var.show();
    }

    public static void X0(Context context, ule uleVar) {
        dz0 h = y69.h(1, uleVar, context, false);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(16.0f);
        int i = yle.b5;
        Drawable Z = yle.Z(M, yle.u0(i, uleVar));
        wme M2 = ane.M(i);
        frameLayout.setBackground(Z);
        ane.j(frameLayout, Z, M2, null, uleVar);
        frameLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(14.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, euh.c(-2.0f, -1));
        linearLayout.addView(new btf(ex7.p2, context, false), euh.t(ex7.p2, ex7.p2, 1, 0, -12, 0, -8));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131742504, null));
        ane.X(textView, yle.d5, uleVar);
        textView.setTextSize(1, 17.0f);
        textView.setTypeface(nm.r1("fonts/rmedium.ttf"));
        textView.setGravity(17);
        TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 1, 0, 0, 0, 6), context);
        l.setText(fj6.M0(2131742503, null));
        int i2 = yle.t6;
        ane.X(l, i2, uleVar);
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        l.setLineSpacing(nm.M(1.0f), 1.0f);
        linearLayout.addView(l, euh.t(-1, -2, 1, 0, 0, 0, 24));
        orf orfVar = new orf(context, uleVar);
        orfVar.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        orfVar.a(R.drawable.wallet_learn_instant, fj6.M0(2131742406, null), fj6.M0(2131742405, null));
        linearLayout.addView(orfVar, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        orf orfVar2 = new orf(context, uleVar);
        orfVar2.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        orfVar2.a(R.drawable.wallet_learn_fees, fj6.M0(2131742475, null), fj6.M0(2131742474, null));
        linearLayout.addView(orfVar2, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        orf orfVar3 = new orf(context, uleVar);
        orfVar3.setPadding(nm.M(0.0f), nm.M(8.0f), nm.M(0.0f), nm.M(8.0f));
        orfVar3.a(R.drawable.wallet_learn_verified, fj6.M0(2131742591, null), fj6.M0(2131742590, null));
        linearLayout.addView(orfVar3, euh.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
        w61 h2 = mob.h(24, uleVar, context, true);
        h2.setText(fj6.M0(2131742508, null));
        linearLayout.addView(h2, euh.t(-1, 48, 1, 0, 0, 0, 0));
        u0i.b(h2, 0.02f, 1.1f);
        od6 od6Var = new od6(context, null);
        ane.X(od6Var, i2, uleVar);
        od6Var.setTextSize(1, 13.0f);
        od6Var.setGravity(17);
        od6Var.setText(j1(fj6.M0(2131742331, null), yle.Rc, uleVar, new rh1(context, (byte) 26)));
        linearLayout.addView(od6Var, euh.k(0.0f, 12.0f, 0.0f, 6.0f, -1, -2));
        h.Q = frameLayout;
        dz0[] dz0VarArr = {h};
        dz0VarArr[0].o0(true);
        dz0VarArr[0].D();
        h2.setOnClickListener(new g5(dz0VarArr, (byte) 8));
        dz0VarArr[0].show();
    }

    public static void Y0(int i, ule uleVar, Context context) {
        c F = c.F(i);
        if (F.R()) {
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                return;
            }
            Z0(context, i, A, true, null, uleVar);
        }
    }

    public static void Z0(Context context, final int i, String str, final boolean z, final e49 e49Var, final ule uleVar) {
        final dz0 dz0Var = new dz0(1, uleVar, context, false);
        dz0Var.p0(-12207881);
        dz0Var.E(-12207881);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setBackground(new vrf());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        frameLayout.addView(linearLayout, euh.f(-2.0f, -1, 55, nm.M(12.0f), nm.M(30.0f), nm.M(12.0f), nm.M(12.0f) + nm.n));
        urf urfVar = new urf(context, str);
        if (!z) {
            urfVar.b.setText(fj6.M0(2131746031, null));
        }
        linearLayout.addView(urfVar, euh.r(ex7.K4, ex7.Y4, 1));
        TextView textView = new TextView(context);
        textView.setText(fj6.M0(2131742428, null));
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(1.0f), 1.0f);
        linearLayout.addView(textView, euh.t(-1, -2, 1, 24, 0, 24, 20));
        final w61 w61Var = new w61(null, context, true);
        w61Var.setRoundRadius(24);
        w61Var.setColor(-1);
        w61Var.setTextColor(-15556886);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z) {
            spannableStringBuilder.append((CharSequence) "$");
            spannableStringBuilder.setSpan(new to2(R.drawable.wallet_buy, 0), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131742589, null));
        } else {
            to2 to2Var = new to2(R.drawable.mini_gram_24, 0);
            to2Var.c(nm.M(20.0f));
            spannableStringBuilder.append((CharSequence) "G");
            spannableStringBuilder.setSpan(to2Var, 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) fj6.M0(2131742404, null));
        }
        w61Var.setText(spannableStringBuilder);
        linearLayout.addView(w61Var, euh.t(-1, 48, 1, 0, 0, 0, 0));
        if (!z) {
            textView.setVisibility(8);
            w61Var.setVisibility(e49Var != null ? 0 : 8);
        }
        View l = sh4.l(context, R.drawable.ic_close_white);
        l.setPadding(nm.M(12.0f), nm.M(12.0f), nm.M(12.0f), nm.M(12.0f));
        l.setContentDescription(fj6.M0(2131751964, null));
        u0i.a(l);
        frameLayout.addView(l, euh.d(48, 48.0f, 51, 4.0f, 2.0f, 0.0f, 0.0f));
        dz0Var.Q = frameLayout;
        dz0Var.w = true;
        dz0Var.w0 = false;
        dz0Var.x0 = false;
        dz0Var.E(-12207881);
        l.setOnClickListener(new ki(dz0Var, (byte) 7));
        urfVar.f = new ow2(str, (byte) 10);
        dz0Var.show();
        dz0Var.u0(-12207881);
        nm.t3(dz0Var, -12207881, false, null);
        nm.n3(dz0Var, false);
        if (Build.VERSION.SDK_INT >= 29 && dz0Var.getWindow() != null) {
            dz0Var.getWindow().setNavigationBarContrastEnforced(false);
        }
        w61Var.setOnClickListener(new View.OnClickListener() { // from class: gqf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z2 = z;
                dz0 dz0Var2 = dz0Var;
                if (!z2) {
                    dz0Var2.dismiss();
                    e49Var.run();
                    return;
                }
                w61 w61Var2 = w61Var;
                if (w61Var2.U) {
                    return;
                }
                w61Var2.setLoading(true);
                lqf lqfVar = new lqf(w61Var2, dz0Var2, uleVar, (byte) 0);
                int i2 = i;
                c F = c.F(i2);
                F.H0(new mre(i2, lqfVar, F, (byte) 6));
            }
        });
    }

    public static SpannableStringBuilder j1(String str, int i, ule uleVar, Runnable runnable) {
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
            spannableStringBuilder.setSpan(new vh1(i, uleVar, runnable), indexOf, i2 + indexOf, 0);
        }
        return spannableStringBuilder;
    }

    public static void r1(l8f l8fVar, boolean z) {
        boolean canScrollVertically = l8fVar.canScrollVertically(-1);
        l8fVar.j3.O(z);
        l8fVar.e0();
        if (canScrollVertically) {
            return;
        }
        l8fVar.i3.g1(0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x03d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0548  */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LinearLayout s0(final Context context, int i, TL_wallet.walletTransaction wallettransaction, pbf pbfVar, nbf nbfVar, byte[] bArr, wh2 wh2Var, ule uleVar, kt7[] kt7VarArr, boolean z) {
        String A;
        String str;
        yqf yqfVar;
        TextView textView;
        ImageView imageView;
        float f;
        int i2;
        SpannableString[] spannableStringArr;
        jhe jheVar;
        LinearLayout linearLayout;
        final String[] strArr;
        boolean[] zArr;
        ImageView imageView2;
        TextView[] textViewArr;
        TL_wallet.walletTransaction wallettransaction2;
        zqf zqfVar;
        int i3;
        brf brfVar;
        final kt7[] kt7VarArr2;
        ViewGroup viewGroup;
        ?? r1;
        final ule uleVar2 = uleVar;
        boolean z2 = pbfVar != null;
        final ?? j = y69.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        j.addView(frameLayout, euh.o(-1, 56));
        int i4 = yle.A6;
        yle.u0(i4, uleVar2);
        int i5 = yle.c6;
        int u0 = yle.u0(i5, uleVar2);
        ImageView imageView3 = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(R.drawable.ic_ab_close);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView3, i4, uleVar2, mode);
        qw9 d0 = yle.d0(u0, 1, -1);
        wme M = ane.M(i5);
        imageView3.setBackground(d0);
        ane.j(imageView3, d0, null, M, uleVar2);
        imageView3.setContentDescription(fj6.M0(2131751964, null));
        frameLayout.addView(imageView3, euh.d(48, 48.0f, 19, 4.0f, -2.0f, 0.0f, 0.0f));
        ImageView imageView4 = new ImageView(context);
        imageView4.setScaleType(scaleType);
        imageView4.setImageResource(R.drawable.ic_ab_other);
        ane.s(imageView4, i4, uleVar2, mode);
        qw9 d02 = yle.d0(u0, 1, -1);
        wme M2 = ane.M(i5);
        imageView4.setBackground(d02);
        ane.j(imageView4, d02, null, M2, uleVar2);
        imageView4.setContentDescription(fj6.M0(2131754834, null));
        imageView4.setVisibility(pbfVar != null ? 8 : 0);
        frameLayout.addView(imageView4, euh.d(44, 48.0f, 21, 0.0f, 2.0f, 4.0f, 0.0f));
        ?? linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        j.addView(linearLayout2, euh.k(14.0f, wallettransaction.key_change ? -20.0f : -40.0f, 14.0f, 24.0f, -1, -2));
        btf btfVar = new btf(ex7.E1, context, z);
        btfVar.setTag(btf.class);
        linearLayout2.addView(btfVar, euh.t(ex7.E1, ex7.E1, 1, 0, 0, 0, -8));
        yqf yqfVar2 = new yqf(context);
        yqfVar2.setSingleLine(true);
        yqfVar2.setGravity(17);
        yqfVar2.setIncludeFontPadding(false);
        yqfVar2.setTextSize(1, 40.0f);
        yqfVar2.setTypeface(nm.o());
        linearLayout2.addView(yqfVar2, euh.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        int i6 = yle.t6;
        ane.X(textView2, i6, uleVar2);
        linearLayout2.addView(textView2, euh.t(-1, 20, 1, 0, 3, 0, 0));
        if (wallettransaction.key_change) {
            linearLayout2.removeAllViews();
            FrameLayout frameLayout2 = new FrameLayout(context);
            frameLayout2.setBackground(yle.J(nm.M(76.0f), -7956054, -9534569));
            ImageView imageView5 = new ImageView(context);
            imageView5.setImageResource(R.drawable.wallet_transaction_key);
            imageView5.setScaleType(ImageView.ScaleType.FIT_CENTER);
            frameLayout2.addView(imageView5, euh.e(44, 44, 17));
            linearLayout2.addView(frameLayout2, euh.r(76, 76, 1));
            TextView textView3 = new TextView(context);
            textView3.setText(fj6.M0(2131742488, null));
            sh4.w(textView3, i4, uleVar2, 1, 18.0f);
            textView3.setGravity(17);
            textView3.setIncludeFontPadding(false);
            linearLayout2.addView(textView3, euh.t(-1, 24, 1, 12, 12, 12, 0));
        } else if (wallettransaction.nft != null) {
            linearLayout2.removeAllViews();
            TL_wallet.nftItem nftitem = wallettransaction.nft;
            cg0 cg0Var = new cg0(context);
            cg0Var.setRoundRadius(nm.M(12.0f));
            cg0Var.setContentDescription(nftitem.name);
            Drawable mutate = context.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            ane.x(cg0Var, mutate, i6, uleVar2, mode);
            au5 c = kn2.c(nftitem, false);
            if (c != null) {
                cg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                cg0Var.setImageDrawable(mutate);
            }
            linearLayout2.addView(cg0Var, euh.r(ex7.E1, ex7.E1, 1));
            TextView textView4 = new TextView(context);
            textView4.setText(TextUtils.isEmpty(nftitem.name) ? fj6.M0(2131742584, null) : nftitem.name);
            sh4.w(textView4, i4, uleVar2, 1, 17.0f);
            textView4.setGravity(17);
            linearLayout2.addView(textView4, euh.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
        }
        if (wallettransaction.incoming) {
            TL_wallet.WalletTransactionPeer walletTransactionPeer = wallettransaction.peer;
            if (walletTransactionPeer == null) {
                str = null;
                if (pbfVar != null) {
                    if (wallettransaction.comment_encrypted || wallettransaction.comment_encrypted_preparing) {
                        f = 11.0f;
                        if (wallettransaction.comment_encrypted_preparing || !TextUtils.isEmpty(str)) {
                            qza qzaVar = new qza(uleVar2, context, false);
                            qzaVar.r = false;
                            qzaVar.setTextSize(1, 15.0f);
                            ane.X(qzaVar, i4, uleVar2);
                            StringBuilder sb = new StringBuilder(25);
                            int i7 = 0;
                            for (int i8 = 25; i7 < i8; i8 = 25) {
                                sb.append("a");
                                i7++;
                            }
                            SpannableString spannableString = new SpannableString(sb.toString());
                            oke okeVar = new oke();
                            okeVar.a |= 256;
                            spannableString.setSpan(new pke(okeVar, 0), 0, spannableString.length(), 33);
                            qzaVar.setText(spannableString);
                            db7 db7Var = new db7(0, false, false, null);
                            db7Var.x = false;
                            db7Var.w = Integer.valueOf(yle.u0(yle.Sl, uleVar2));
                            qzaVar.setBackground(db7Var);
                            qzaVar.setPadding(nm.M(19.0f), nm.M(6.0f), nm.M(15.0f), nm.M(11.0f));
                            linearLayout2.addView(qzaVar, euh.t(-2, -2, 1, 32, 15, 32, 0));
                            u0i.a(qzaVar);
                            i2 = 1;
                            yqfVar = yqfVar2;
                            textView = textView2;
                            imageView = imageView4;
                            uleVar2 = uleVar;
                            qzaVar.setOnClickListener(new m83(new boolean[]{false}, kt7VarArr, uleVar, qzaVar, wallettransaction, i, str));
                            SpannableString[] spannableStringArr2 = new SpannableString[i2];
                            TextView[] textViewArr2 = new TextView[i2];
                            jhe jheVar2 = new jhe(context, uleVar2);
                            j.addView(jheVar2, euh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                            String[] strArr2 = {wallettransaction.comment};
                            final boolean[] zArr2 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                            if (pbfVar != null) {
                                final FrameLayout frameLayout3 = new FrameLayout(context);
                                int M3 = nm.M(22.0f);
                                int M4 = nm.M(22.0f);
                                int i9 = yle.U6;
                                ShapeDrawable a0 = yle.a0(M3, M4, yle.u0(i9, uleVar2));
                                wme M5 = ane.M(i9);
                                frameLayout3.setBackground(a0);
                                ane.j(frameLayout3, a0, M5, null, uleVar2);
                                final lkf lkfVar = new lkf(textViewArr2, spannableStringArr2, (byte) 14);
                                final Runnable[] runnableArr = new Runnable[1];
                                ule uleVar3 = uleVar2;
                                spannableStringArr = spannableStringArr2;
                                final am0 am0Var = new am0(runnableArr, textViewArr2, i, uleVar3, wallettransaction, strArr2, zArr2, bArr);
                                jheVar = jheVar2;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                zqf zqfVar2 = new zqf(context, uleVar3);
                                zqfVar2.setHint(fj6.M0(2131742447, null));
                                zqfVar2.setText(strArr2[0]);
                                zqfVar2.setPadding(nm.M(16.0f), nm.M(f), nm.M(64.0f), nm.M(12.0f));
                                int i10 = yle.A6;
                                ane.X(zqfVar2, i10, uleVar3);
                                wme K = ane.K(0.65f, i10);
                                ane.n(zqfVar2, 1, K.a, -1, 2, K.d, uleVar);
                                uleVar2 = uleVar;
                                zqfVar2.setMaxLines(4);
                                frameLayout3.addView(zqfVar2, euh.d(-1, -2.0f, ex7.D1, 0.0f, 0.0f, (wallettransaction2.nft != null || bArr == null) ? 0.0f : 44.0f, 0.0f));
                                zqfVar2.addTextChangedListener(new arf(strArr2, lkfVar, runnableArr, am0Var));
                                if (wallettransaction2.nft != null || bArr == null) {
                                    zArr = zArr2;
                                    strArr = strArr2;
                                    viewGroup = frameLayout3;
                                    r1 = j;
                                    zqfVar = zqfVar2;
                                    imageView2 = imageView3;
                                } else {
                                    FrameLayout frameLayout4 = new FrameLayout(context);
                                    u0i.a(frameLayout4);
                                    final ImageView imageView6 = new ImageView(context);
                                    frameLayout4.addView(imageView6, euh.c(-1.0f, -1));
                                    imageView6.setScaleType(ImageView.ScaleType.CENTER);
                                    ane.s(imageView6, zArr2[0] ? yle.xi : yle.t6, uleVar2, PorterDuff.Mode.SRC_IN);
                                    imageView6.setImageResource(zArr2[0] ? R.drawable.wallet_comment_locked : R.drawable.wallet_comment_unlocked);
                                    int i11 = yle.c6;
                                    strArr = strArr2;
                                    qw9 d03 = yle.d0(yle.u0(i11, uleVar2), 1, -1);
                                    wme M6 = ane.M(i11);
                                    imageView6.setBackground(d03);
                                    ane.j(imageView6, d03, null, M6, uleVar2);
                                    final an5[] an5VarArr = new an5[1];
                                    zqfVar = zqfVar2;
                                    imageView2 = imageView3;
                                    View.OnClickListener onClickListener = new View.OnClickListener() { // from class: nqf
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            boolean[] zArr3 = zArr2;
                                            zArr3[0] = !zArr3[0];
                                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                                            duration.addUpdateListener(new ja1(imageView6, new AtomicBoolean(), zArr3, uleVar2, (byte) 1));
                                            duration.setInterpolator(i63.h);
                                            duration.setDuration(420L);
                                            duration.start();
                                            an5[] an5VarArr2 = an5VarArr;
                                            an5 an5Var = an5VarArr2[0];
                                            if (an5Var != null) {
                                                an5Var.f(true);
                                                an5VarArr2[0] = null;
                                            }
                                            LinearLayout linearLayout3 = j;
                                            if (linearLayout3.getParent() instanceof FrameLayout) {
                                                FrameLayout frameLayout5 = (FrameLayout) linearLayout3.getParent();
                                                an5 an5Var2 = new an5(context, 3);
                                                an5VarArr2[0] = an5Var2;
                                                an5Var2.t();
                                                an5Var2.setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
                                                an5Var2.v(fj6.M0(zArr3[0] ? 2131742435 : 2131742429, null));
                                                an5Var2.setTranslationY(-(nm.M(44.0f) + (linearLayout3.getHeight() - frameLayout3.getBottom())));
                                                an5Var2.q(1.0f, -nm.M(26.0f));
                                                an5Var2.s(20.0f);
                                                an5Var2.u(nm.M(12.0f), nm.M(4.0f), yle.q1(0.25f, -16777216));
                                                frameLayout5.addView(an5Var2, euh.e(-1, ex7.d3, 87));
                                                an5Var2.y();
                                                an5Var2.u0 = new ni(an5Var2, (byte) 10);
                                            }
                                            if (TextUtils.isEmpty(strArr[0])) {
                                                return;
                                            }
                                            lkfVar.run();
                                            Runnable[] runnableArr2 = runnableArr;
                                            Runnable runnable = runnableArr2[0];
                                            if (runnable != null) {
                                                runnable.run();
                                                runnableArr2[0] = null;
                                            }
                                            am0 am0Var2 = am0Var;
                                            nm.r(am0Var2);
                                            nm.i3(am0Var2, 1000L);
                                        }
                                    };
                                    zArr = zArr2;
                                    r1 = j;
                                    viewGroup = frameLayout3;
                                    uleVar2 = uleVar2;
                                    frameLayout4.setOnClickListener(onClickListener);
                                    viewGroup.addView(frameLayout4, euh.e(44, 44, 85));
                                }
                                r1.addView(viewGroup, euh.k(14.0f, 12.0f, 14.0f, 8.0f, -1, -2));
                                linearLayout = r1;
                            } else {
                                spannableStringArr = spannableStringArr2;
                                jheVar = jheVar2;
                                linearLayout = j;
                                strArr = strArr2;
                                zArr = zArr2;
                                imageView2 = imageView3;
                                textViewArr = textViewArr2;
                                wallettransaction2 = wallettransaction;
                                zqfVar = null;
                            }
                            w61 h = mob.h(24, uleVar2, context, true);
                            h.setText(fj6.M0(2131747363, null));
                            linearLayout.addView(h, euh.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                            final byte b = 0;
                            TL_wallet.walletTransaction[] wallettransactionArr = {wallettransaction2};
                            rm5 rm5Var = new rm5(linearLayout, yqfVar, textView, kt7VarArr, uleVar2, i, jheVar, pbfVar, context, textViewArr, spannableStringArr, (byte) 1);
                            LinearLayout linearLayout3 = linearLayout;
                            linearLayout3.setTag(new lkf(rm5Var, wallettransactionArr, (byte) 15));
                            rm5Var.a(wallettransaction2);
                            byte b2 = 21;
                            if (z2) {
                                i3 = i;
                                brfVar = null;
                            } else {
                                i3 = i;
                                brf brfVar2 = new brf(i3, wallettransactionArr, rm5Var);
                                if (wallettransaction2.preview) {
                                    c F = c.F(i3);
                                    String str2 = wallettransaction2.id;
                                    wy6 wy6Var = new wy6(wallettransaction2, rm5Var, wallettransactionArr, b2);
                                    HashMap hashMap = F.O;
                                    b bVar = F.n;
                                    if (bVar != null) {
                                        ArrayList arrayList = bVar.c;
                                        int size = arrayList.size();
                                        int i12 = 0;
                                        while (i12 < size) {
                                            Object obj = arrayList.get(i12);
                                            i12++;
                                            TL_wallet.walletTransaction wallettransaction3 = (TL_wallet.walletTransaction) obj;
                                            if (TextUtils.equals(wallettransaction3.id, str2)) {
                                                wy6Var.a(wallettransaction3);
                                                break;
                                            }
                                        }
                                    }
                                    if (hashMap.get(str2) != null) {
                                        wy6Var.a((TL_wallet.walletTransaction) hashMap.get(str2));
                                    } else {
                                        xee xeeVar = new xee();
                                        xeeVar.id = new ArrayList<>();
                                        xeeVar.id.add(str2);
                                        ConnectionsManager.getInstance(F.a).sendRequestTyped(xeeVar, new lc(b), new p((Object) F, (Object) wy6Var, (Object) str2, (byte) 15));
                                    }
                                }
                                brfVar = brfVar2;
                            }
                            boolean[] zArr3 = zArr;
                            String[] strArr3 = strArr;
                            linearLayout3.addOnAttachStateChangeListener(new crf(rm5Var, wallettransactionArr, brfVar, i3, nbfVar, kt7VarArr, strArr3, zArr3));
                            if (pbfVar != null) {
                                TL_wallet.nftItem nftitem2 = wallettransaction2.nft;
                                h.setText(fj6.V(null, null, 2131742408, nftitem2 != null ? TextUtils.isEmpty(nftitem2.name) ? fj6.M0(2131742584, null) : wallettransaction2.nft.name : c.y(Math.abs(wallettransaction2.amount), false)));
                                kt7VarArr2 = kt7VarArr;
                                h.setOnClickListener(new fe5(h, zqfVar, pbfVar, strArr3, zArr3, kt7VarArr2, uleVar, (byte) 2));
                            } else {
                                kt7VarArr2 = kt7VarArr;
                                if (wh2Var != null) {
                                    h.setText(fj6.M0(2131742448, null));
                                    h.setOnClickListener(new hge(wh2Var, kt7VarArr2, (byte) 21));
                                } else {
                                    h.setOnClickListener(new View.OnClickListener() { // from class: mqf
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b3 = b;
                                            kt7[] kt7VarArr3 = kt7VarArr2;
                                            switch (b3) {
                                                case 0:
                                                    kt7VarArr3[0].dismiss();
                                                    break;
                                                default:
                                                    kt7VarArr3[0].dismiss();
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            final byte b3 = 1;
                            imageView2.setOnClickListener(new View.OnClickListener() { // from class: mqf
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    byte b32 = b3;
                                    kt7[] kt7VarArr3 = kt7VarArr2;
                                    switch (b32) {
                                        case 0:
                                            kt7VarArr3[0].dismiss();
                                            break;
                                        default:
                                            kt7VarArr3[0].dismiss();
                                            break;
                                    }
                                }
                            });
                            ImageView imageView7 = imageView;
                            imageView7.setOnClickListener(new zf(kt7VarArr2, uleVar, i, imageView7, wallettransactionArr, context, (byte) 5));
                            return linearLayout3;
                        }
                    } else if (TextUtils.isEmpty(wallettransaction.comment)) {
                        f = 11.0f;
                    } else {
                        qza qzaVar2 = new qza(context);
                        qzaVar2.setTextSize(1, 15.0f);
                        ane.X(qzaVar2, i4, uleVar2);
                        f = 11.0f;
                        qzaVar2.setText(oz3.m(wallettransaction.comment, qzaVar2.getPaint().getFontMetricsInt(), false, null, 0));
                        qzaVar2.setTextIsSelectable(true);
                        db7 db7Var2 = new db7(0, false, false, null);
                        db7Var2.x = false;
                        db7Var2.w = Integer.valueOf(yle.u0(yle.Sl, uleVar2));
                        qzaVar2.setBackground(db7Var2);
                        qzaVar2.setPadding(nm.M(19.0f), nm.M(9.0f), nm.M(15.0f), nm.M(8.0f));
                        linearLayout2.addView(qzaVar2, euh.t(-2, -2, 1, 32, 16, 32, 0));
                    }
                    yqfVar = yqfVar2;
                    textView = textView2;
                    imageView = imageView4;
                } else {
                    yqfVar = yqfVar2;
                    textView = textView2;
                    imageView = imageView4;
                    f = 11.0f;
                }
                i2 = 1;
                SpannableString[] spannableStringArr22 = new SpannableString[i2];
                TextView[] textViewArr22 = new TextView[i2];
                jhe jheVar22 = new jhe(context, uleVar2);
                j.addView(jheVar22, euh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
                String[] strArr22 = {wallettransaction.comment};
                final boolean[] zArr22 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
                if (pbfVar != null) {
                }
                w61 h2 = mob.h(24, uleVar2, context, true);
                h2.setText(fj6.M0(2131747363, null));
                linearLayout.addView(h2, euh.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
                final byte b4 = 0;
                TL_wallet.walletTransaction[] wallettransactionArr2 = {wallettransaction2};
                rm5 rm5Var2 = new rm5(linearLayout, yqfVar, textView, kt7VarArr, uleVar2, i, jheVar, pbfVar, context, textViewArr, spannableStringArr, (byte) 1);
                LinearLayout linearLayout32 = linearLayout;
                linearLayout32.setTag(new lkf(rm5Var2, wallettransactionArr2, (byte) 15));
                rm5Var2.a(wallettransaction2);
                byte b22 = 21;
                if (z2) {
                }
                boolean[] zArr32 = zArr;
                String[] strArr32 = strArr;
                linearLayout32.addOnAttachStateChangeListener(new crf(rm5Var2, wallettransactionArr2, brfVar, i3, nbfVar, kt7VarArr, strArr32, zArr32));
                if (pbfVar != null) {
                }
                final byte b32 = 1;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: mqf
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b322 = b32;
                        kt7[] kt7VarArr3 = kt7VarArr2;
                        switch (b322) {
                            case 0:
                                kt7VarArr3[0].dismiss();
                                break;
                            default:
                                kt7VarArr3[0].dismiss();
                                break;
                        }
                    }
                });
                ImageView imageView72 = imageView;
                imageView72.setOnClickListener(new zf(kt7VarArr2, uleVar, i, imageView72, wallettransactionArr2, context, (byte) 5));
                return linearLayout32;
            }
            A = walletTransactionPeer.address;
        } else {
            A = c.F(i).A();
        }
        str = A;
        if (pbfVar != null) {
        }
        i2 = 1;
        SpannableString[] spannableStringArr222 = new SpannableString[i2];
        TextView[] textViewArr222 = new TextView[i2];
        jhe jheVar222 = new jhe(context, uleVar2);
        j.addView(jheVar222, euh.k(14.0f, 0.0f, 14.0f, 0.0f, -1, -2));
        String[] strArr222 = {wallettransaction.comment};
        final boolean[] zArr222 = {(wallettransaction.comment_encrypted || (z2 && bArr == null)) ? false : true};
        if (pbfVar != null) {
        }
        w61 h22 = mob.h(24, uleVar2, context, true);
        h22.setText(fj6.M0(2131747363, null));
        linearLayout.addView(h22, euh.k(14.0f, 14.0f, 14.0f, 14.0f, -1, 48));
        final byte b42 = 0;
        TL_wallet.walletTransaction[] wallettransactionArr22 = {wallettransaction2};
        rm5 rm5Var22 = new rm5(linearLayout, yqfVar, textView, kt7VarArr, uleVar2, i, jheVar, pbfVar, context, textViewArr, spannableStringArr, (byte) 1);
        LinearLayout linearLayout322 = linearLayout;
        linearLayout322.setTag(new lkf(rm5Var22, wallettransactionArr22, (byte) 15));
        rm5Var22.a(wallettransaction2);
        byte b222 = 21;
        if (z2) {
        }
        boolean[] zArr322 = zArr;
        String[] strArr322 = strArr;
        linearLayout322.addOnAttachStateChangeListener(new crf(rm5Var22, wallettransactionArr22, brfVar, i3, nbfVar, kt7VarArr, strArr322, zArr322));
        if (pbfVar != null) {
        }
        final byte b322 = 1;
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: mqf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3222 = b322;
                kt7[] kt7VarArr3 = kt7VarArr2;
                switch (b3222) {
                    case 0:
                        kt7VarArr3[0].dismiss();
                        break;
                    default:
                        kt7VarArr3[0].dismiss();
                        break;
                }
            }
        });
        ImageView imageView722 = imageView;
        imageView722.setOnClickListener(new zf(kt7VarArr2, uleVar, i, imageView722, wallettransactionArr22, context, (byte) 5));
        return linearLayout322;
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
            return fj6.M0(2131742298, null);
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

    public static SpannableStringBuilder x0(int i, long j, ule uleVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("G ");
        to2 to2Var = new to2(R.drawable.wallet_gram_small, 2);
        to2Var.d = false;
        to2Var.c(nm.M(16.0f));
        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
        BigDecimal movePointLeft = new BigDecimal(j).movePointLeft(9);
        spannableStringBuilder.append((CharSequence) (movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        CharSequence s = c.F(i).s(j, true);
        if (!TextUtils.isEmpty(s)) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) "  ~\u2009").append(s);
            spannableStringBuilder.setSpan(new bt4(yle.t6, uleVar), length, spannableStringBuilder.length(), 33);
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
        sqf sqfVar;
        if (this.z0 || (sqfVar = this.w0) == null || !sqfVar.isAttachedToWindow()) {
            return false;
        }
        ViewParent parent = this.w0.getParent();
        xa xaVar = this.a;
        return parent == xaVar.i3.m(xaVar.j3.H.size() - 1);
    }

    public final boolean C0() {
        View m;
        xa xaVar = this.a;
        return xaVar != null && (m = xaVar.i3.m(this.h)) != null && this.J0 < 0.5f && m.getBottom() > this.a.getPaddingTop();
    }

    public final boolean D0() {
        sqf sqfVar = this.w0;
        return sqfVar != null && this.a != null && (sqfVar.getParent() instanceof View) && ((View) this.w0.getParent()).getTop() <= this.a.getPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(Context context, nva nvaVar, View view) {
        c F = c.F(this.currentAccount);
        final h16 L = h16.L(this, view);
        L.d0(0.0f, -nm.M(48.0f));
        final byte b = 0;
        L.s = (short) 0;
        L.Y(5);
        h16 M = L.M();
        M.b(R.drawable.ic_ab_back, fj6.M0(2131742601, null), new hp1(L, b), false);
        M.k();
        ScrollView scrollView = new ScrollView(context);
        LinearLayout linearLayout = new LinearLayout(context);
        final byte b2 = 1;
        linearLayout.setOrientation(1);
        scrollView.addView(linearLayout);
        tmf tmfVar = new tmf((Object) this, (Object) linearLayout, (Object) F, (Object) L, (byte) 4);
        M.r(scrollView, euh.o(-1, ex7.U5));
        L.b(R.drawable.wallet_globe, fj6.M0(2131742556, null), new def(tmfVar, L, M, (byte) 10), false);
        a8 B = L.B();
        q63 q63Var = F.h;
        String i = q63Var.i();
        boolean isEmpty = TextUtils.isEmpty(i);
        String str = i;
        if (isEmpty) {
            B.setSubtext("USD");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131748415, null));
            spannableStringBuilder.setSpan(new xh6(nm.M(75.0f), B.b), 0, spannableStringBuilder.length(), 33);
            str = spannableStringBuilder;
        }
        B.setSubtext(str);
        final tmf tmfVar2 = new tmf((Object) F, (Object) new boolean[]{q63Var.f() != null}, (Object) B, (Object) tmfVar, (byte) 5);
        this.b1.add(tmfVar2);
        tmfVar.run();
        L.b(R.drawable.wallet_lock, fj6.M0(2131747189, null), new Runnable(this) { // from class: kqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b;
                h16 h16Var = L;
                wrf wrfVar = this.b;
                wrfVar.getClass();
                switch (b3) {
                    case 0:
                        h16Var.v();
                        wrfVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        h16Var.v();
                        wrfVar.presentFragment(new luf());
                        break;
                    case 2:
                        h16Var.v();
                        wrfVar.presentFragment(new f61((byte) 1));
                        break;
                    default:
                        h16Var.v();
                        wrf.X0(wrfVar.getParentActivity(), wrfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        L.b(R.drawable.wallet_key, fj6.M0(2131742487, null), new Runnable(this) { // from class: kqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                h16 h16Var = L;
                wrf wrfVar = this.b;
                wrfVar.getClass();
                switch (b3) {
                    case 0:
                        h16Var.v();
                        wrfVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        h16Var.v();
                        wrfVar.presentFragment(new luf());
                        break;
                    case 2:
                        h16Var.v();
                        wrfVar.presentFragment(new f61((byte) 1));
                        break;
                    default:
                        h16Var.v();
                        wrf.X0(wrfVar.getParentActivity(), wrfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        final byte b3 = 2;
        L.l(R.drawable.wallet_apps, fj6.M0(2131742564, null), new Runnable(this) { // from class: kqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                h16 h16Var = L;
                wrf wrfVar = this.b;
                wrfVar.getClass();
                switch (b32) {
                    case 0:
                        h16Var.v();
                        wrfVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        h16Var.v();
                        wrfVar.presentFragment(new luf());
                        break;
                    case 2:
                        h16Var.v();
                        wrfVar.presentFragment(new f61((byte) 1));
                        break;
                    default:
                        h16Var.v();
                        wrf.X0(wrfVar.getParentActivity(), wrfVar.getResourceProvider());
                        break;
                }
            }
        }, !F.g.d.isEmpty());
        L.k();
        final byte b4 = 3;
        L.b(R.drawable.wallet_help, fj6.M0(2131742271, null), new Runnable(this) { // from class: kqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                h16 h16Var = L;
                wrf wrfVar = this.b;
                wrfVar.getClass();
                switch (b32) {
                    case 0:
                        h16Var.v();
                        wrfVar.presentFragment(PasscodeActivity.v0());
                        break;
                    case 1:
                        h16Var.v();
                        wrfVar.presentFragment(new luf());
                        break;
                    case 2:
                        h16Var.v();
                        wrfVar.presentFragment(new f61((byte) 1));
                        break;
                    default:
                        h16Var.v();
                        wrf.X0(wrfVar.getParentActivity(), wrfVar.getResourceProvider());
                        break;
                }
            }
        }, false);
        pva simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay != null) {
            simpleMenuOverlay.setOutlineProvider(null);
            simpleMenuOverlay.setTranslationZ(nm.M(20.0f));
            ViewGroup viewGroup = L.H;
            if (viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) {
                gva gvaVar = this.simpleActionBar;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup;
                pva menuOverlay = gvaVar.getMenuOverlay();
                if (menuOverlay != null && nvaVar.getParent() == gvaVar.d) {
                    menuOverlay.h(gvaVar, nvaVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    L.p = new sy0(simpleMenuOverlay, (byte) 4);
                    simpleMenuOverlay.setOnClosed(new Runnable(this) { // from class: jqf
                        public final /* synthetic */ wrf b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b2;
                            tmf tmfVar3 = tmfVar2;
                            wrf wrfVar = this.b;
                            switch (b5) {
                                case 0:
                                    wrfVar.b1.remove(tmfVar3);
                                    break;
                                default:
                                    wrfVar.b1.remove(tmfVar3);
                                    break;
                            }
                        }
                    });
                    return;
                }
            }
        }
        L.p = new Runnable(this) { // from class: jqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b;
                tmf tmfVar3 = tmfVar2;
                wrf wrfVar = this.b;
                switch (b5) {
                    case 0:
                        wrfVar.b1.remove(tmfVar3);
                        break;
                    default:
                        wrfVar.b1.remove(tmfVar3);
                        break;
                }
            }
        };
        L.c0();
    }

    public final void H0() {
        f21.u(getParentActivity(), c.F(this.currentAccount).j);
    }

    public final void I0() {
        TL_wallet.walletTransaction wallettransaction;
        TL_wallet.walletStakingInfo d = bb5.e(this.currentAccount).d();
        if (d == null || d.pending_ton <= 0) {
            wallettransaction = null;
        } else {
            wallettransaction = new TL_wallet.walletTransaction();
            ab5 ab5Var = new ab5();
            ab5Var.action = t4d.b;
            wallettransaction.peer = ab5Var;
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
        TL_wallet.walletStakingInfo d = bb5.e(this.currentAccount).d();
        if (d == null || d.staked <= 0) {
            awf.i(getParentActivity(), this.currentAccount, getResourceProvider(), new eqf(this, (byte) 12));
            return;
        }
        Activity parentActivity = getParentActivity();
        int i2 = this.currentAccount;
        ule resourceProvider = getResourceProvider();
        eqf eqfVar = new eqf(this, (byte) 10);
        eqf eqfVar2 = new eqf(this, (byte) 11);
        TL_wallet.walletStakingInfo d2 = bb5.e(i2).d();
        if (d2 == null) {
            return;
        }
        dz0 j = nu8.j(parentActivity, false, 1, resourceProvider);
        FrameLayout frameLayout = new FrameLayout(parentActivity);
        LinearLayout h = awf.h(2131742334, resourceProvider, parentActivity);
        frameLayout.addView(h, euh.c(-2.0f, -1));
        jhe jheVar = new jhe(parentActivity, resourceProvider);
        jheVar.g(fj6.M0(2131742351, null), awf.j(i2, awf.f(awf.d(d2.staked), false), d2.staked, false, resourceProvider), null, null);
        if (d2.hasEarnedTotal()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(awf.f(awf.e(d2.earned_total, true), false));
            if (d2.earned_total > 0) {
                spannableStringBuilder.setSpan(new bt4(yle.dk, resourceProvider), 1, spannableStringBuilder.length(), 33);
            }
            jheVar.g(fj6.M0(2131742357, null), awf.j(i2, spannableStringBuilder, d2.earned_total, false, resourceProvider), null, null);
        }
        jheVar.g(fj6.M0(2131742354, null), fj6.a0(null, null, 2131742363, awf.b(d2.apr)), null, null);
        if (d2.hasDailyProfit() && d2.daily_profit > 0) {
            String M0 = fj6.M0(2131742356, null);
            long j2 = d2.daily_profit;
            jheVar.g(M0, awf.j(i2, awf.f(awf.e(j2, false), false), j2, true, resourceProvider), null, null);
        }
        if (d2.hasMonthlyProfit() && d2.monthly_profit > 0) {
            String M02 = fj6.M0(2131742355, null);
            long j3 = d2.monthly_profit;
            jheVar.g(M02, awf.j(i2, awf.f(awf.e(j3, false), false), j3, true, resourceProvider), null, null);
        }
        h.addView(jheVar, euh.k(8.0f, 0.0f, 8.0f, 0.0f, -1, -2));
        if (d2.halted) {
            i = 2131742370;
        } else {
            if (!d2.deposits_closed) {
                str = null;
                if (str != null) {
                    TextView textView = new TextView(parentActivity);
                    textView.setTextSize(1, 13.0f);
                    textView.setGravity(17);
                    ane.X(textView, yle.t6, resourceProvider);
                    textView.setText(str);
                    h.addView(textView, euh.k(16.0f, 14.0f, 16.0f, 0.0f, -1, -2));
                }
                if (d2.halted) {
                    LinearLayout m = sh4.m(parentActivity, 0);
                    h.addView(m, euh.k(8.0f, 24.0f, 8.0f, 12.0f, -1, 48));
                    w61 w61Var = new w61(resourceProvider, parentActivity, true);
                    w61Var.setRoundRadius(24);
                    int i3 = yle.fk;
                    w61Var.setColor(yle.u0(i3, resourceProvider));
                    w61Var.i(awf.k(yle.u0(i3, resourceProvider), fj6.M0(2131742339, null), false), false, true);
                    w61Var.setOnClickListener(new hge(j, eqfVar, (byte) 24));
                    m.addView(w61Var, euh.m(1.0f, 0, 48, 0, d2.deposits_closed ? 0 : 5, 0));
                    if (!d2.deposits_closed) {
                        w61 w61Var2 = new w61(resourceProvider, parentActivity, true);
                        w61Var2.setRoundRadius(24);
                        w61Var2.i(awf.k(yle.u0(yle.xi, resourceProvider), fj6.M0(2131742346, null), true), false, true);
                        w61Var2.setOnClickListener(new hge(j, eqfVar2, (byte) 25));
                        m.addView(w61Var2, euh.m(1.0f, 0, 48, 5, 0, 0));
                    }
                } else {
                    h.setPadding(h.getPaddingLeft(), h.getPaddingTop(), h.getPaddingRight(), nm.M(16.0f));
                }
                ImageView imageView = new ImageView(parentActivity);
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                imageView.setImageResource(R.drawable.ic_close_white);
                ane.s(imageView, yle.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
                int i4 = yle.c6;
                qw9 d0 = yle.d0(yle.u0(i4, resourceProvider), 1, -1);
                wme M = ane.M(i4);
                imageView.setBackground(d0);
                ane.j(imageView, d0, null, M, resourceProvider);
                imageView.setContentDescription(fj6.M0(2131751964, null));
                imageView.setOnClickListener(new ki(j, (byte) 9));
                frameLayout.addView(imageView, euh.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
                j.Q = frameLayout;
                j.show();
            }
            i = 2131742381;
        }
        str = fj6.M0(i, null);
        if (str != null) {
        }
        if (d2.halted) {
        }
        ImageView imageView2 = new ImageView(parentActivity);
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(R.drawable.ic_close_white);
        ane.s(imageView2, yle.A6, resourceProvider, PorterDuff.Mode.SRC_IN);
        int i42 = yle.c6;
        qw9 d02 = yle.d0(yle.u0(i42, resourceProvider), 1, -1);
        wme M2 = ane.M(i42);
        imageView2.setBackground(d02);
        ane.j(imageView2, d02, null, M2, resourceProvider);
        imageView2.setContentDescription(fj6.M0(2131751964, null));
        imageView2.setOnClickListener(new ki(j, (byte) 9));
        frameLayout.addView(imageView2, euh.d(40, 40.0f, 51, 8.0f, 0.0f, 0.0f, 0.0f));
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
        w61 w61Var = this.N0;
        if (w61Var.U) {
            return;
        }
        w61Var.setLoading(true);
        boolean z = false;
        F.H0(new sb1((Object) F, (Object) new yn9(this, F, (byte) 29), z, z, (byte) 3));
    }

    public final void N0(String str, c cVar, h16 h16Var, LinearLayout linearLayout, c0c c0cVar) {
        if (c0cVar == null) {
            return;
        }
        a8 a8Var = new a8(2, this.resourceProvider, getParentActivity(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(c0cVar.currency);
        a8Var.setSubtext(!TextUtils.isEmpty(c0cVar.translatedTitle) ? c0cVar.translatedTitle : c0cVar.title);
        boolean equals = TextUtils.equals(str, c0cVar.currency);
        a8Var.b.setPadding(0, 0, nm.M(equals ? 42.0f : 0.0f), 0);
        a8Var.setChecked(equals);
        a8Var.setOnClickListener(new l35(cVar, c0cVar, h16Var, (byte) 25));
        linearLayout.addView(a8Var, euh.o(ex7.d3, -2));
    }

    public final void O0(LinearLayout linearLayout, c cVar, h16 h16Var) {
        c0c c0cVar;
        wrf wrfVar;
        ArrayList<c0c> arrayList;
        LinearLayout linearLayout2 = linearLayout;
        c cVar2 = cVar;
        linearLayout2.removeAllViews();
        String g = cVar2.h.g();
        ohd f = cVar2.h.f();
        if (f == null) {
            for (int i = 0; i < 3; i++) {
                lp4 lp4Var = new lp4(getParentActivity(), getResourceProvider());
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(31);
                linearLayout2.addView(lp4Var, euh.o(ex7.d3, -2));
            }
            return;
        }
        q63 q63Var = cVar2.h;
        q63Var.getClass();
        ArrayList arrayList2 = new ArrayList();
        ohd f2 = q63Var.f();
        c0c c0cVar2 = null;
        if (f2 == null || (arrayList = f2.rates) == null) {
            c0cVar = null;
        } else {
            int size = arrayList.size();
            c0cVar = null;
            int i2 = 0;
            while (i2 < size) {
                c0c c0cVar3 = arrayList.get(i2);
                i2++;
                c0c c0cVar4 = c0cVar3;
                if (c0cVar4 != null) {
                    if (TextUtils.equals(c0cVar4.currency, "USD")) {
                        c0cVar2 = c0cVar4;
                    } else if (TextUtils.equals(c0cVar4.currency, "EUR")) {
                        c0cVar = c0cVar4;
                    }
                }
            }
        }
        if (c0cVar2 == null) {
            c0cVar2 = q63.e();
        }
        arrayList2.add(c0cVar2);
        if (c0cVar != null) {
            arrayList2.add(c0cVar);
        }
        if (f2 != null && f2.rates != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(q63Var.g());
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) a.b.getSystemService("input_method");
                if (inputMethodManager != null) {
                    q63.b(linkedHashSet, inputMethodManager.getCurrentInputMethodSubtype());
                    Iterator<InputMethodInfo> it = inputMethodManager.getEnabledInputMethodList().iterator();
                    while (it.hasNext()) {
                        Iterator<InputMethodSubtype> it2 = inputMethodManager.getEnabledInputMethodSubtypeList(it.next(), true).iterator();
                        while (it2.hasNext()) {
                            q63.b(linkedHashSet, it2.next());
                        }
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
            q63.a(linkedHashSet, (String) mk7.w1(q63Var.a).r4.g0.g);
            q63.c(linkedHashSet, fj6.D0().y);
            q63.c(linkedHashSet, fj6.D0().z);
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                if (!TextUtils.equals(str, "USD") && !TextUtils.equals(str, "EUR")) {
                    ArrayList<c0c> arrayList3 = f2.rates;
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size2) {
                            c0c c0cVar5 = arrayList3.get(i3);
                            i3++;
                            c0c c0cVar6 = c0cVar5;
                            if (c0cVar6 != null && TextUtils.equals(c0cVar6.currency, str)) {
                                arrayList2.add(c0cVar6);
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
            c0c c0cVar7 = (c0c) arrayList2.get(i4);
            if (c0cVar7 != null && hashSet.add(c0cVar7.currency)) {
                N0(g, cVar2, h16Var, linearLayout2, c0cVar7);
            }
            i4++;
            cVar2 = cVar;
        }
        if (hashSet.isEmpty() || f.rates.isEmpty()) {
            wrfVar = this;
        } else {
            wrfVar = this;
            linearLayout2.addView(new j8(getParentActivity(), wrfVar.resourceProvider), euh.o(-1, 8));
        }
        int i5 = 0;
        while (i5 < f.rates.size()) {
            c0c c0cVar8 = f.rates.get(i5);
            if (c0cVar8 != null && !hashSet.contains(c0cVar8.currency)) {
                wrfVar.N0(g, cVar, h16Var, linearLayout2, c0cVar8);
            }
            i5++;
            wrfVar = this;
            linearLayout2 = linearLayout;
        }
    }

    public final void P0(String str) {
        Uri y1 = y1(str);
        String z1 = z1(y1);
        if (z1 != null) {
            int i = this.currentAccount;
            mk7.w1(i).e2().a(z1, null, new fs0(i, (Object) new iqf(this, (byte) 4), (byte) 6));
        } else {
            if ((getParentActivity() instanceof LaunchActivity) && new dd6((LaunchActivity) getParentActivity(), this.currentAccount, null, false).g(y1)) {
                return;
            }
            nm.h3(new eqf(this, (byte) 18));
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
        ule resourceProvider = getResourceProvider();
        Pattern pattern = yaf.a;
        taf tafVar = new taf(parentActivity, str, resourceProvider, true, i);
        mxd mxdVar = new mxd();
        s5c s5cVar = new s5c();
        s5cVar.username = str;
        mxdVar.collectible = s5cVar;
        ConnectionsManager.getInstance(i).sendRequest(mxdVar, new c95(tafVar, (byte) 2));
    }

    public final void S0() {
        b bVar;
        l8f l8fVar = this.C0[0];
        if (l8fVar == null || !l8fVar.K || (bVar = this.O0) == null || bVar.l || bVar.i || l8fVar.i3.M0() < l8fVar.j3.H.size() - 3) {
            return;
        }
        this.O0.i();
    }

    public final CharSequence T0(int i) {
        vo voVar;
        float f;
        CharSequence[] charSequenceArr = this.a1;
        if (charSequenceArr[i] == null) {
            charSequenceArr[i] = new SpannableString("l");
            if (i == 0) {
                voVar = this.E0;
                f = 100.0f;
            } else {
                voVar = this.F0;
                f = 50.0f;
            }
            xh6 xh6Var = new xh6(nm.M(f), voVar);
            xh6Var.a(yle.q1(0.45f, -1), yle.q1(0.2f, -1));
            CharSequence charSequence = charSequenceArr[i];
            ((SpannableString) charSequence).setSpan(xh6Var, 0, charSequence.length(), 33);
        }
        return charSequenceArr[i];
    }

    public final void U0(boolean z) {
        if (bb5.e(this.currentAccount).j()) {
            eu2.v(null, 2131742338, v41.b0(this), R.raw.error, 36);
        } else {
            presentFragment(new xvf(z));
        }
    }

    public final void W0(TL_wallet.nftItem nftitem) {
        TL_stars.StarGift starGift = nftitem.gift;
        String str = null;
        if (starGift instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
            v4b v4bVar = new v4b(getParentActivity(), this.currentAccount, 0L, getResourceProvider(), null);
            v4bVar.g3 = nftitem;
            if (this.s0 != null) {
                v4bVar.h3 = new erf(this, tL_starGiftUnique, nftitem);
                v4bVar.i3 = new frf(this, nftitem);
            }
            v4bVar.n2(tL_starGiftUnique.slug, tL_starGiftUnique, null);
            showDialog(v4bVar);
            return;
        }
        Activity parentActivity = getParentActivity();
        ule resourceProvider = getResourceProvider();
        if (parentActivity != null) {
            String l = yaf.l(t9f.w0, nftitem);
            byte b = 2;
            boolean z = false;
            if (l != null) {
                int i = t9f.w0;
                taf tafVar = new taf(parentActivity, l, resourceProvider, z, i);
                mxd mxdVar = new mxd();
                s5c s5cVar = new s5c();
                s5cVar.username = l;
                mxdVar.collectible = s5cVar;
                ConnectionsManager.getInstance(i).sendRequest(mxdVar, new c95(tafVar, b));
                return;
            }
            int i2 = yle.U6;
            int u0 = yle.u0(i2, resourceProvider);
            int i3 = yle.A6;
            yle.u0(i3, resourceProvider);
            tqf tqfVar = new tqf(1, resourceProvider, parentActivity, false);
            tqfVar.d0 = i2;
            tqfVar.p0(u0);
            tqfVar.E(u0);
            ScrollView scrollView = new ScrollView(parentActivity);
            scrollView.setFillViewport(true);
            scrollView.setVerticalScrollBarEnabled(false);
            LinearLayout linearLayout = new LinearLayout(parentActivity);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(1);
            float f = 12.0f;
            linearLayout.setPadding(nm.M(12.0f), nm.M(28.0f), nm.M(12.0f), nm.M(12.0f));
            scrollView.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
            cg0 cg0Var = new cg0(parentActivity);
            cg0Var.setRoundRadius(nm.M(12.0f));
            cg0Var.setContentDescription(nftitem.name);
            Drawable mutate = parentActivity.getResources().getDrawable(R.drawable.wallet_nft_placeholder).mutate();
            int i4 = yle.t6;
            ane.x(cg0Var, mutate, i4, resourceProvider, PorterDuff.Mode.SRC_IN);
            au5 c = kn2.c(nftitem, false);
            if (c != null) {
                cg0Var.m(c, "120_120", mutate, nftitem);
            } else {
                cg0Var.setImageDrawable(mutate);
            }
            linearLayout.addView(cg0Var, euh.r(ex7.E1, ex7.E1, 1));
            TextView textView = new TextView(parentActivity);
            textView.setText(TextUtils.isEmpty(nftitem.name) ? fj6.M0(2131742584, null) : nftitem.name);
            sh4.w(textView, i3, resourceProvider, 1, 17.0f);
            int i5 = 17;
            textView.setGravity(17);
            linearLayout.addView(textView, euh.k(12.0f, 16.0f, 12.0f, 0.0f, -1, -2));
            TextView textView2 = new TextView(parentActivity);
            textView2.setText(nftitem.description);
            ane.X(textView2, i4, resourceProvider);
            textView2.setTextSize(1, 14.0f);
            textView2.setGravity(17);
            textView2.setVisibility(TextUtils.isEmpty(nftitem.description) ? 8 : 0);
            linearLayout.addView(textView2, euh.k(12.0f, 4.0f, 12.0f, 0.0f, -1, -2));
            LinearLayout linearLayout2 = new LinearLayout(parentActivity);
            linearLayout2.setOrientation(0);
            linearLayout.addView(linearLayout2, euh.k(0.0f, 20.0f, 0.0f, 16.0f, -1, 54));
            int i6 = 0;
            while (i6 < 2) {
                LinearLayout linearLayout3 = new LinearLayout(parentActivity);
                linearLayout3.setOrientation(1);
                linearLayout3.setGravity(i5);
                int M = nm.M(16.0f);
                int i7 = yle.X5;
                int u02 = yle.u0(i7, resourceProvider);
                int i8 = yle.c6;
                int u03 = yle.u0(i8, resourceProvider);
                qw9 h0 = yle.h0(M, M, M, M, u02, u03, u03);
                wme M2 = ane.M(i7);
                wme M3 = ane.M(i8);
                linearLayout3.setBackground(h0);
                ane.j(linearLayout3, h0, M2, M3, resourceProvider);
                linearLayout3.setClickable(true);
                linearLayout3.setFocusable(true);
                String M0 = fj6.M0(i6 == 0 ? 2131742306 : 2131742410, str);
                linearLayout3.setContentDescription(M0);
                ImageView imageView = new ImageView(parentActivity);
                imageView.setImageResource(i6 == 0 ? R.drawable.wallet_transfer : R.drawable.wallet_sell);
                imageView.setImportantForAccessibility(2);
                int i9 = yle.A6;
                ane.s(imageView, i9, resourceProvider, PorterDuff.Mode.SRC_IN);
                linearLayout3.addView(imageView, euh.o(24, 24));
                TextView textView3 = new TextView(parentActivity);
                textView3.setText(M0);
                float f2 = f;
                sh4.w(textView3, i9, resourceProvider, 1, f2);
                textView3.setGravity(17);
                linearLayout3.addView(textView3, euh.k(0.0f, 2.0f, 0.0f, 0.0f, -2, -2));
                linearLayout2.addView(linearLayout3, euh.m(1.0f, 0, -1, i6 == 0 ? 0 : 4, i6 == 0 ? 4 : 0, 0));
                i6++;
                f = f2;
                i5 = 17;
                str = null;
            }
            ArrayList<xld> arrayList = nftitem.attributes;
            if (arrayList != null && !arrayList.isEmpty()) {
                jhe jheVar = new jhe(parentActivity, resourceProvider);
                int M4 = nm.M(10.0f);
                int i10 = yle.X5;
                ShapeDrawable Z = yle.Z(M4, yle.u0(i10, resourceProvider));
                wme M5 = ane.M(i10);
                jheVar.setBackground(Z);
                ane.j(jheVar, Z, M5, null, resourceProvider);
                ArrayList<xld> arrayList2 = nftitem.attributes;
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    xld xldVar = arrayList2.get(i11);
                    i11++;
                    xld xldVar2 = xldVar;
                    jheVar.g(xldVar2.trait_type, xldVar2.value, null, null);
                }
                linearLayout.addView(jheVar, euh.k(0.0f, 0.0f, 0.0f, 14.0f, -1, -2));
            }
            w61 w61Var = new w61(resourceProvider, parentActivity, true);
            w61Var.setRoundRadius(24);
            w61Var.setText(fj6.M0(2131742470, null));
            linearLayout.addView(w61Var, euh.o(-1, 48));
            tqfVar.Q = scrollView;
            tqfVar.U0 = false;
            linearLayout2.getChildAt(0).setOnClickListener(new hge(tqfVar, nftitem, (byte) 20));
            linearLayout2.getChildAt(1).setOnClickListener(new tve(parentActivity, (byte) 5));
            w61Var.setOnClickListener(new tve(tqfVar, (byte) 6));
            tqfVar.show();
            tqfVar.E(u0);
            nm.t3(tqfVar, u0, false, null);
        }
    }

    public final void a1() {
        if (getParentActivity() == null || this.Y0 != null || this.X0 == null) {
            return;
        }
        if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
            getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 44);
        } else {
            this.Y0 = t99.k(this, this.X0, new tb((byte) 14), new iqf(this, (byte) 3), new eqf(this, (byte) 14));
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
            this.v0.setInterpolator(i63.h);
            this.v0.addUpdateListener(new hqf(this, (byte) 0));
            this.v0.addListener(new t7(this, f, (byte) 8));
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
        int round = Math.round(nm.M(46.0f) * f);
        if (this.x0 != round) {
            this.x0 = round;
            s1(0);
            s1(1);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        auf aufVar = this.s0;
        return (aufVar == null || !aufVar.t0) && super.canBeginSlide();
    }

    @Override // i8f, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ValueAnimator valueAnimator = this.v0;
        if (valueAnimator != null) {
            this.v0 = null;
            valueAnimator.cancel();
        }
        i1();
        rrf rrfVar = this.B0;
        if (rrfVar != null) {
            rrfVar.b(null);
        }
        this.f = null;
        this.W = null;
        this.V = null;
        this.w0 = null;
        this.A0 = null;
        l8f[] l8fVarArr = this.C0;
        final byte b = 0;
        l8fVarArr[0] = null;
        byte b2 = 1;
        l8fVarArr[1] = null;
        ka5 ka5Var = this.P0;
        boolean z = (ka5Var == null || ka5Var.a.isEmpty()) ? false : true;
        this.o0 = z;
        if (!z) {
            this.n0 = 0;
        } else if (this.Q0) {
            this.n0 = 1;
        }
        auf aufVar = this.s0;
        if (aufVar != null) {
            aufVar.p();
        }
        this.s0 = null;
        View createView = super.createView(context);
        srf srfVar = new srf(this, context);
        srfVar.addView(createView, euh.c(-1.0f, -1));
        this.fragmentView = srfVar;
        ane.h(yle.U6, getResourceProvider(), srfVar);
        this.simpleActionBar.setClipChildren(false);
        this.simpleActionBar.setClipToPadding(false);
        mva E = this.simpleActionBar.E();
        final byte b3 = 2;
        nva a = E.a(2, R.drawable.scan_qr);
        this.X0 = a;
        a.setOnClickListener(new View.OnClickListener(this) { // from class: bqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                wrf wrfVar = this.b;
                switch (b4) {
                    case 0:
                        wrfVar.a1();
                        break;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        break;
                    case 2:
                        wrfVar.K0();
                        break;
                    case 3:
                        wrfVar.L0();
                        break;
                    default:
                        wrfVar.M0();
                        break;
                }
            }
        });
        nva a2 = E.a(1, R.drawable.ic_ab_other);
        a2.setOnClickListener(new l35(this, context, a2, (byte) 26));
        sqf sqfVar = new sqf(this, context, b2);
        this.V = sqfVar;
        sqfVar.setClipToPadding(false);
        this.V.setClipChildren(false);
        this.V.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(4.0f));
        grf grfVar = new grf(this, context);
        this.W = grfVar;
        grfVar.setDefaultRadiusDp(22);
        this.W.setOnAnimatedHeightChangedListener(new eqf(this, (byte) 17));
        TextView textView = new TextView(context);
        this.Y = textView;
        textView.setText(fj6.M0(2131742273, null));
        this.X = t0(this.Y, new eqf(this, (byte) 19));
        TextView textView2 = new TextView(context);
        this.a0 = textView2;
        this.Z = t0(textView2, new eqf(this, b));
        TextView textView3 = new TextView(context);
        this.c0 = textView3;
        this.b0 = t0(textView3, new eqf(this, b2));
        TextView textView4 = new TextView(context);
        this.e0 = textView4;
        this.d0 = t0(textView4, new eqf(this, b3));
        final byte b4 = 3;
        final byte b5 = 4;
        this.f0 = new yvf(context, getResourceProvider(), new eqf(this, b4), new eqf(this, b5));
        this.V.addView(this.W, euh.c(-2.0f, -1));
        od6 od6Var = new od6(context, null);
        this.i0 = od6Var;
        this.k0 = false;
        od6Var.setAlpha(0.0f);
        od6 od6Var2 = this.i0;
        int i = yle.t6;
        ane.X(od6Var2, i, this.resourceProvider);
        this.i0.setTextSize(1, 13.0f);
        this.i0.setGravity(17);
        this.i0.setText(j1(fj6.M0(2131742331, null), yle.Rc, this.resourceProvider, new rh1(context, (byte) 25)));
        this.i0.setVisibility(4);
        if (((FrameLayout) createView) != null) {
            ((FrameLayout) createView).addView(this.i0, euh.d(-1, -2.0f, 81, 12.0f, 0.0f, 12.0f, 24.0f));
        }
        hrf hrfVar = new hrf(this, context, b);
        this.j0 = hrfVar;
        hrfVar.setImportantForAccessibility(2);
        this.l0 = new FrameLayout(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.m0 = frameLayout;
        int i2 = yle.X5;
        int themedColor = getThemedColor(i2);
        int themedColor2 = getThemedColor(i2);
        int i3 = yle.c6;
        qw9 X = yle.X(themedColor, yle.s(themedColor2, getThemedColor(i3)), 16, 16);
        wme M = ane.M(i2);
        wme p = ane.p(i2, i3);
        ule resourceProvider = getResourceProvider();
        frameLayout.setBackground(X);
        ane.j(frameLayout, X, M, p, resourceProvider);
        this.l0.addView(this.m0, euh.d(-1, -2.0f, 55, 12.0f, 0.0f, 12.0f, 12.0f));
        ImageView imageView = new ImageView(context);
        float O = nm.O(10.0f);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{O, O, O, O, O, O, O, O}, null, null));
        shapeDrawable.setShaderFactory(new irf());
        imageView.setBackground(shapeDrawable);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.wallet_protect);
        this.m0.addView(imageView, euh.d(28, 28.0f, 19, 14.0f, 11.0f, 16.0f, 11.0f));
        TextView textView5 = new TextView(context);
        ane.X(textView5, yle.k7, this.resourceProvider);
        eu2.q(16.0f, 1, 2131742431, textView5, null);
        this.m0.addView(textView5, euh.d(-1, -2.0f, 19, 58.0f, 0.0f, 32.0f, 0.0f));
        final byte b6 = 1;
        this.m0.setOnClickListener(new View.OnClickListener(this) { // from class: bqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b6;
                wrf wrfVar = this.b;
                switch (b42) {
                    case 0:
                        wrfVar.a1();
                        break;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        break;
                    case 2:
                        wrfVar.K0();
                        break;
                    case 3:
                        wrfVar.L0();
                        break;
                    default:
                        wrfVar.M0();
                        break;
                }
            }
        });
        u0i.b(this.m0, 0.02f, 1.2f);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setClipChildren(false);
        this.y.setClipToPadding(false);
        this.simpleActionBar.addView(this.y, euh.d(-1, 56.0f, 3, 64.0f, 0.0f, 96.0f, 0.0f));
        View view = new View(context);
        this.H = view;
        this.y.addView(view, euh.e(1, 1, 19));
        this.J = false;
        this.K.setEmpty();
        this.M.reset();
        daa daaVar = new daa(this, context);
        this.I = daaVar;
        daaVar.setClipChildren(false);
        this.I.setClipToPadding(false);
        jrf jrfVar = new jrf(this, context);
        this.e = jrfVar;
        jrfVar.setDiamondOnCard(true);
        this.e.setCardOnClickListener(new View.OnClickListener(this) { // from class: bqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b3;
                wrf wrfVar = this.b;
                switch (b42) {
                    case 0:
                        wrfVar.a1();
                        break;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        break;
                    case 2:
                        wrfVar.K0();
                        break;
                    case 3:
                        wrfVar.L0();
                        break;
                    default:
                        wrfVar.M0();
                        break;
                }
            }
        });
        this.a.H2.b.add(this.x);
        hrf hrfVar2 = new hrf(this, context, (byte) 1);
        this.f = hrfVar2;
        hrfVar2.setImportantForAccessibility(2);
        krf krfVar = new krf(this, context);
        this.n = krfVar;
        krfVar.setClipChildren(false);
        this.n.setClipToPadding(false);
        this.n.addView(this.e, euh.c(-2.0f, -1));
        srfVar.addView(this.n, euh.c(-1.0f, -1));
        this.a.setClipChildren(false);
        this.a.setClipToPadding(false);
        this.D0 = this.e.getBalanceLayout();
        this.E0 = this.e.getBalanceView();
        this.F0 = this.e.getUsdBalanceView();
        this.e.setCardHolder(faf.r(getUserConfig().f()).toUpperCase());
        this.L0 = 0.0f;
        mme mmeVar = new mme((byte) 23, context, this);
        this.K0 = mmeVar;
        mmeVar.setOrientation(0);
        this.K0.setPadding(nm.M(16.0f), 0, nm.M(16.0f), nm.M(12.0f));
        w61 w61Var = new w61(this.resourceProvider, context, true);
        w61Var.setRoundRadius(24);
        this.M0 = w61Var;
        w61Var.setText(fj6.M0(2131742613, null));
        this.K0.addView(this.M0, euh.m(1.0f, 0, 48, 0, 4, 0));
        this.M0.setOnClickListener(new View.OnClickListener(this) { // from class: bqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b4;
                wrf wrfVar = this.b;
                switch (b42) {
                    case 0:
                        wrfVar.a1();
                        break;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        break;
                    case 2:
                        wrfVar.K0();
                        break;
                    case 3:
                        wrfVar.L0();
                        break;
                    default:
                        wrfVar.M0();
                        break;
                }
            }
        });
        w61 w61Var2 = new w61(this.resourceProvider, context, true);
        w61Var2.setRoundRadius(24);
        this.N0 = w61Var2;
        w61Var2.setText(fj6.M0(2131742409, null));
        this.N0.setEnabled(c.F(this.currentAccount).e());
        this.N0.setOnClickListener(new View.OnClickListener(this) { // from class: bqf
            public final /* synthetic */ wrf b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b42 = b5;
                wrf wrfVar = this.b;
                switch (b42) {
                    case 0:
                        wrfVar.a1();
                        break;
                    case 1:
                        wrfVar.presentFragment(new i6f(6, null));
                        break;
                    case 2:
                        wrfVar.K0();
                        break;
                    case 3:
                        wrfVar.L0();
                        break;
                    default:
                        wrfVar.M0();
                        break;
                }
            }
        });
        this.K0.addView(this.N0, euh.m(1.0f, 0, 48, 4, 0, 0));
        o1(this.e.getStickerStyle());
        this.O0 = c.F(this.currentAccount).J();
        this.a.setDescendantFocusability(131072);
        byte b7 = 15;
        auf aufVar2 = new auf(this, this.e, new uk9(this, srfVar, b7), null);
        this.s0 = aufVar2;
        srfVar.addView(aufVar2, euh.c(-1.0f, -1));
        this.t0 = "";
        this.w0 = new sqf(this, context, b);
        os1 os1Var = new os1(this, context, this.resourceProvider, (byte) 11);
        this.A0 = os1Var;
        os1Var.setAllowDisallowInterceptTouch(false);
        this.A0.setAdapter(new ap0((byte) 12, context, this));
        this.glassEngine.c(this.A0);
        pjf l = this.A0.l(-2, true);
        this.p0 = l;
        l.i(i, yle.A6, i, i3, i2);
        di0 baseSimpleGlass = getBaseSimpleGlass();
        nn0 m = awg.m(this.resourceProvider);
        pjf pjfVar = this.p0;
        in0 c = baseSimpleGlass.c.c(pjfVar, null, false);
        c.q(m);
        c.s(nm.M(20.0f));
        pjfVar.setBlurredBackground(c);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.q0 = frameLayout3;
        frameLayout3.setTranslationZ(nm.M(20.0f));
        this.q0.setClipChildren(false);
        this.q0.setClipToPadding(false);
        quf qufVar = new quf(context, this.p0, this.resourceProvider, new iqf(this, b), new iqf(this, (byte) 1), new iqf(this, b3));
        this.r0 = qufVar;
        qufVar.setClipChildren(false);
        quf qufVar2 = this.r0;
        in0 c2 = baseSimpleGlass.c.c(qufVar2, null, false);
        c2.q(m);
        c2.s(nm.M(20.0f));
        qufVar2.y = c2;
        qufVar2.invalidate();
        this.q0.addView(this.r0, euh.d(-1, 40.0f, 48, 16.0f, 0.0f, 16.0f, 0.0f));
        this.A0.setPosition(this.n0);
        u1();
        this.w0.addView(this.A0);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        FrameLayout frameLayout4 = this.q0;
        auf aufVar3 = this.s0;
        viewGroup.addView(frameLayout4, aufVar3 != null ? viewGroup.indexOfChild(aufVar3) : viewGroup.getChildCount(), euh.e(-1, 40, 48));
        b1(this.o0);
        ka5 ka5Var2 = this.P0;
        if (ka5Var2 != null) {
            this.s0.a0(ka5Var2);
        }
        this.a.l(new aua(this, (byte) 22));
        f8f f8fVar = this.a.j3;
        f8fVar.r = false;
        f8fVar.O(false);
        rrf rrfVar2 = new rrf(this);
        this.B0 = rrfVar2;
        rrfVar2.b(this.a);
        k1();
        this.O0.i();
        this.simpleActionBar.post(new eqf(this, b7));
        this.a.post(new eqf(this, (byte) 16));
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

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xa xaVar;
        f8f f8fVar;
        if (i2 == this.currentAccount) {
            if (i == ex7.i4 && this.E0 != null) {
                k1();
                Iterator it = this.b1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                return;
            }
            if (i == ex7.E3) {
                x1();
                return;
            }
            if (i == ex7.k4) {
                v1();
                return;
            }
            byte b = 0;
            if (i == ex7.s0) {
                if (objArr.length > 0) {
                    Object obj = objArr[0];
                    if (obj instanceof j6d) {
                        this.d1 = true;
                        this.e1 = ((j6d) obj).has_password;
                        xa xaVar2 = this.a;
                        if (xaVar2 == null || (f8fVar = xaVar2.j3) == null) {
                            return;
                        }
                        f8fVar.O(true);
                        return;
                    }
                }
                getConnectionsManager().sendRequestTyped(new rnd(), new lc(b), new h9b(this, (byte) 15));
                return;
            }
            if (i != ex7.j4 || objArr.length <= 0) {
                return;
            }
            Object obj2 = objArr[0];
            b bVar = this.O0;
            if (obj2 != bVar || (xaVar = this.a) == null || xaVar.j3 == null) {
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
        TL_wallet.walletStakingInfo d = bb5.e(this.currentAccount).d();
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
            quf qufVar = this.r0;
            if (qufVar != null) {
                qufVar.a();
            }
            if (this.U0 <= 0.0f && C0()) {
                int top = this.a.i3.m(this.h).getTop() - this.a.getPaddingTop();
                this.a.I0();
                if (top < 0) {
                    this.a.C0(0, top, i63.h);
                    return;
                }
                return;
            }
            this.a.I0();
            q0(true);
            eqf eqfVar = this.W0;
            nm.r(eqfVar);
            if (j > 0) {
                nm.i3(eqfVar, j + 260);
            }
        }
    }

    public final void g1(h16 h16Var, View view) {
        pva simpleMenuOverlay = getSimpleMenuOverlay();
        if (simpleMenuOverlay == null) {
            h16Var.c0();
            return;
        }
        simpleMenuOverlay.setOutlineProvider(null);
        simpleMenuOverlay.setTranslationZ(nm.M(20.0f));
        tva tvaVar = this.g1;
        if (tvaVar == null || tvaVar.H != simpleMenuOverlay) {
            tvaVar = new tva(simpleMenuOverlay, getBaseSimpleGlass(), getResourceProvider(), new wh0(this, (byte) 7));
            float O = nm.O(3.33f);
            float M = nm.M(4.0f);
            float M2 = nm.M(11.0f);
            tvaVar.J = O;
            tvaVar.K = M;
            tvaVar.L = M2;
            this.g1 = tvaVar;
        }
        pva pvaVar = tvaVar.H;
        if (!pvaVar.L) {
            if (pvaVar.g(tvaVar)) {
                pvaVar.a(false);
            }
            tvaVar.M = view;
            if (!tvaVar.f) {
                tvaVar.e = view;
            }
            ViewGroup viewGroup = h16Var.H;
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(view.getRootView().getWidth(), TLObject.FLAG_31), 0);
            int M3 = nm.M(6.0f) + viewGroup.getMeasuredHeight();
            pvaVar.c(((View) pvaVar.getParent()).getHeight());
            pvaVar.b(view);
            float f = pvaVar.r0;
            float[] fArr = pvaVar.t0;
            float height = f - (fArr[1] + view.getHeight());
            tvaVar.N = height < ((float) M3) && fArr[1] - ((float) pvaVar.q0) > height;
            h16Var.G0 = pvaVar;
            h16Var.H0 = tvaVar;
            h16Var.c0();
        }
        View view2 = this.fragmentView;
        if (view2 instanceof srf) {
            srf srfVar = (srf) view2;
            srfVar.Q();
            srfVar.c0 = h16Var;
            srfVar.d0 = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // i8f
    public final void h0(ArrayList arrayList, f8f f8fVar) {
        c F = c.F(this.currentAccount);
        x1();
        arrayList.add(v6f.m(this.V));
        this.h = arrayList.size();
        hrf hrfVar = this.f;
        v6f v6fVar = new v6f(-4);
        v6fVar.c = hrfVar;
        v6fVar.A = -1;
        v6fVar.e = true;
        arrayList.add(v6fVar);
        arrayList.add(v6f.m(this.K0));
        boolean z = this.f0 != null && e1();
        this.g0 = z;
        if (z) {
            bb5 e = bb5.e(this.currentAccount);
            this.f0.a(e.d(), F.C(), e.j());
            arrayList.add(v6f.m(this.f0));
        }
        boolean d1 = d1();
        this.z0 = d1;
        if (d1) {
            String M0 = fj6.M0(2131742406, null);
            String M02 = fj6.M0(2131742405, null);
            int i = nrf.b;
            v6f M = v6f.M(nrf.class);
            M.k = R.drawable.wallet_learn_instant;
            M.m = M0;
            M.n = M02;
            arrayList.add(M);
            String M03 = fj6.M0(2131742475, null);
            String M04 = fj6.M0(2131742474, null);
            v6f M2 = v6f.M(nrf.class);
            M2.k = R.drawable.wallet_learn_fees;
            M2.m = M03;
            M2.n = M04;
            arrayList.add(M2);
            String M05 = fj6.M0(2131742591, null);
            String M06 = fj6.M0(2131742590, null);
            v6f M3 = v6f.M(nrf.class);
            M3.k = R.drawable.wallet_learn_verified;
            M3.m = M05;
            M3.n = M06;
            arrayList.add(M3);
            arrayList.add(v6f.m(this.j0));
        } else if (this.w0 != null) {
            if (this.d1 && !this.e1 && F.C() > 500000000) {
                arrayList.add(v6f.k(this.l0));
            }
            arrayList.add(v6f.r(this.w0, true));
        }
        od6 od6Var = this.i0;
        if (od6Var != null) {
            this.k0 = false;
            od6Var.animate().cancel();
            this.i0.setAlpha(0.0f);
            this.i0.setVisibility(4);
        }
    }

    public final void h1() {
        this.Q0 = false;
        quf qufVar = this.r0;
        if (qufVar != null) {
            qufVar.b(false);
        }
        this.n0 = 0;
        os1 os1Var = this.A0;
        if (os1Var != null) {
            os1Var.setPosition(0);
        }
    }

    @Override // i8f
    public final CharSequence i0() {
        return fj6.M0(2131742328, null);
    }

    public final void i1() {
        this.s = false;
        xa xaVar = this.a;
        if (xaVar != null) {
            xaVar.H2.b.remove(this.x);
            this.a.removeCallbacks(this.w);
        }
        jrf jrfVar = this.e;
        if (jrfVar != null) {
            jrfVar.setAdditionalTilt(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // i8f
    public final void j0(v6f v6fVar, View view) {
        ka5 ka5Var;
        Object obj = v6fVar.H;
        if (obj instanceof TL_wallet.nftItem) {
            W0((TL_wallet.nftItem) obj);
            return;
        }
        if (v6fVar.d == -10001 && (ka5Var = this.P0) != null) {
            ka5Var.f();
        } else if (obj instanceof TL_wallet.walletTransaction) {
            V0(getParentActivity(), this.currentAccount, (TL_wallet.walletTransaction) v6fVar.H, null, null, null, null, getResourceProvider());
        }
    }

    @Override // i8f
    public final boolean k0(v6f v6fVar, View view) {
        TL_wallet.nftItem nftitem;
        final String l;
        auf aufVar;
        final byte b = 1;
        if ((view instanceof otf) && (aufVar = this.s0) != null) {
            aufVar.T((otf) view);
            return true;
        }
        final byte b2 = 0;
        if (view instanceof kn2) {
            Object obj = v6fVar.H;
            if ((obj instanceof TL_wallet.nftItem) && (l = yaf.l(this.currentAccount, (nftitem = (TL_wallet.nftItem) obj))) != null) {
                final String q = zt6.q(mk7.w1(this.currentAccount).S2, "/", l, new StringBuilder("https://"));
                h16 K = h16.K(this, view);
                K.b(R.drawable.msg_mention, fj6.M0(2131750432, null), new Runnable(this) { // from class: oqf
                    public final /* synthetic */ wrf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        String str = l;
                        wrf wrfVar = this.b;
                        switch (b3) {
                            case 0:
                                wrfVar.R0(str);
                                break;
                            case 1:
                                nm.g(str);
                                v41.b0(wrfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = wrfVar.getParentActivity();
                                ule resourceProvider = wrfVar.getResourceProvider();
                                String str2 = l;
                                wrfVar.showDialog(new noa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.msg_link, fj6.M0(2131751685, null), new Runnable(this) { // from class: oqf
                    public final /* synthetic */ wrf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        String str = q;
                        wrf wrfVar = this.b;
                        switch (b3) {
                            case 0:
                                wrfVar.R0(str);
                                break;
                            case 1:
                                nm.g(str);
                                v41.b0(wrfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = wrfVar.getParentActivity();
                                ule resourceProvider = wrfVar.getResourceProvider();
                                String str2 = q;
                                wrfVar.showDialog(new noa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                final byte b3 = 2;
                K.b(R.drawable.msg_share, fj6.M0(2131744982, null), new Runnable(this) { // from class: oqf
                    public final /* synthetic */ wrf b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        String str = q;
                        wrf wrfVar = this.b;
                        switch (b32) {
                            case 0:
                                wrfVar.R0(str);
                                break;
                            case 1:
                                nm.g(str);
                                v41.b0(wrfVar).k(false).j();
                                break;
                            default:
                                Activity parentActivity = wrfVar.getParentActivity();
                                ule resourceProvider = wrfVar.getResourceProvider();
                                String str2 = q;
                                wrfVar.showDialog(new noa(parentActivity, null, str2, false, str2, false, resourceProvider));
                                break;
                        }
                    }
                }, false);
                K.b(R.drawable.menu_transfer, fj6.M0(2131742306, null), new lkf(this, nftitem, (byte) 16), false);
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
        bb5.e(this.currentAccount).k(false);
        v1();
        ka5 ka5Var = this.P0;
        if (ka5Var != null && !ka5Var.h && !ka5Var.i && ka5Var.m == null) {
            ka5Var.f();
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
        jrf jrfVar = this.e;
        daa daaVar = this.I;
        Matrix matrix = this.L;
        if (jrfVar.g(daaVar, matrix)) {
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
            daa daaVar2 = this.I;
            int[] iArr = this.S;
            daaVar2.getLocationInWindow(iArr);
            View view = this.H;
            int[] iArr2 = this.R;
            view.getLocationInWindow(iArr2);
            this.e.i(this.I0, this.y.getWidth() / 0.7826087f);
            float f3 = iArr2[0] - iArr[0];
            float f4 = oq1.f(height, 0.7826087f, 0.5f, iArr2[1] - iArr[1]);
            for (int i4 = 0; i4 < 4; i4++) {
                int i5 = i4 << 1;
                float V1 = nm.V1(fArr2[i5], (fArr[i5] * 0.7826087f) + f3, this.I0);
                float[] fArr3 = this.Q;
                fArr3[i5] = V1;
                int i6 = i5 + 1;
                fArr3[i6] = nm.V1(fArr2[i6], (fArr[i6] * 0.7826087f) + f4, this.I0);
            }
            Matrix matrix2 = this.N;
            boolean polyToPoly = matrix2.setPolyToPoly(this.O, 0, this.Q, 0, 4);
            Matrix matrix3 = this.M;
            if (polyToPoly && !matrix3.equals(matrix2)) {
                matrix3.set(matrix2);
                this.I.invalidate();
            }
            jrf jrfVar2 = this.e;
            Matrix matrix4 = jrfVar2.c;
            Matrix matrix5 = jrfVar2.e;
            Matrix matrix6 = jrfVar2.d;
            if (matrix.invert(matrix6)) {
                matrix5.setConcat(matrix6, matrix3);
                if (!jrfVar2.n || !matrix4.equals(matrix5)) {
                    matrix4.set(matrix5);
                    jrfVar2.n = true;
                    jrfVar2.R.invalidate();
                }
            }
            float V12 = nm.V1(1.0f, 1.0952381f, this.I0);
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
        daa daaVar;
        ?? r16;
        LinearLayout linearLayout;
        float min;
        float f;
        if (this.a == null || this.e == null || this.D0 == null || this.H == null || (daaVar = this.I) == null || this.simpleActionBar == null) {
            return;
        }
        daaVar.bringToFront();
        View m = this.a.i3.m(this.h);
        float i = m == null ? this.a.i3.K0() > this.h ? 1.0f : 0.0f : Utilities.i((r2.getPaddingTop() - m.getTop()) / m.getHeight(), 1.0f, 0.0f);
        this.J0 = i;
        float f2 = this.U0;
        boolean z = f2 > 0.0f || this.T0 > 0.0f;
        if (z) {
            i = f2 > 0.0f ? 0.0f : (1.0f - this.T0) * i;
        }
        float M = nm.M(z ? 15.0f : 20.0f);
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
        float max = m != null ? Math.max(0.0f, (m.getHeight() / 2.0f) + nm.M(24.0f)) * this.I0 : 0.0f;
        float V1 = nm.V1(1.0f, 0.8f, this.I0);
        this.e.setPivotX(r11.getWidth() * 0.5f);
        this.e.setPivotY(0.0f);
        this.e.setScaleX(V1);
        this.e.setScaleY(V1);
        this.e.setAlpha(1.0f - Utilities.l(nm.B1(i, 0.75f, 1.0f)));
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
            float M2 = (nm.M(4.0f) + (this.simpleActionBar.getHeight() + (iArr2[r16] - iArr[r16]))) - ((1.0f - f3) * (z2 ? 0.0f : this.e.getHeight() * 0.35f));
            if (z2) {
                M2 = zt6.d(0.9f - f4, this.e.getHeight(), 2.0f, M2);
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
                    nm.r(this.W0);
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
                width = nm.V1(width, width2, l);
                M2 = nm.V1(M2, y, l);
                f4 = nm.V1(f4, 1.0f, l);
                f3 = nm.V1(f3, 1.0f, l);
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
            nm.F2(this.D0);
            this.J = z3;
            if (z3) {
                this.I.addView(this.D0, new FrameLayout.LayoutParams(rect.width(), rect.height(), 51));
                this.D0.layout(0, 0, rect.width(), rect.height());
                l1();
            } else {
                jrf jrfVar = this.e;
                jrfVar.i(0.0f, 0.0f);
                LinearLayout linearLayout2 = jrfVar.Q;
                nm.F2(linearLayout2);
                linearLayout2.setScaleX(1.0f);
                linearLayout2.setScaleY(1.0f);
                linearLayout2.setRotationX(0.0f);
                linearLayout2.setRotationY(0.0f);
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                fsf fsfVar = jrfVar.S;
                fsfVar.setScaleX(1.0f);
                fsfVar.setScaleY(1.0f);
                jrfVar.I.addView(linearLayout2, jrfVar.U);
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
            this.simpleActionBar.getTitleTextView().setTranslationY((1.0f - f5) * (-nm.M(8.0f)));
        }
    }

    public final void n1(float f) {
        int themedColor = getThemedColor(yle.A6);
        this.E0.setTextColor(nm.f2(f, -1, themedColor));
        vo voVar = this.F0;
        float[] fArr = this.e.f0;
        int i = -7868417;
        if (fArr != null) {
            i = so2.f(fArr[8], ptf.q(-7868417, 0, fArr), ptf.q(-7868417, 3, fArr));
        }
        voVar.setTextColor(nm.f2(f, i, so2.p(themedColor, ex7.Y1)));
        gsf gsfVar = this.G0;
        if (gsfVar != null) {
            gsfVar.y = nm.f2(f, -1, getThemedColor(yle.xi));
        }
        mrf mrfVar = this.H0;
        if (mrfVar != null) {
            float[] fArr2 = this.e.f0;
            int i2 = -9577217;
            if (fArr2 != null) {
                i2 = so2.f(fArr2[8], ptf.q(-9577217, 0, fArr2), ptf.q(-9577217, 3, fArr2));
            }
            mrfVar.a = so2.p(i2, Math.round((1.0f - f) * 255.0f));
        }
        this.E0.invalidate();
    }

    public final void o1(float[] fArr) {
        float f;
        float f2;
        if (this.M0 == null || this.N0 == null) {
            return;
        }
        float f3 = ptf.k(getThemedColor(yle.U6))[0];
        boolean z = f3 < 0.6f;
        int c = ptf.c(getThemedColor(yle.xi), fArr);
        if (z) {
            f2 = f3 + 0.25f;
            f = 1.0f;
        } else {
            f = f3 - 0.2f;
            f2 = 0.0f;
        }
        float[] k = ptf.k(c);
        float f4 = k[0];
        if (f4 < f2 || f4 > f) {
            c = (c & (-16777216)) | (ptf.m(Math.max(f2, Math.min(f, f4)), k[1], k[2]) & 16777215);
        }
        if (c != this.Z0) {
            this.Z0 = c;
            int themedColor = so2.h(c) <= 0.550000011920929d ? getThemedColor(yle.Bi) : -16777216;
            w61[] w61VarArr = {this.M0, this.N0};
            for (int i = 0; i < 2; i++) {
                w61 w61Var = w61VarArr[i];
                w61Var.setColor(c);
                w61Var.setTextColor(themedColor);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        t99 t99Var = this.Y0;
        if (t99Var != null) {
            if (z) {
                t99Var.e();
            }
            return false;
        }
        quf qufVar = this.r0;
        if (qufVar == null || !qufVar.H) {
            return super.onBackPressed(z);
        }
        if (z) {
            qufVar.b(false);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBeginSlide() {
        rrf rrfVar = this.B0;
        if (rrfVar != null) {
            rrfVar.c();
        }
        xa xaVar = this.a;
        if (xaVar != null) {
            xaVar.I0();
        }
        l8f z0 = z0();
        if (z0 != null) {
            z0.I0();
        }
        super.onBeginSlide();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        Context context = a.b;
        byte b = 0;
        if (yrf.k0.compareAndSet(false, true)) {
            yrf.l0.postRunnable(new rh1(context, (byte) 27));
        }
        getNotificationCenter().b(this, ex7.i4);
        getNotificationCenter().b(this, ex7.E3);
        getNotificationCenter().b(this, ex7.j4);
        getNotificationCenter().b(this, ex7.k4);
        getNotificationCenter().b(this, ex7.s0);
        c F = c.F(this.currentAccount);
        ka5 D = F.D();
        this.P0 = D;
        eqf eqfVar = this.R0;
        ArrayList arrayList = D.d;
        if (!arrayList.contains(eqfVar)) {
            arrayList.add(eqfVar);
        }
        l23 l23Var = this.f1;
        if (l23Var != null) {
            l23Var.run();
        }
        int i = F.G;
        F.G = i + 1;
        HashSet hashSet = F.H;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(Integer.valueOf(i));
        if (isEmpty) {
            F.g0();
        }
        this.f1 = new l23((Object) F, i, (byte) 13);
        getConnectionsManager().sendRequestTyped(new rnd(), new lc(b), new h9b(this, (byte) 15));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        t99 t99Var = this.Y0;
        if (t99Var != null) {
            t99Var.g();
            nm.F2(this.Y0);
            this.Y0 = null;
        }
        nm.r(this.W0);
        ValueAnimator valueAnimator = this.V0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        auf aufVar = this.s0;
        if (aufVar != null) {
            aufVar.p();
        }
        jrf jrfVar = this.e;
        if (jrfVar != null) {
            jrfVar.setOnFrontContentPresented(null);
        }
        ValueAnimator valueAnimator2 = this.v0;
        if (valueAnimator2 != null) {
            this.v0 = null;
            valueAnimator2.cancel();
        }
        ka5 ka5Var = this.P0;
        if (ka5Var != null) {
            ka5Var.d.remove(this.R0);
        }
        i1();
        rrf rrfVar = this.B0;
        if (rrfVar != null) {
            rrfVar.b(null);
        }
        getNotificationCenter().n(this, ex7.i4);
        getNotificationCenter().n(this, ex7.E3);
        getNotificationCenter().n(this, ex7.j4);
        getNotificationCenter().n(this, ex7.k4);
        getNotificationCenter().n(this, ex7.s0);
        nm.r(this.h0);
        nm.F2(this.I);
        b bVar = this.O0;
        if (bVar != null) {
            bVar.a();
        }
        super.onFragmentDestroy();
        l23 l23Var = this.f1;
        if (l23Var != null) {
            l23Var.run();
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
        od6 od6Var = this.i0;
        if (od6Var != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) od6Var.getLayoutParams();
            layoutParams.bottomMargin = nm.M(24.0f) + i4;
            this.i0.setLayoutParams(layoutParams);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        t99 t99Var = this.Y0;
        if (t99Var != null) {
            t99Var.g();
            nm.F2(this.Y0);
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
        alertDialog$Builder.a.X = nm.X2(fj6.M0(2131746034, null));
        alertDialog$Builder.j(fj6.M0(2131746832, null), new fqf(this));
        alertDialog$Builder.g(fj6.M0(2131751695, null), null);
        int i2 = yle.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, yle.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null) {
            gvaVar.post(new eqf(this, (byte) 15));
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
            jrf jrfVar = this.e;
            if (jrfVar != null && this.M0 != null && this.N0 != null) {
                o1(jrfVar.getStickerStyle());
            }
            od6 od6Var = this.i0;
            if (od6Var != null) {
                od6Var.invalidate();
            }
            TextView textView = this.a0;
            if (textView != null) {
                textView.invalidate();
            }
            TextView textView2 = this.c0;
            if (textView2 != null) {
                textView2.invalidate();
            }
            grf grfVar = this.W;
            if (grfVar != null) {
                grfVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        gva gvaVar = this.simpleActionBar;
        if (gvaVar != null && gvaVar.getParent() == view) {
            FrameLayout frameLayout = (FrameLayout) view;
            View view2 = new View(view.getContext());
            this.S0 = view2;
            view2.setOutlineProvider(null);
            this.S0.setTranslationZ(nm.M(20.0f));
            int indexOfChild = frameLayout.indexOfChild(this.simpleActionBar);
            FrameLayout frameLayout2 = this.q0;
            if (frameLayout2 != null && frameLayout2.getParent() == frameLayout) {
                indexOfChild = Math.min(indexOfChild, frameLayout.indexOfChild(this.q0));
            }
            frameLayout.addView(this.S0, indexOfChild, euh.e(-1, 0, 48));
            this.S0.setBackground(getBaseSimpleGlass().b(this.S0));
            this.simpleActionBar.setBackground(null);
        }
        gva gvaVar2 = this.simpleActionBar;
        if (gvaVar2 != null) {
            gvaVar2.setOutlineProvider(null);
            this.simpleActionBar.setTranslationZ(nm.M(20.0f));
        }
        getBaseSimpleGlass().p = new cd0(this, (byte) 13);
    }

    public final void p1() {
        xa xaVar = this.a;
        if (xaVar == null || this.e == null) {
            return;
        }
        float b = xaVar.H2.b(1);
        this.e.setAdditionalTilt(Math.max(0.0f, (this.I0 * 10.0f) + ((((float) Math.sqrt(Utilities.l(this.I0))) * 90.0f) - 10.0f)) + Math.min(10.0f, this.a.H2.b(3) * 40.0f) + (-Math.min(10.0f, b * 40.0f)));
        this.e.setUseGyroscope(1.0f - ((float) Math.pow(this.I0, 0.33000001311302185d)));
    }

    public final void q0(boolean z) {
        nm.r(this.W0);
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
        this.V0.setInterpolator(z ? new i63(0.05d, 0.7d, 0.1d, 1.0d) : new i63(0.4d, 0.0d, 0.2d, 1.0d));
        this.V0.addUpdateListener(new hqf(this, (byte) 1));
        this.V0.addListener(new fkf(this, (byte) 9));
        this.V0.start();
    }

    public final void q1(boolean z) {
        boolean d1 = d1();
        xa xaVar = this.a;
        l8f[] l8fVarArr = this.C0;
        if (xaVar != null && this.z0 != d1) {
            this.z0 = d1;
            xaVar.I0();
            for (l8f l8fVar : l8fVarArr) {
                if (l8fVar != null) {
                    l8fVar.I0();
                }
            }
            this.a.j3.O(false);
            this.a.i3.g1(0, 0);
            this.a.post(new eqf(this, (byte) 16));
        }
        if (d1) {
            return;
        }
        for (l8f l8fVar2 : l8fVarArr) {
            if (l8fVar2 != null) {
                r1(l8fVar2, z);
            }
        }
        sqf sqfVar = this.w0;
        if (sqfVar != null) {
            sqfVar.post(new eqf(this, (byte) 8));
            this.w0.post(new eqf(this, (byte) 9));
        }
    }

    public final void r0() {
        gva gvaVar;
        if (this.I == null || (gvaVar = this.simpleActionBar) == null || !(gvaVar.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.simpleActionBar.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        if (this.I.getParent() != this.simpleActionBar) {
            nm.F2(this.I);
            this.simpleActionBar.addView(this.I, euh.c(56.0f, -1));
        }
        this.I.bringToFront();
        this.I.post(new eqf(this, (byte) 16));
    }

    public final void s1(int i) {
        l8f l8fVar = this.C0[i];
        if (l8fVar != null) {
            xa xaVar = this.a;
            int paddingTop = (xaVar != null ? xaVar.getPaddingTop() : 0) + this.x0 + (i == 1 ? nm.M(4.0f) : 0);
            xa xaVar2 = this.a;
            int paddingBottom = (xaVar2 != null ? xaVar2.getPaddingBottom() : 0) + (i == 1 ? nm.M(12.0f) : 0);
            if (l8fVar.getPaddingTop() == paddingTop && l8fVar.getPaddingBottom() == paddingBottom) {
                return;
            }
            boolean canScrollVertically = l8fVar.canScrollVertically(-1);
            if (i == 1) {
                l8fVar.setPadding(nm.M(9.0f), paddingTop, nm.M(9.0f), paddingBottom);
            } else {
                l8fVar.setPadding(0, paddingTop, 0, paddingBottom);
            }
            if (canScrollVertically) {
                return;
            }
            l8fVar.i3.g1(0, 0);
        }
    }

    public final FrameLayout t0(TextView textView, Runnable runnable) {
        Context context = textView.getContext();
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(16.0f), nm.M(14.0f), nm.M(16.0f), nm.M(14.0f));
        int i = yle.c6;
        qw9 d0 = yle.d0(getThemedColor(i), 2, -1);
        wme M = ane.M(i);
        ule resourceProvider = getResourceProvider();
        frameLayout.setBackground(d0);
        ane.j(frameLayout, d0, null, M, resourceProvider);
        ane.X(textView, yle.A6, getResourceProvider());
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(19);
        frameLayout.addView(textView, euh.d(-1, -2.0f, 3, 0.0f, 0.0f, 42.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(R.drawable.attach_arrow_right);
        ane.s(imageView, yle.t6, getResourceProvider(), PorterDuff.Mode.SRC_IN);
        frameLayout.addView(imageView, euh.e(-2, -2, 21));
        frameLayout.setOnClickListener(new ko3(runnable, (byte) 13));
        textView.setDuplicateParentStateEnabled(true);
        u0i.b(textView, 0.02f, 1.2f);
        this.W.addView(frameLayout, euh.o(-1, -2));
        return frameLayout;
    }

    public final void t1() {
        sqf sqfVar;
        if (this.q0 != null) {
            boolean D0 = D0();
            if (this.y0 != D0 && (sqfVar = this.w0) != null) {
                this.y0 = D0;
                sqfVar.invalidate();
            }
            View view = B0() ? (View) this.w0.getParent() : null;
            boolean z = view != null && (this.u0 > 0.0f || this.v0 != null);
            this.q0.setVisibility(z ? 0 : 8);
            View view2 = (View) this.a.getParent();
            gva gvaVar = this.simpleActionBar;
            int height = gvaVar != null ? gvaVar.getHeight() : 0;
            if (z) {
                float y = this.a.getY() + view2.getY();
                float y2 = view.getY() + y + nm.M(2.0f);
                this.q0.setTranslationY(y2);
                float paddingTop = y + this.a.getPaddingTop() + nm.M(2.0f);
                float M = (nm.M(46.0f) + paddingTop) - Math.max(0.0f, y2 - paddingTop);
                float f = this.u0;
                height = Math.max(height, Math.round(((1.0f - f) * height) + (M * f)));
            }
            u0(this.V);
            u0(this.K0);
            u0(this.l0);
            View view3 = this.S0;
            if (view3 == null || view3.getLayoutParams().height == height) {
                return;
            }
            this.S0.getLayoutParams().height = height;
            this.S0.requestLayout();
        }
    }

    public final void u0(ViewGroup viewGroup) {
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

    public final void u1() {
        quf qufVar = this.r0;
        if (qufVar == null || this.A0 == null || qufVar.x == 0.0f) {
            return;
        }
        qufVar.x = 0.0f;
        qufVar.c.setVisibility(8);
        qufVar.invalidate();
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
        xa xaVar;
        f8f f8fVar;
        TL_wallet.walletStakingInfo d;
        yvf yvfVar;
        bb5 e = bb5.e(this.currentAccount);
        boolean e1 = e1();
        if (e1 && (yvfVar = this.f0) != null) {
            yvfVar.a(e.d(), c.F(this.currentAccount).C(), e.j());
        }
        if (c.F(this.currentAccount).R() && this.E0 != null && this.e != null) {
            bb5 e2 = bb5.e(this.currentAccount);
            TL_wallet.walletStakingInfo d2 = e2.d();
            long j = 0;
            long max = d2 == null ? 0L : Math.max(0L, d2.staked);
            long f = e2.f();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.c1 == null) {
                this.c1 = new SpannableString("G");
                jrf jrfVar = this.e;
                jrfVar.getClass();
                gsf gsfVar = new gsf(jrfVar);
                this.G0 = gsfVar;
                SpannableString spannableString = this.c1;
                spannableString.setSpan(gsfVar, 0, spannableString.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) this.c1);
            spannableStringBuilder.append((CharSequence) " ");
            spannableStringBuilder.append((CharSequence) isf.e(f));
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749175, null));
            mrf mrfVar = this.H0;
            if (mrfVar == null) {
                mrfVar = new mrf();
                mrfVar.a = -9577217;
                this.H0 = mrfVar;
            }
            spannableStringBuilder.setSpan(mrfVar, length, spannableStringBuilder.length(), 33);
            this.E0.setText(spannableStringBuilder);
            CharSequence s = c.F(this.currentAccount).s(f, false);
            boolean isEmpty = TextUtils.isEmpty(s);
            vo voVar = this.F0;
            if (isEmpty) {
                voVar.setText(T0(1));
            } else {
                voVar.setText(s);
            }
            n1(this.I0);
            jrf jrfVar2 = this.e;
            if (max > 0 && (d = e2.d()) != null && d.hasMonthlyProfit()) {
                j = Math.max(0L, d.monthly_profit);
            }
            jrfVar2.k(max, j);
        }
        x1();
        if (e1 == this.g0 || (xaVar = this.a) == null || (f8fVar = xaVar.j3) == null) {
            return;
        }
        f8fVar.O(true);
    }

    public final void w1() {
        bb5 e;
        TL_wallet.walletStakingInfo d;
        eqf eqfVar = this.h0;
        nm.r(eqfVar);
        if (this.e0 == null || (d = (e = bb5.e(this.currentAccount)).d()) == null || d.pending_ton <= 0) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((char) 65532);
        to2 to2Var = new to2(R.drawable.mini_gram_16, 0);
        to2Var.d = false;
        spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(d.pending_ton, false));
        spannableStringBuilder.setSpan(new bt4(yle.xi, getResourceProvider()), length, spannableStringBuilder.length(), 33);
        int o = e.o();
        this.e0.setText(o > 0 ? fj6.V(null, null, 2131742341, spannableStringBuilder, bb5.c(o)) : fj6.V(null, null, 2131742340, spannableStringBuilder));
        if (o > 0) {
            nm.i3(eqfVar, 1000L);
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
        grf grfVar = this.W;
        FrameLayout frameLayout = this.X;
        Boolean bool = F.i;
        grfVar.j(frameLayout, (bool == null || !bool.booleanValue() || TextUtils.isEmpty(F.j)) ? false : true, z2);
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
                oa5 oa5Var = (oa5) obj;
                if (!oa5Var.e) {
                    long j2 = oa5Var.c;
                    if (j2 >= 0) {
                        j += j2;
                    }
                }
            }
        }
        boolean z3 = j > 500000000;
        if (z3) {
            this.a0.setText(y0(2131742469, j));
        }
        this.W.j(this.Z, z3, z2);
        long j3 = h7b.v(this.currentAccount, true).m().amount;
        boolean z4 = j3 > 500000000;
        if (z4) {
            this.c0.setText(y0(2131742507, j3));
        }
        this.W.j(this.b0, z4, z2);
        TL_wallet.walletStakingInfo d = bb5.e(this.currentAccount).d();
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
        to2 to2Var = new to2(R.drawable.mini_gram_16, 0);
        to2Var.d = false;
        spannableStringBuilder.setSpan(to2Var, length, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) " ");
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) c.u(j, false));
        spannableStringBuilder.setSpan(new bt4(yle.xi, getResourceProvider()), length2, spannableStringBuilder.length(), 33);
        return fj6.V(null, null, i, spannableStringBuilder);
    }

    public final l8f z0() {
        if (B0()) {
            os1 os1Var = this.A0;
            View currentView = os1Var == null ? null : os1Var.getCurrentView();
            if (currentView instanceof l8f) {
                return (l8f) currentView;
            }
        }
        return null;
    }
}
