// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import j$.util.Objects;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class v4b extends wz0 implements qv7 {
    public static final /* synthetic */ int y3 = 0;
    public y6b A2;
    public db7 B2;
    public String C2;
    public TL_stars.TL_starGiftUnique D2;
    public boolean E2;
    public boolean F2;
    public boolean G2;
    public boolean H2;
    public boolean I2;
    public g4b J2;
    public boolean K2;
    public f3b L2;
    public gl9 M2;
    public final int[] N2;
    public final long O1;
    public wy0 O2;
    public final g3b P1;
    public int P2;
    public final c3b Q1;
    public String Q2;
    public final rn4 R1;
    public im9 R2;
    public final View S1;
    public ip2 S2;
    public g35 T1;
    public boolean T2;
    public g35 U1;
    public u2b U2;
    public final e3b V1;
    public Float V2;
    public final r4b W1;
    public w3b W2;
    public final d3b X1;
    public ValueAnimator X2;
    public final id6 Y1;
    public ip2 Y2;
    public final ptb Z1;
    public boolean Z2;
    public final id6 a2;
    public TL_wallet.nftItem a3;
    public final o61 b2;
    public v0d b3;
    public final o61 c2;
    public w0d c3;
    public boolean d2;
    public TL_wallet.walletTransaction d3;
    public w25 e2;
    public final LinearLayout e3;
    public final FrameLayout f2;
    public final TextView f3;
    public final id6 g2;
    public final TextView g3;
    public final FrameLayout h2;
    public View h3;
    public final View i2;
    public y29 i3;
    public final FrameLayout j2;
    public boolean j3;
    public t4b k2;
    public Boolean k3;
    public boolean l2;
    public boolean l3;
    public final d3b m2;
    public ArrayList m3;
    public final ec[] n2;
    public ArrayList n3;
    public final View o2;
    public ArrayList o3;
    public final LinearLayout p2;
    public boolean p3;
    public final yi2 q2;
    public TLRPC.PaymentForm q3;
    public final TextView r2;
    public final ip2[] r3;
    public final LinearLayout s2;
    public final d1b s3;
    public final yi2 t2;
    public int t3;
    public boolean u2;
    public Boolean u3;
    public final d3b v2;
    public boolean v3;
    public final TextView w2;
    public xm5 w3;
    public final d3b x2;
    public View x3;
    public boolean y2;
    public TL_stars.SavedStarGift z2;

    public v4b(Context context, int i, long j, cyb cybVar, View view) {
        super(context, null, false, false, cybVar);
        this.l2 = false;
        this.N2 = new int[2];
        this.P2 = -1;
        this.Q2 = "";
        this.W2 = new w3b(0, 0);
        this.Z2 = true;
        this.r3 = new ip2[1];
        this.s3 = new d1b(this, (byte) 16);
        this.v3 = true;
        this.a = i;
        this.O1 = j;
        this.q1 = Math.max(0.05f, bm.M(82.0f) / (bm.q.y + bm.m));
        this.w = true;
        this.b = new v86((byte) 26, context, this);
        g3b g3bVar = new g3b(this, context);
        this.P1 = g3bVar;
        c3b c3bVar = new c3b(this, context);
        this.Q1 = c3bVar;
        c3bVar.setAdapter(new ko0((byte) 7, context, this));
        z2();
        View view2 = new View(context);
        this.S1 = view2;
        int i2 = gyb.b5;
        izb.h(i2, cybVar, view2);
        FrameLayout.LayoutParams e = l3f.e(-1, 50, 80);
        int i3 = this.s0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(c3bVar, l3f.e(-1, -1, uv7.D1));
        I(i2);
        bm.E2(this.j1);
        g3bVar.addView(this.j1, l3f.e(-1, -1, uv7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.j1.setDefaultFocusHighlightEnabled(false);
        }
        d3b d3bVar = new d3b(this, context, (byte) 0);
        this.X1 = d3bVar;
        d3bVar.setOrientation(1);
        d3bVar.setPadding(bm.M(14.0f) + this.s0, bm.M(16.0f), bm.M(14.0f) + this.s0, bm.M(68.0f));
        g3bVar.addView(d3bVar, l3f.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.e3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.f3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        zu2.r(textView, 1, 40.0f);
        int i4 = gyb.xi;
        izb.X(textView, i4, cybVar);
        linearLayout.addView(textView, l3f.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.g3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        izb.X(textView2, gyb.t6, cybVar);
        linearLayout.addView(textView2, l3f.t(-1, 20, 1, 0, 3, 0, 0));
        d3bVar.addView(linearLayout, l3f.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        id6 id6Var = new id6(context, cybVar);
        this.Y1 = id6Var;
        int i5 = gyb.k5;
        izb.X(id6Var, i5, cybVar);
        id6Var.setTextSize(1, 12.0f);
        id6Var.setGravity(17);
        id6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        izb.G(id6Var, gyb.Rc, cybVar);
        id6Var.setDisablePaddingsOffsetY(true);
        d3bVar.addView(id6Var, l3f.t(-2, -2, 1, 4, -2, 4, 16));
        id6Var.setVisibility(8);
        ptb ptbVar = new ptb(context, cybVar);
        this.Z1 = ptbVar;
        d3bVar.addView(ptbVar, l3f.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        id6 id6Var2 = new id6(context, cybVar);
        this.a2 = id6Var2;
        izb.X(id6Var2, i5, cybVar);
        id6Var2.setTextSize(1, 12.0f);
        id6Var2.setGravity(17);
        id6Var2.setLineSpacing(bm.M(2.0f), 1.0f);
        izb.G(id6Var2, i4, cybVar);
        id6Var2.setDisablePaddingsOffsetY(true);
        id6Var2.setPadding(bm.M(5.0f), 0, bm.M(5.0f), 0);
        d3bVar.addView(id6Var2, l3f.t(-2, -2, 1, 4, 2, 4, 8));
        id6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.s2 = linearLayout2;
        linearLayout2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = gyb.c6;
        zv9 V = gyb.V(gyb.u0(i6, cybVar), 21, 21);
        ezb M = izb.M(i6);
        linearLayout2.setBackground(V);
        izb.j(linearLayout2, V, null, M, cybVar);
        yi2 yi2Var = new yi2(24, cybVar, context);
        this.t2 = yi2Var;
        int i7 = gyb.b7;
        int i8 = gyb.d7;
        int i9 = gyb.e7;
        yi2Var.b(i7, i8, i9);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(false, false);
        yi2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(yi2Var, l3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = gyb.d5;
        izb.X(textView3, i10, cybVar);
        zu2.p(14.0f, 1, 2131750340, textView3, null);
        linearLayout2.addView(textView3, l3f.t(-2, -2, 16, 9, 0, 0, 0));
        d3bVar.addView(linearLayout2, l3f.t(-2, -2, 1, 0, -4, 0, 4));
        v9f.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new b1b(this, (byte) 25));
        linearLayout2.setVisibility(8);
        d3b d3bVar2 = new d3b(this, context, (byte) 1);
        this.m2 = d3bVar2;
        d3bVar2.setOrientation(1);
        d3bVar2.setPadding(bm.M(4.0f) + this.s0, bm.M(24.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        g3bVar.addView(d3bVar2, l3f.e(-1, -1, 55));
        ec[] ecVarArr = {r7, r7, r7};
        this.n2 = ecVarArr;
        ec ecVar = new ec(cybVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, ki6.M0(2131749802, null), ki6.M0(2131749313, null));
        d3bVar2.addView(ecVarArr[0], l3f.o(-1, -2));
        ec ecVar2 = new ec(cybVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, ki6.M0(2131749796, null), ki6.M0(2131749311, null));
        d3bVar2.addView(ecVarArr[1], l3f.o(-1, -2));
        ec ecVar3 = new ec(cybVar, context, false);
        ecVar3.a(R.drawable.menu_wear, ki6.M0(2131749308, null), ki6.M0(2131749309, null));
        d3bVar2.addView(ecVarArr[2], l3f.o(-1, -2));
        View view3 = new View(context);
        this.o2 = view3;
        int i11 = gyb.X6;
        izb.h(i11, cybVar, view3);
        d3bVar2.addView(view3, l3f.n(1.0f / bm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.p2 = linearLayout3;
        linearLayout3.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        linearLayout3.setOrientation(0);
        zv9 V2 = gyb.V(gyb.u0(i6, cybVar), 6, 6);
        ezb M2 = izb.M(i6);
        linearLayout3.setBackground(V2);
        izb.j(linearLayout3, V2, null, M2, cybVar);
        yi2 yi2Var2 = new yi2(24, cybVar, context);
        this.q2 = yi2Var2;
        yi2Var2.b(i7, i8, i9);
        yi2Var2.setDrawUnchecked(true);
        yi2Var2.a(false, false);
        yi2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(yi2Var2, l3f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.r2 = textView4;
        izb.X(textView4, i10, cybVar);
        zu2.p(14.0f, 1, 2131750348, textView4, null);
        linearLayout3.addView(textView4, l3f.t(-2, -2, 16, 9, 0, 0, 0));
        d3bVar2.addView(linearLayout3, l3f.t(-2, -2, 1, 0, 0, 0, 4));
        v9f.b(linearLayout3, 0.025f, 1.5f);
        d3b d3bVar3 = new d3b(this, context, (byte) 2);
        this.v2 = d3bVar3;
        d3bVar3.setOrientation(1);
        d3bVar3.setPadding(bm.M(4.0f) + this.s0, bm.M(20.0f), bm.M(4.0f) + this.s0, bm.M(66.0f));
        g3bVar.addView(d3bVar3, l3f.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.w2 = textView5;
        izb.X(textView5, i10, cybVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(bm.o());
        d3bVar3.addView(textView5, l3f.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        izb.X(textView6, i10, cybVar);
        textView6.setTextSize(1, 14.0f);
        ss9.p(textView6, 17, null, 2131749771);
        d3bVar3.addView(textView6, l3f.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(cybVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, ki6.M0(2131749777, null), ki6.M0(2131749778, null));
        d3bVar3.addView(r6[0], l3f.o(-1, -2));
        ec ecVar5 = new ec(cybVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, ki6.M0(2131749775, null), ki6.M0(2131749776, null));
        d3bVar3.addView(r6[1], l3f.o(-1, -2));
        ec ecVar6 = new ec(cybVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, ki6.M0(2131749773, null), ki6.M0(2131749774, null));
        d3bVar3.addView(ecVarArr2[2], l3f.o(-1, -2));
        d3b d3bVar4 = new d3b(this, context, (byte) 3);
        this.x2 = d3bVar4;
        d3bVar4.setOrientation(1);
        d3bVar4.setPadding(bm.M(4.0f) + this.s0, bm.M(10.0f), bm.M(4.0f) + this.s0, bm.M(92.0f));
        g3bVar.addView(d3bVar4, l3f.e(-1, -1, 55));
        ec ecVar7 = new ec(cybVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, ki6.M0(2131749722, null), ki6.M0(2131749723, null));
        d3bVar4.addView(r7[0], l3f.o(-1, -2));
        ec ecVar8 = new ec(cybVar, context, false);
        ecVar8.a(R.drawable.menu_random, ki6.M0(2131749720, null), ki6.M0(2131749721, null));
        d3bVar4.addView(r7[1], l3f.o(-1, -2));
        ec ecVar9 = new ec(cybVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, ki6.M0(2131749718, null), ki6.M0(2131749719, null));
        d3bVar4.addView(ecVarArr3[2], l3f.o(-1, -2));
        d3bVar.setAlpha(1.0f);
        d3bVar2.setAlpha(0.0f);
        d3bVar3.setAlpha(0.0f);
        d3bVar4.setAlpha(0.0f);
        r4b r4bVar = new r4b(context, cybVar, new d1b(this, (byte) 17), new b1b(this, (byte) 26), new b1b(this, (byte) 27), new b1b(this, (byte) 28), new b1b(this, (byte) 29), new m2b(this, (byte) 0), new m2b(this, (byte) 1), new m2b(this, (byte) 2));
        this.W1 = r4bVar;
        r4bVar.N.c.setOnClickListener(new b1b(this, (byte) 22));
        int i12 = this.s0;
        r4bVar.setPadding(i12, 0, i12, 0);
        g3bVar.addView(r4bVar, l3f.e(-1, -2, 55));
        ys ysVar = this.i1;
        this.F1 = true;
        ysVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        izb.h(i2, cybVar, frameLayout);
        View view4 = new View(context);
        this.i2 = view4;
        izb.h(i11, cybVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, l3f.a(-1.0f, 1.0f / bm.p, 55));
        o61 i13 = n4c.i(24, cybVar, context, true);
        this.b2 = i13;
        i13.i(ki6.M0(2131747473, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = l3f.d(-1, 48.0f, uv7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = bm.M(14.0f) + this.s0;
        d.rightMargin = bm.M(14.0f) + this.s0;
        frameLayout.addView(i13, d);
        g3bVar.addView(frameLayout, l3f.e(-1, 72, 87));
        o61 o61Var = new o61(cybVar, context, true);
        o61Var.setRoundRadius(24);
        o61Var.e();
        this.c2 = o61Var;
        o61Var.i(ki6.M0(2131749672, null), false, true);
        o61Var.setVisibility(8);
        o61Var.setOnClickListener(new b1b(this, (byte) 23));
        FrameLayout.LayoutParams d2 = l3f.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(o61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        izb.h(i2, cybVar, frameLayout2);
        id6 id6Var3 = new id6(context, null);
        this.g2 = id6Var3;
        id6Var3.setTextSize(1, 12.0f);
        izb.X(id6Var3, i4, cybVar);
        izb.G(id6Var3, i4, cybVar);
        id6Var3.setGravity(17);
        frameLayout2.addView(id6Var3, l3f.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        g3bVar.addView(frameLayout2, l3f.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.j1.setOnScrollListener(new cp7(this, (byte) 29));
        linearLayout3.setOnClickListener(new b1b(this, (byte) 24));
        rn4 rn4Var = new rn4(context);
        this.R1 = rn4Var;
        g3bVar.addView(rn4Var, l3f.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.j2 = frameLayout3;
        frameLayout3.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        g3bVar.addView(frameLayout3, l3f.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        bm.E2(this.k1);
        g3bVar.addView(this.k1, l3f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        e3b e3bVar = new e3b(context);
        this.V1 = e3bVar;
        g3bVar.addView(e3bVar, l3f.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        bm.n2(new kp9(e3bVar, (byte) 10), 12.0f, 12, arrayList);
    }

    public static boolean A1(int i, TL_stars.StarGift starGift) {
        if (!y18.p(starGift)) {
            return false;
        }
        gs gsVar = oj7.s1(i).n4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !gsVar.s.f;
    }

    public static boolean C1(int i, long j) {
        return j >= 0 ? ilc.h(i).e() == j : bf2.w(5, oj7.s1(i).M0(Long.valueOf(-j)));
    }

    public static boolean D1(int i, long j) {
        if (j >= 0) {
            return ilc.h(i).e() == j;
        }
        TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
        return M0 != null && M0.creator;
    }

    public static boolean F1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        TLRPC.Peer peer = tL_starGiftUnique.owner_id;
        if (peer == null) {
            peer = tL_starGiftUnique.host_id;
        }
        long n = si3.n(peer);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(n));
            if (X1 != null) {
                TLRPC.EmojiStatus emojiStatus = X1.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-n));
            if (M0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = M0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow T0(ptb ptbVar, String str, String str2, cyb cybVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return ptbVar.g(str, str2, null, null);
        }
        float M = bm.M(14.0f);
        TextView y2bVar = new y2b(ptbVar.getContext(), M);
        y2bVar.setTypeface(bm.q1("fonts/rmono.ttf"));
        int i = 0;
        y2bVar.setTextSize(0, M);
        y2bVar.setLineSpacing(bm.M(2.0f), 1.0f);
        izb.X(y2bVar, gyb.A6, cybVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = 0;
        while (i < str2.length()) {
            int i3 = i2 / 4;
            int i4 = i2 % 4;
            if (i2 > 0) {
                spannableStringBuilder.append((CharSequence) (i4 == 0 ? "\n" : " "));
            }
            int length = spannableStringBuilder.length();
            int i5 = i + 4;
            spannableStringBuilder.append((CharSequence) str2, i, Math.min(str2.length(), i5));
            if (((i3 + i4) & 1) == 1) {
                spannableStringBuilder.setSpan(new fs4(gyb.s6, cybVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        y2bVar.setText(spannableStringBuilder);
        return ptbVar.d(y2bVar, str);
    }

    public static void U0(ptb ptbVar, TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = ki6.M0(2131750338, null);
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = ki6.M0(2131750331, null);
        } else if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
            return;
        } else {
            M0 = ki6.M0(2131750339, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        ptbVar.f(str, starGiftAttribute.name, v1(starGiftAttribute.rarity, numArr), null, numArr[0]);
    }

    public static void d2(e eVar) {
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        S.showAsSheet(eVar, kh0Var);
    }

    public static SpannableStringBuilder g2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new ip2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new ip2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        bm.L2(spannableStringBuilder, spannableString, "👌");
        bm.L2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean i1(TL_stars.SavedStarGift savedStarGift, TL_stars.SavedStarGift savedStarGift2) {
        if (savedStarGift == savedStarGift2) {
            return true;
        }
        if (savedStarGift == null) {
            return false;
        }
        TL_stars.StarGift starGift = savedStarGift.gift;
        TL_stars.StarGift starGift2 = savedStarGift2.gift;
        if (starGift != starGift2) {
            return ((starGift instanceof TL_stars.TL_starGiftUnique) && (starGift2 instanceof TL_stars.TL_starGiftUnique)) ? starGift.id == starGift2.id : (starGift instanceof TL_stars.TL_starGift) && (starGift2 instanceof TL_stars.TL_starGift) && starGift.id == starGift2.id && savedStarGift.date == savedStarGift2.date;
        }
        return true;
    }

    public static boolean j1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique == tL_starGiftUnique2) {
            return true;
        }
        if (tL_starGiftUnique != null) {
            return tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug);
        }
        return false;
    }

    public static String k1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        ki6 D0 = ki6.D0();
        return ki6.a0(null, null, 2131742240, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String p1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? ki6.M0(2131750141, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return g37.m(r3.num, ',', sb);
    }

    public static String v1(TL_stars.StarGiftAttributeRarity starGiftAttributeRarity, Integer[] numArr) {
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon) {
            numArr[0] = -12539616;
            return ki6.M0(2131749375, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            numArr[0] = -15619394;
            return ki6.M0(2131749376, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            numArr[0] = -6988581;
            return ki6.M0(2131749378, null);
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            numArr[0] = -4229632;
            return ki6.M0(2131749377, null);
        }
        if (!(starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity)) {
            return "";
        }
        int i = ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        return i <= 0 ? "<0.1%" : fc.K0(i);
    }

    @Override // wz0, vy0
    public final boolean A() {
        if (this.W2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    public final void A2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        TL_wallet.nftItem nftitem = this.a3;
        LinearLayout linearLayout = this.s2;
        if (nftitem == null || x1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.Y1.setVisibility(8);
        this.a2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.t2.a(x1.host_id != null, linearLayout.isAttachedToWindow());
    }

    @Override // vy0
    public final boolean B() {
        if (this.W2.c(4) && this.W1.N.j0) {
            return false;
        }
        return this.c0;
    }

    @Override // wz0
    public final fg9 B0(gg9 gg9Var) {
        wy0 wy0Var = new wy0(this, (byte) 10);
        this.O2 = wy0Var;
        return wy0Var;
    }

    public final boolean B1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c D = c.D(this.a);
            String y = D.y();
            if (TextUtils.isEmpty(y)) {
                TLRPC.Peer peer = tL_starGiftUnique.host_id;
                return peer != null && si3.n(peer) == ilc.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, y) || D.B().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final TL_wallet.nftItem B2() {
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (!u2(x1)) {
            return null;
        }
        c D = c.D(this.a);
        if (x1 == null || TextUtils.isEmpty(x1.gift_address)) {
            return null;
        }
        ArrayList arrayList = D.B().b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TL_wallet.nftItem nftitem2 = (TL_wallet.nftItem) obj;
            if (c.b(nftitem2.address, x1.gift_address)) {
                return nftitem2;
            }
        }
        TL_wallet.nftItem nftitem3 = new TL_wallet.nftItem();
        nftitem3.address = x1.gift_address;
        nftitem3.owner_address = D.y();
        nftitem3.index = "";
        nftitem3.name = x1.title + " #" + x1.num;
        nftitem3.gift = x1;
        return nftitem3;
    }

    @Override // vy0
    public final boolean D(MotionEvent motionEvent) {
        if (this.W2.c(4)) {
            boolean z = this.W1.N.j0;
        }
        return false;
    }

    @Override // wz0
    public final int D0() {
        return bm.M(12.0f);
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.Q2;
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!ft8.B(tL_starGiftUnique) || !y18.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.a3 != null) {
            return true;
        }
        TLRPC.Peer peer = tL_starGiftUnique.host_id;
        if (peer == null || si3.n(peer) != ilc.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.D(this.a).y());
        }
        return true;
    }

    public final void G1(TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
        this.D2 = tL_starGiftUnique;
        k2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void H1(de deVar, db7 db7Var) {
        deVar.dismiss();
        this.G2 = true;
        h2(db7Var, null);
        super.show();
    }

    public final void I1(de deVar, TL_stars.SavedStarGift savedStarGift) {
        if (savedStarGift != null) {
            deVar.dismiss();
            this.I2 = true;
            j2(savedStarGift, null);
            super.show();
            return;
        }
        deVar.dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            e41 Q = m41.b0(S).Q(R.raw.error, 36, ki6.M0(2131748270, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void J1(long j) {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (this.b2.R || x1 == null || A1(this.a, x1) || E1(x1)) {
            return;
        }
        if (y18.p(x1) && !oj7.s1(this.a).n4.w0.f) {
            e S = LaunchActivity.S();
            dismiss();
            if (S != null) {
                S.presentFragment(new bsb());
                return;
            }
            return;
        }
        if (y18.p(x1)) {
            if (this.D2 == null || !this.E2 || j == ilc.h(this.a).e()) {
                Y0(x1, j, null, true, null);
                return;
            }
            d25 d25Var = new d25(getContext(), this.H0, x1, j);
            d25Var.A1 = new fp1((Object) this, (Object) d25Var, (Object) x1, j, (byte) 9);
            d25Var.show();
            return;
        }
        jk jkVar = x1.resale_ton_only ? jk.b : jk.a;
        if (this.D2 == null || !this.E2 || j == ilc.h(this.a).e()) {
            this.b2.setLoading(true);
            g7b.u(this.a, jkVar).E(x1, j, null, true, new k1b(this, null, jkVar, x1, j, null, true));
        } else {
            d25 d25Var2 = new d25(getContext(), this.H0, x1, j);
            d25Var2.A1 = new xp1(this, d25Var2, x1, j, jkVar, (byte) 4);
            d25Var2.show();
        }
    }

    public final void K1() {
        u2b u2bVar = this.U2;
        if (u2bVar != null && !u2bVar.I) {
            u2bVar.dismiss();
        }
        String r1 = r1();
        u2b u2bVar2 = new u2b(this, getContext(), r1, r1, this.H0);
        this.U2 = u2bVar2;
        u2bVar2.j2 = new lv8(this, (byte) 18);
        u2bVar2.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r4).can_craft_at > 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008d, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (r4.can_craft_at > 0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L1() {
        TL_stars.TL_starGiftUnique x1;
        this.X1.setAlpha(this.W2.a(0));
        this.m2.setAlpha(this.W2.a(1));
        this.v2.setAlpha(this.W2.a(2));
        this.x2.setAlpha(this.W2.a(3));
        float a = 1.0f - this.W2.a(4);
        FrameLayout frameLayout = this.f2;
        frameLayout.setAlpha(a);
        w3b w3bVar = this.W2;
        r4b r4bVar = this.W1;
        r4bVar.d(w3bVar);
        ImageView imageView = r4bVar.S;
        if (this.W2.c(0) && (x1 = x1()) != null && !x1.crafted && D1(this.a, si3.n(x1.owner_id))) {
            db7 db7Var = this.B2;
            if (db7Var != null) {
                TLRPC.Message message = db7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    if (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                    }
                }
            }
            imageView.setVisibility(r4);
            g3b g3bVar = this.P1;
            float b = g3bVar.b();
            this.V1.setAlpha(this.W2.a(0) * Utilities.l(bm.A1(b - r6.getHeight(), 0.0f, bm.M(32.0f))));
            g3bVar.c();
            g3bVar.invalidate();
            frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
            y2();
        }
        int i = 8;
        imageView.setVisibility(i);
        g3b g3bVar2 = this.P1;
        float b2 = g3bVar2.b();
        this.V1.setAlpha(this.W2.a(0) * Utilities.l(bm.A1(b2 - r6.getHeight(), 0.0f, bm.M(32.0f))));
        g3bVar2.c();
        g3bVar2.invalidate();
        frameLayout.setVisibility(this.W2.c(4) ? 8 : 0);
        y2();
    }

    public final void M1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
            }
            m41.c0("NULL_ERROR");
            return;
        }
        byte b = 1;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new TL_account.getPassword(), new k2b(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.u0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                y18.v(getContext(), this.a, this.H0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                m41.e0(tL_error);
                return;
            } else {
                n4c.x(null, 2131750641, m41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.u0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = ki6.M0(2131749837, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(bm.M(24.0f), bm.M(2.0f), bm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = gyb.d5;
        izb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((ki6.a0 ? 5 : 3) | 48);
        textView.setText(bm.V2(ki6.M0(2131749841, null)));
        linearLayout.addView(textView, l3f.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(ki6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), ki6.a0 ? 0 : bm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        izb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        izb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((ki6.a0 ? 5 : 3) | 48);
        textView2.setText(bm.V2(ki6.M0(2131749840, null)));
        if (ki6.a0) {
            linearLayout2.addView(textView2, l3f.o(-1, -2));
            linearLayout2.addView(imageView, l3f.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, l3f.o(-2, -2));
            linearLayout2.addView(textView2, l3f.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(ki6.a0 ? bm.M(11.0f) : 0, bm.M(9.0f), ki6.a0 ? 0 : bm.M(11.0f), 0);
        izb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        izb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
        textView3.setText(bm.V2(ki6.M0(2131749839, null)));
        if (ki6.a0) {
            linearLayout3.addView(textView3, l3f.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, l3f.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, l3f.o(-2, -2));
            linearLayout3.addView(textView3, l3f.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(ki6.M0(2131749836, null), new mja(this, (byte) 13));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            izb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            ss9.p(textView4, (ki6.a0 ? i : 3) | 48, null, 2131749838);
            linearLayout.addView(textView4, l3f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(ki6.M0(2131747473, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(deVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void N1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (!y18.A(x1)) {
            m9b.k1(getContext(), this.a, x1, new q2b(this, x1, (byte) 2), this.H0);
        } else if (c1()) {
            S1();
        } else {
            y18.v(getContext(), this.a, this.H0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(x1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O1() {
        int i;
        CharSequence V;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        long j;
        String str;
        String str2;
        ArrayList arrayList;
        String str3;
        long j2;
        String str4;
        TL_wallet.nftItem nftitem;
        String str5;
        v0d v0dVar = this.b3;
        if (v0dVar != null) {
            i = ((e) v0dVar.c).currentAccount;
            if (!r3d.G(i, v0dVar.a.slug)) {
                v0d v0dVar2 = this.b3;
                r3d r3dVar = v0dVar2.c.p0;
                if (r3dVar == null || (nftitem = v0dVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(r3dVar.Q0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    m41 j3 = j();
                    cyb cybVar = this.H0;
                    TL_stars.TL_starGiftUnique x1 = x1();
                    ArrayList arrayList2 = new ArrayList(oj7.s1(i2).n4.z0.f);
                    if (arrayList2.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    boolean z = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        int i4 = i3 + 1;
                        String str6 = (String) arrayList2.get(i3);
                        String str7 = "[^\\p{L}\\p{N}]";
                        String replaceAll = str6.replaceAll("[^\\p{L}\\p{N}]", "");
                        Locale locale = Locale.ROOT;
                        String lowerCase = replaceAll.toLowerCase(locale);
                        if (x1 == null || (str4 = x1.title) == null || !lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            g7b v = g7b.v(i2, z);
                            v.U();
                            ArrayList arrayList4 = v.H;
                            int size2 = arrayList4.size();
                            ArrayList arrayList5 = arrayList4;
                            int i5 = z;
                            while (i5 < size2) {
                                Object obj = arrayList5.get(i5);
                                int i6 = i5 + 1;
                                tL_starGiftUnique = x1;
                                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                                if (starGift != null) {
                                    arrayList = arrayList5;
                                    String str8 = starGift.title;
                                    if (str8 != null) {
                                        str2 = str7;
                                        if (lowerCase.equals(str8.replaceAll(str7, "").toLowerCase(Locale.ROOT))) {
                                            str3 = starGift.title;
                                            j2 = starGift.id;
                                        }
                                    } else {
                                        str2 = str7;
                                    }
                                } else {
                                    str2 = str7;
                                    arrayList = arrayList5;
                                }
                                arrayList5 = arrayList;
                                x1 = tL_starGiftUnique;
                                str7 = str2;
                                i5 = i6;
                            }
                            tL_starGiftUnique = x1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new x2b(new boolean[1], i2, context, cybVar, j, str9, str6), 0, spannableString.length(), 33);
                            arrayList3.add(spannableString);
                            z = 0;
                            i3 = i4;
                            x1 = tL_starGiftUnique;
                        } else {
                            str3 = x1.title;
                            j2 = x1.gift_id;
                            tL_starGiftUnique = x1;
                        }
                        str = str3;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new x2b(new boolean[1], i2, context, cybVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i3 = i4;
                        x1 = tL_starGiftUnique;
                    }
                    int i7 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i7] = arrayList3.get(i7);
                        V = ki6.V(null, null, 2131742659, objArr);
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i8 = 0;
                        for (int i9 = 1; i8 < arrayList3.size() - i9; i9 = 1) {
                            if (i8 > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            spannableStringBuilder.append((CharSequence) arrayList3.get(i8));
                            i8++;
                        }
                        V = ki6.V(null, null, 2131742660, spannableStringBuilder, o40.h(1, arrayList3));
                    }
                    e41 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    i31 i31Var = M.e;
                    if (i31Var instanceof l31) {
                        TextView textView = ((l31) i31Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            v0d v0dVar3 = this.b3;
            dismiss();
            Objects.requireNonNull(v0dVar3);
            bm.g3(new bfa(v0dVar3, (byte) 20), 250L);
        }
    }

    @Override // wz0
    public final boolean P0() {
        return false;
    }

    public final void P1() {
        if (ilc.h(this.a).p() && (F1(this.a, x1()) || this.T2)) {
            x2(false);
            return;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        TLRPC.Peer peer = x1.owner_id;
        if (peer == null) {
            peer = x1.host_id;
        }
        long n = si3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(ki6.a0(null, null, 2131749770, g37.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749772, null));
        if (!ilc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            ip2 ip2Var = this.S2;
            if (ip2Var == null) {
                ip2Var = new ip2(R.drawable.msg_mini_lock3, 0);
                this.S2 = ip2Var;
            }
            spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        o61 o61Var = this.b2;
        o61Var.i(spannableStringBuilder, true, true);
        o61Var.g(null, true);
        o61Var.setOnClickListener(new b1b(this, (byte) 10));
        this.W1.setWearPreview(oj7.s1(this.a).b2(n));
        w2(2, true, null);
    }

    public final void Q1(boolean z) {
        int i;
        db7 db7Var = this.B2;
        int i2 = 0;
        if (db7Var != null) {
            TLRPC.Message message = db7Var.k;
            if (message != null) {
                TLRPC.MessageAction messageAction = message.action;
                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
                }
            }
            i = 0;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                i = savedStarGift.can_craft_at;
            }
            i = 0;
        }
        byte b = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder.a.S = ki6.M0(2131749714, null);
            alertDialog$Builder.a.U = ki6.a0(null, null, 2131749715, ki6.x(i, true));
            o40.v(null, 2131747473, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(x1.gift_address) && !oj7.s1(this.a).n4.y.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.H0, getContext());
            alertDialog$Builder2.a.S = ki6.M0(2131749729, null);
            alertDialog$Builder2.a.U = ki6.M0(2131749730, null);
            o40.v(null, 2131747473, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.W1.N.b(this.a, x1.gift_id, x1.getDocument(), x1.title);
            if (a1()) {
                t3b t3bVar = this.W1.N;
                TL_stars.TL_starGiftUnique x12 = x1();
                if (x12 == null) {
                    t3bVar.getClass();
                } else {
                    while (true) {
                        r3b[] r3bVarArr = t3bVar.n;
                        if (i2 >= r3bVarArr.length) {
                            break;
                        }
                        r3b r3bVar = r3bVarArr[i2];
                        TL_stars.StarGift starGift = r3bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            r3bVar.a(x12, true);
                            break;
                        }
                        i2++;
                    }
                    t3bVar.e(true);
                }
            }
        }
        this.W1.N.setOnCraft(new j1b(this, b));
        if (this.R2 == null) {
            im9 im9Var = new im9(this.a, x1.gift_id);
            this.R2 = im9Var;
            im9Var.a();
        }
        this.W1.N.setOnAddGift(new q2b(this, x1, b));
        this.W1.N.setOnClose(new n2b(this, (byte) 2));
        this.W1.N.setOnPendingTap(new n2b(this, (byte) 3));
        w2(4, true, null);
    }

    public final void R1(long j) {
        byte b = 0;
        if (j <= 0 || !wlc.c(oj7.s1(this.a).Y1(j))) {
            new s35(getContext(), this.a, j, null, new g1b(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, bm.V2(ki6.a0(null, null, 2131743300, si3.s(j)))).k(false);
        }
    }

    public final void S1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        byte b = 0;
        if (x1 == null || !x1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
            String M0 = ki6.M0(2131750213, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(2131749582, null);
            alertDialog$Builder.j(ki6.M0(2131750383, null), new t1b(this, b));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (c1()) {
            e28 e28Var = new e28(this.a, this.H0, new m1b(this, r5, x1, (byte) 1), getContext());
            e28[] e28VarArr = {e28Var};
            jk jkVar = jk.b;
            long j = x1.getResellAmount(jkVar).b;
            e28Var.q1 = true;
            e28Var.r1 = j;
            e28Var.n1.setText(ki6.M0(2131750213, null));
            if (j > 0) {
                String b2 = ik.j(j, jkVar).b();
                EditTextBoldCursor editTextBoldCursor = e28Var.j1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                e28Var.s1 = true;
                editTextBoldCursor.setText(b2);
                e28Var.s1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            e28Var.y0(e28Var.o1);
            e28VarArr[0].show();
        }
    }

    public final void T1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (c1()) {
            e28[] e28VarArr = new e28[1];
            e28VarArr[0] = new e28(this.a, this.H0, new m1b(this, e28VarArr, x1, (byte) 0), getContext());
            gs gsVar = oj7.s1(this.a).n4;
            e28 e28Var = e28VarArr[0];
            boolean z = (x1 == null || !x1.onchain_sale) ? gsVar.t.f : x1.fixed_sale;
            e28Var.t1 = z;
            if (!e28Var.q1) {
                e28Var.n1.setText(ki6.M0(z ? 2131749457 : 2131749444, null));
            }
            e28Var.y0(e28Var.o1);
            e28VarArr[0].show();
        }
    }

    public final void U1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (c1()) {
            Context context = getContext();
            int i = this.a;
            cyb cybVar = this.H0;
            o61 o61Var = this.b2;
            Objects.requireNonNull(o61Var);
            ob7 ob7Var = new ob7(o61Var, (byte) 8);
            m41 j = j();
            d1b d1bVar = new d1b(this, (byte) 9);
            HashMap hashMap = y18.a;
            if (x1 == null || TextUtils.isEmpty(x1.slug)) {
                return;
            }
            TL_stars.cancelStarGiftOnchainSale cancelstargiftonchainsale = new TL_stars.cancelStarGiftOnchainSale();
            cancelstargiftonchainsale.slug = x1.slug;
            y18.s(context, i, cancelstargiftonchainsale, Boolean.valueOf(x1.fixed_sale), cybVar, ob7Var, j, new jb5(x1, context, i, cybVar, y18.j(x1), d1bVar), null);
        }
    }

    public final void V0(TL_stars.StarGiftAttribute starGiftAttribute) {
        String M0;
        char c;
        g4b g4bVar;
        byte b = 0;
        if (starGiftAttribute instanceof TL_stars.starGiftAttributeModel) {
            M0 = ki6.M0(2131750338, null);
            c = 2;
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributePattern) {
            M0 = ki6.M0(2131750331, null);
            c = 1;
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop)) {
                return;
            }
            M0 = ki6.M0(2131750339, null);
            c = 0;
        }
        if (this.K2 || ((g4bVar = this.J2) != null && g4bVar.o)) {
            l4b l4bVar = new l4b(getContext(), this.H0, new j1b(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            ptb ptbVar = this.Z1;
            tableRow.addView(new otb(ptbVar, M0), layoutParams);
            tableRow.addView(new mtb(ptbVar, l4bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            ptbVar.addView(tableRow);
            g4b g4bVar2 = this.J2;
            if (g4bVar2 != null) {
                if (c == 0) {
                    g4bVar2.d = l4bVar;
                }
                if (c == 1) {
                    g4bVar2.c = l4bVar;
                }
                if (c == 2) {
                    g4bVar2.b = l4bVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        k61[] k61VarArr = new k61[1];
        Integer[] numArr = new Integer[1];
        String v1 = v1(starGiftAttribute.rarity, numArr);
        boolean z = this.M2 != null && (n1() instanceof TL_stars.TL_starGiftUnique);
        Runnable draVar = z ? new dra((Object) this, (Object) starGiftAttribute, (byte) 8) : starGiftAttribute.rarity instanceof TL_stars.TL_starGiftAttributeRarity ? new iy8((Object) this, (Object) zArr, (Object) starGiftAttribute, (Object) k61VarArr, (byte) 28) : null;
        TableRow f = this.Z1.f(M0, starGiftAttribute.name, v1, draVar, numArr[0]);
        k61VarArr[0] = (k61) ((mtb) f.getChildAt(1)).getChildAt(0);
        if (!z || f.getChildCount() < 2) {
            return;
        }
        View childAt = f.getChildAt(1);
        if (childAt instanceof mtb) {
            mtb mtbVar = (mtb) childAt;
            if (mtbVar.getChildCount() > 0 && (mtbVar.getChildAt(0) instanceof TextView)) {
                TextView textView = (TextView) mtbVar.getChildAt(0);
                if (textView.getText() instanceof Spanned) {
                    for (l61 l61Var : (l61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), l61.class)) {
                        l61Var.n = bm.M(1.0f);
                        int u0 = gyb.u0(gyb.C6, this.H0);
                        Integer num = l61Var.f;
                        if (num == null) {
                            num = Integer.valueOf(u0);
                            l61Var.f = num;
                        }
                        l61Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                    }
                    textView.setText(textView.getText());
                }
                textView.setSingleLine(true);
                textView.setMaxLines(1);
                textView.setEllipsize(null);
                textView.addOnLayoutChangeListener(new c2b(textView, textView.getText(), b));
            }
        }
        if (childAt instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) childAt;
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), bm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
            viewGroup.setClipToPadding(false);
            n91 n91Var = new n91(getContext(), gyb.u0(gyb.C6, this.H0));
            n91Var.setContentDescription(ki6.M0(2131749682, null));
            n91Var.setOnClickListener(new pra(f, (byte) 4));
            v9f.b(n91Var, 0.15f, 1.5f);
            viewGroup.addView(n91Var, l3f.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
        }
        f.setBackground(null);
        f.setClickable(true);
        f.setOnClickListener(new xn3(draVar, (byte) 8));
    }

    public final void V1(long j) {
        xm5 xm5Var = this.w3;
        if (xm5Var != null) {
            xm5Var.f(true);
            this.w3 = null;
        }
        dismiss();
        e S = LaunchActivity.S();
        if (S == null || wlc.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == ilc.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        S.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void W0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        cyb cybVar = this.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        izb.s(imageView, i3, cybVar, mode);
        linearLayout.addView(imageView, l3f.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = gyb.l5;
        izb.X(textView, i4, this.H0);
        textView.setText(str);
        linearLayout.addView(textView, l3f.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            izb.s(imageView2, i4, this.H0, mode);
            linearLayout.addView(imageView2, l3f.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void W1(boolean z, u11 u11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        vh vhVar = new vh((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.Z = b;
        twoStepVerificationActivity.b0 = vhVar;
        twoStepVerificationActivity.a0 = o1();
        twoStepVerificationActivity.y0(new mza(this, runnable, u11Var, twoStepVerificationActivity));
    }

    public final void X0(TL_stars.InputSavedStarGift inputSavedStarGift, TLRPC.Updates updates, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (updates == null) {
            g7b.v(this.a, false).M(m1());
            dismiss();
            return;
        }
        TLRPC.Update update = updates.update;
        if (update instanceof TL_update.TL_updateNewMessage) {
            message = ((TL_update.TL_updateNewMessage) update).message;
        } else {
            if (updates.updates != null) {
                for (int i = 0; i < updates.updates.size(); i++) {
                    TLRPC.Update update2 = updates.updates.get(i);
                    if (update2 instanceof TL_update.TL_updateNewMessage) {
                        message = ((TL_update.TL_updateNewMessage) update2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message == null) {
            g7b.v(this.a, false).M(m1());
            dismiss();
            return;
        }
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null && (!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftUser) ? !(!(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftChat) ? !(inputSavedStarGift instanceof TL_stars.TL_inputSavedStarGiftSlug) || (starGift = savedStarGift.gift) == null || !TextUtils.equals(starGift.slug, ((TL_stars.TL_inputSavedStarGiftSlug) inputSavedStarGift).slug) : savedStarGift.saved_id != ((TL_stars.TL_inputSavedStarGiftChat) inputSavedStarGift).saved_id) : savedStarGift.msg_id == ((TL_stars.TL_inputSavedStarGiftUser) inputSavedStarGift).msg_id)) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                this.K2 = true;
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                TL_stars.SavedStarGift savedStarGift2 = this.z2;
                savedStarGift2.gift = tL_messageActionStarGiftUnique.gift;
                int i2 = savedStarGift2.flags | 8;
                savedStarGift2.msg_id = message.id;
                savedStarGift2.flags = i2 & (-2049);
                savedStarGift2.saved_id = 0L;
                savedStarGift2.unsaved = !tL_messageActionStarGiftUnique.saved;
                savedStarGift2.refunded = tL_messageActionStarGiftUnique.refunded;
                savedStarGift2.can_upgrade = false;
                savedStarGift2.can_resell_at = tL_messageActionStarGiftUnique.can_resell_at;
                savedStarGift2.can_transfer_at = tL_messageActionStarGiftUnique.can_transfer_at;
                savedStarGift2.can_export_at = tL_messageActionStarGiftUnique.can_export_at;
                j2(savedStarGift2, this.A2);
                this.m3 = null;
                this.K2 = false;
                y6b y6bVar = this.A2;
                if (y6bVar != null) {
                    y6bVar.d();
                } else {
                    g7b.v(this.a, false).M(this.O1);
                }
                bm.f3(runnable);
                return;
            }
        }
        if (this.A2 == null) {
            g7b.v(this.a, false).M(m1());
        }
        this.K2 = true;
        this.z2 = null;
        this.y2 = false;
        db7 db7Var = new db7(this.a, message, false, false);
        db7Var.P5();
        h2(db7Var, this.A2);
        this.m3 = null;
        this.K2 = false;
        bm.f3(runnable);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X1() {
        int i;
        TLRPC.Message message;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i2;
        int i3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        xm5 xm5Var = this.w3;
        if (xm5Var != null) {
            xm5Var.f(true);
            this.w3 = null;
        }
        if (t2()) {
            return;
        }
        db7 db7Var = this.B2;
        if (db7Var != null && (message3 = db7Var.k) != null) {
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    db7 db7Var2 = this.B2;
                    if (db7Var2 != null && (message2 = db7Var2.k) != null) {
                        TLRPC.MessageAction messageAction2 = message2.action;
                        if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                            i3 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_transfer_at;
                            s2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    TL_stars.SavedStarGift savedStarGift = this.z2;
                    i3 = savedStarGift != null ? savedStarGift.can_transfer_at : 0;
                    s2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                TL_stars.SavedStarGift savedStarGift2 = this.z2;
                if (savedStarGift2 != null) {
                    TL_stars.StarGift starGift = savedStarGift2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        i2 = savedStarGift2.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int max = currentTime <= i2 ? 0 : Math.max(1, Math.round(Math.max(0, i2 - currentTime) / 86400.0f));
                        u25 u25Var = new u25();
                        u25Var.a = ki6.M0(2131749851, null);
                        u25Var.c = true;
                        u25Var.d = max;
                        u25Var.e = new dh(this, currentTime, i2, max, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        w25 w25Var = new w25(context2, i4, false, zk0.a(i4).b(), null, u25Var, this.H0);
                        w25[] w25VarArr = {w25Var};
                        w25Var.show();
                        return;
                    }
                }
                db7 db7Var3 = this.B2;
                if (db7Var3 == null || (message = db7Var3.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction3 = message.action;
                if (messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                    TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                    TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                        i2 = tL_messageActionStarGiftUnique.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique;
                        int currentTime2 = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        if (currentTime2 <= i2) {
                        }
                        u25 u25Var2 = new u25();
                        u25Var2.a = ki6.M0(2131749851, null);
                        u25Var2.c = true;
                        u25Var2.d = max;
                        u25Var2.e = new dh(this, currentTime2, i2, max, w25VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        w25 w25Var2 = new w25(context22, i42, false, zk0.a(i42).b(), null, u25Var2, this.H0);
                        w25[] w25VarArr2 = {w25Var2};
                        w25Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        TL_stars.SavedStarGift savedStarGift3 = this.z2;
        i = savedStarGift3 != null ? savedStarGift3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final void Y0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, d25 d25Var) {
        m41 j2;
        y6b y6bVar = this.A2;
        if (d25Var != null) {
            my0 my0Var = d25Var.c;
            bm.w1(my0Var.findFocus());
            j2 = new m41(my0Var, this.H0);
        } else {
            j2 = j();
        }
        byte b = 0;
        y18.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.H0, new q1b(this, d25Var, b), j2, new r1b(this, d25Var, b), new s1b(y6bVar, tL_starGiftUnique, (byte) 0), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y1(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, cnc cncVar) {
        String str;
        TLRPC.Chat chat;
        SpannableStringBuilder V2;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j));
            str = wlc.l(X1);
            chat = X1;
        } else {
            TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
                chat = M0;
            } else {
                str = M0.title;
                chat = M0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new v3b(getContext(), x1, chat), l3f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        izb.X(textView, gyb.d5, this.H0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            V2 = spannableStringBuilder;
        } else {
            V2 = bm.V2(j2 > 0 ? ki6.K("Gift2TransferPriceText", (int) j2, ',', o1(), si3.s(j)) : ki6.a0(null, null, 2131749850, o1(), str));
        }
        textView.setText(V2);
        linearLayout.addView(textView, l3f.t(-1, -2, 48, 24, 4, 24, 4));
        ptb ptbVar = new ptb(getContext(), this.H0);
        U0(ptbVar, g7b.i(x1.attributes, TL_stars.starGiftAttributeModel.class));
        U0(ptbVar, g7b.i(x1.attributes, TL_stars.starGiftAttributeBackdrop.class));
        U0(ptbVar, g7b.i(x1.attributes, TL_stars.starGiftAttributePattern.class));
        if (!TextUtils.isEmpty(x1.slug) && (x1.flags & 256) != 0) {
            mj0.h();
            ptbVar.g(ki6.M0(2131749329, null), o40.j("~", mj0.f(x1.value_currency, mj0.h().g(x1.value_currency), x1.value_amount, true)), null, null);
        }
        linearLayout.addView(ptbVar, l3f.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? m9b.U0(ki6.a0(null, null, 2131749857, Integer.valueOf((int) j2))) : ki6.M0(2131749858, null), new z72(cncVar, (byte) 3));
        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.V0 = z;
        deVar.show();
    }

    public final boolean Z0() {
        TLRPC.Peer peer;
        if (q1() == null) {
            return false;
        }
        db7 db7Var = this.B2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (db7Var != null) {
            TLRPC.MessageAction messageAction = db7Var.k.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                return ((!(tL_messageActionStarGift.peer != null) && (!db7Var.Q3() || ((db7.B0(this.B2.k) > ilc.h(this.a).e() ? 1 : (db7.B0(this.B2.k) == ilc.h(this.a).e() ? 0 : -1)) == 0))) || ((peer = tL_messageActionStarGift.peer) != null && D1(this.a, si3.n(peer)))) && !tL_messageActionStarGift.converted && tL_messageActionStarGift.convert_stars > 0 && ((int) oj7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date) > 0;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                int g = ((int) oj7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                int i = this.a;
                long j = this.O1;
                if (D1(i, j)) {
                    int i2 = this.z2.flags;
                    if (((j < 0 ? 2048 : 8) & i2) != 0 && (i2 & 16) != 0 && (i2 & 2) != 0 && g > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void Z1(long j, cnc cncVar) {
        TLRPC.Message message;
        long j2;
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
            db7 db7Var = this.B2;
            if (db7Var == null || (message = db7Var.k) == null) {
                return;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
            if (!(tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique)) {
                return;
            } else {
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            }
        } else {
            j2 = savedStarGift.transfer_stars;
        }
        Y1(j, j2, null, true, cncVar);
    }

    public final boolean a1() {
        int i;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null || x1.crafted || y18.p(x1) || !D1(this.a, si3.n(x1.owner_id))) {
            return false;
        }
        db7 db7Var = this.B2;
        if (db7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null && (savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                i = savedStarGift.can_craft_at;
            }
        }
        TLRPC.Message message = db7Var.k;
        if (message == null) {
            return false;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return false;
        }
        i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_craft_at;
        return i > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= i;
    }

    public final void a2() {
        TL_stars.InputSavedStarGift q1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        xm5 xm5Var = this.w3;
        if (xm5Var != null) {
            xm5Var.f(true);
            this.w3 = null;
        }
        if (this.X2 != null || (q1 = q1()) == null) {
            return;
        }
        db7 db7Var = this.B2;
        long j4 = this.O1;
        if (db7Var != null) {
            TLRPC.MessageAction messageAction = db7Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j2 = tL_messageActionStarGift.gift.id;
            j3 = tL_messageActionStarGift.upgrade_stars;
            z = tL_messageActionStarGift.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities = tL_messageActionStarGift.message;
            z2 = (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) ? false : true;
            j = 0;
            z3 = tL_messageActionStarGift.peer instanceof TLRPC.TL_peerChannel;
            str = tL_messageActionStarGift.prepaid_upgrade_hash;
            z4 = tL_messageActionStarGift.prepaid_upgrade ? si3.n(tL_messageActionStarGift.from_id) != this.B2.a1() : tL_messageActionStarGift.upgrade_separate;
        } else {
            j = 0;
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null) {
                return;
            }
            TL_stars.StarGift starGift = savedStarGift.gift;
            j2 = starGift.id;
            j3 = savedStarGift.upgrade_stars;
            z = (starGift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities2 = savedStarGift.message;
            z2 = (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? false : true;
            z3 = j4 < 0;
            TL_stars.SavedStarGift savedStarGift2 = this.z2;
            str = savedStarGift2.prepaid_upgrade_hash;
            z4 = savedStarGift2.upgrade_separate;
        }
        TextView textView = this.r2;
        if (z) {
            textView.setText(ki6.M0(z3 ? 2131750349 : 2131750350, null));
        } else if (z2) {
            textView.setText(ki6.M0(2131750347, null));
        } else {
            textView.setText(ki6.M0(2131750348, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        yi2 yi2Var = this.q2;
        yi2Var.a(z5, false);
        if (this.m3 == null) {
            g7b.v(this.a, false).H(j2, new g1b(this, (byte) 2));
        } else if (j3 > j || this.q3 != null) {
            b2();
            return;
        }
        if (j3 > j || this.q3 != null) {
            return;
        }
        this.p3 = true;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        if (TextUtils.isEmpty(str)) {
            TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
            tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
            tL_inputInvoiceStarGiftUpgrade.stargift = q1;
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftUpgrade;
        } else {
            TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
            tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
            tL_inputInvoiceStarGiftPrepaidUpgrade.peer = oj7.s1(this.a).j1(j4);
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
        }
        JSONObject u = fy0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new t2b(this, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b1() {
        if (this.a3 == null && q1() != null) {
            db7 db7Var = this.B2;
            if (db7Var != null) {
                TLRPC.Message message = db7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                        TL_stars.StarGift starGift = tL_messageActionStarGift.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !tL_messageActionStarGift.converted && !tL_messageActionStarGift.upgraded && !tL_messageActionStarGift.refunded && tL_messageActionStarGift.convert_stars > 0) {
                            boolean Q3 = db7Var.Q3();
                            boolean z = db7.B0(this.B2.k) == ilc.h(this.a).e();
                            TLRPC.Peer peer = tL_messageActionStarGift.peer;
                            if (peer != null) {
                                return D1(this.a, si3.n(peer));
                            }
                            if (!Q3 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    TL_stars.StarGift starGift2 = savedStarGift.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || savedStarGift.refunded || !D1(this.a, this.O1)) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0031, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.prepaid_upgrade_hash) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.prepaid_upgrade_hash) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2() {
        long j;
        boolean z;
        boolean z2;
        byte b;
        int i;
        String M0;
        String M02;
        TL_stars.StarGiftUpgradePrice starGiftUpgradePrice;
        db7 db7Var = this.B2;
        if (db7Var != null) {
            TLRPC.MessageAction messageAction = db7Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        }
        if (this.m3 != null) {
            if (j > 0 || this.q3 != null) {
                long j2 = 0;
                if (this.q3 != null) {
                    for (int i2 = 0; i2 < this.q3.invoice.prices.size(); i2++) {
                        j2 += this.q3.invoice.prices.get(i2).amount;
                    }
                }
                g4b g4bVar = this.J2;
                r4b r4bVar = this.W1;
                if (g4bVar == null) {
                    g4bVar = new g4b(r4bVar);
                    this.J2 = g4bVar;
                }
                ArrayList arrayList = this.m3;
                r4b r4bVar2 = g4bVar.a;
                ArrayList arrayList2 = g4bVar.g;
                ArrayList arrayList3 = g4bVar.f;
                ArrayList arrayList4 = g4bVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((e4b) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = g7b.j(arrayList, TL_stars.starGiftAttributeModel.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    e4b e4bVar = new e4b(r4bVar2.c, (TL_stars.starGiftAttributeModel) obj2);
                    if (r4bVar2.isAttachedToWindow() && e4bVar.c) {
                        e4bVar.d.I();
                    }
                    arrayList4.add(e4bVar);
                }
                ArrayList j4 = g7b.j(arrayList, TL_stars.starGiftAttributeBackdrop.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new d4b((TL_stars.starGiftAttributeBackdrop) obj3));
                }
                ArrayList j5 = g7b.j(arrayList, TL_stars.starGiftAttributePattern.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new f4b((TL_stars.starGiftAttributePattern) obj4));
                }
                r4bVar.setPreviewingAttributes(this.m3);
                long j6 = this.O1;
                if (z) {
                    z2 = true;
                    r4bVar.i(1, ki6.M0(2131750010, null), ki6.a0(null, null, 2131750011, si3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    r4bVar.i(1, ki6.M0(2131749788, null), ki6.M0(2131749789, null), null);
                }
                o61 o61Var = this.b2;
                o61Var.setFilled(z2);
                o61Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.o3 != null) {
                        for (int i7 = 0; i7 < this.o3.size(); i7++) {
                            starGiftUpgradePrice = (TL_stars.StarGiftUpgradePrice) this.o3.get(i7);
                            if (starGiftUpgradePrice.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    starGiftUpgradePrice = null;
                    ArrayList arrayList5 = this.n3;
                    FrameLayout frameLayout = this.h2;
                    if (arrayList5 == null || starGiftUpgradePrice == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.g2.setText(bm.H2(bm.Q2("**" + ki6.M0(2131749807, null) + "**", -1, 0, new d1b(this, (byte) 4), null), false, bm.M(0.6666667f), bm.M(0.66f)));
                    }
                    y2();
                    ip2[] ip2VarArr = this.r3;
                    if (z) {
                        o61Var.i(m9b.V0(ki6.a0(null, null, 2131750015, Long.valueOf(j2)), 1.13f, ip2VarArr), true, true);
                    } else {
                        o61Var.i(m9b.V0(ki6.a0(null, null, 2131749814, Long.valueOf(j2)), 1.13f, ip2VarArr), true, true);
                    }
                } else {
                    o61Var.i(ki6.M0(2131751776, null), true, true);
                }
                o61Var.setOnClickListener(new b1b(this, (byte) 12));
                View view = this.o2;
                ec[] ecVarArr = this.n2;
                LinearLayout linearLayout = this.p2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = ki6.M0(2131749802, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = ki6.a0(null, null, 2131750014, si3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = ki6.M0(2131749804, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = ki6.M0(2131749799, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = si3.r(this.a, j6);
                        M02 = ki6.a0(null, null, 2131750013, objArr);
                    } else {
                        M02 = ki6.M0(2131749801, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[b].a(R.drawable.menu_feature_tradable, ki6.M0(2131749796, null), z ? ki6.a0(null, null, 2131750012, si3.r(this.a, j6)) : ki6.M0(2131749798, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, ki6.M0(2131749802, null), ki6.M0(2131749313, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, ki6.M0(2131749796, null), ki6.M0(2131749311, null));
                    ecVarArr[2].a(R.drawable.menu_wear, ki6.M0(2131749308, null), ki6.M0(2131749309, null));
                }
                bm.f3(new f1b(this, j2, b));
            }
        }
    }

    public final boolean c1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null || TextUtils.isEmpty(x1.slug)) {
            return false;
        }
        if (this.a3 == null && !E1(x1) && !B1(x1) && (!y18.A(x1) || !C1(this.a, si3.n(x1.owner_id)))) {
            return false;
        }
        gs gsVar = oj7.s1(this.a).n4;
        if (gsVar.w0.f) {
            return gsVar.s.f || gsVar.t.f || E1(x1);
        }
        return false;
    }

    public final void c2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (t2() || B2() == null || x1 == null || TextUtils.isEmpty(x1.slug)) {
            return;
        }
        u25 u25Var = new u25();
        u25Var.a = ki6.M0(2131749851, null);
        u25Var.b = true;
        u25Var.e = new o2b(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        w25 w25Var = new w25(context, i, false, zk0.a(i).b(), null, u25Var, this.H0);
        w25[] w25VarArr = {w25Var};
        w25Var.show();
    }

    public final boolean d1() {
        TL_stars.TL_starGiftUnique x1 = x1();
        return (!this.d2 || !this.E2 || this.D2 == null || x1 == null || x1.resell_amount == null || w1() != ilc.h(this.a).e() || A1(this.a, x1) || E1(x1)) ? false : true;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.J3;
        r4b r4bVar = this.W1;
        if (i != i3) {
            if (i == uv7.e4) {
                r4bVar.setInWallet(this.d3 == null && this.a3 == null && u2(x1()));
                return;
            }
            return;
        }
        if (this.A2 == ((x6b) objArr[1])) {
            t3b t3bVar = r4bVar.N;
            if (t3bVar == null || !t3bVar.j0) {
                z2();
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        if (this.W2.c(4) && this.W1.N.j0) {
            return;
        }
        im9 im9Var = this.R2;
        if (im9Var != null) {
            im9Var.b();
            this.R2 = null;
        }
        e41.h(this.c);
        g4b g4bVar = this.J2;
        if (g4bVar != null) {
            g4bVar.a();
        }
        super.dismiss();
    }

    public final void e1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = ki6.M0(2131750215, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131750216, null);
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 != null && !TextUtils.isEmpty(x1.slug)) {
            alertDialog$Builder.j(ki6.M0(2131747447, null), new p2b(this, x1, (byte) 1));
        }
        ft8.z(null, 2131752564, alertDialog$Builder, null);
    }

    public final SpannableStringBuilder e2(TLRPC.Peer peer) {
        if (peer != null) {
            String q = si3.q(oj7.s1(this.a).b2(si3.n(peer)));
            if (!TextUtils.isEmpty(q)) {
                return bm.Q2(ki6.a0(null, null, 2131749991, o40.j("@", q)), -1, 0, new n1b(this, q, (byte) 6), null);
            }
        }
        return null;
    }

    public final void f1(long j, TL_stars.starGiftDepositPayload stargiftdepositpayload, long j2, u11 u11Var, w25 w25Var) {
        TL_wallet.nftItem B2 = B2();
        TL_stars.TL_starGiftUnique x1 = x1();
        if (B2 == null || x1 == null || TextUtils.isEmpty(x1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.a3 != null;
        String o1 = o1();
        u11Var.d();
        b2b b2bVar = new b2b(this, j2, u11Var, j, x1, B2, w25Var, z, o1);
        if (stargiftdepositpayload != null) {
            b2bVar.a(stargiftdepositpayload);
            return;
        }
        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
        depositstargift.peer = oj7.s1(this.a).j1(j);
        depositstargift.slug = x1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(depositstargift, new tc(b), new wv0((Object) this, (Object) u11Var, (Object) w25Var, (Object) b2bVar, (byte) 16));
    }

    public final SpannableStringBuilder f2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return e2(starGift.released_by);
    }

    public final void g1(long j, cnc cncVar) {
        TLRPC.Message message;
        long n;
        long j2;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 != null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null || !(savedStarGift.gift instanceof TL_stars.TL_starGiftUnique)) {
                db7 db7Var = this.B2;
                if (db7Var == null || (message = db7Var.k) == null) {
                    return;
                }
                TLRPC.MessageAction messageAction = message.action;
                if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                    return;
                }
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                n = si3.n(tL_messageActionStarGiftUnique.gift.owner_id);
                j2 = tL_messageActionStarGiftUnique.transfer_stars;
            } else {
                j2 = savedStarGift.transfer_stars;
                n = this.O1;
            }
            long j3 = n;
            if (j2 <= 0) {
                TL_stars.transferStarGift transferstargift = new TL_stars.transferStarGift();
                transferstargift.stargift = q1;
                transferstargift.to_id = oj7.s1(this.a).j1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(transferstargift, new xv6(this, cncVar, j, j3, (byte) 2));
                return;
            }
            g7b v = g7b.v(this.a, false);
            if (!v.e) {
                v.o(new ea9((Object) this, (Object) v, j, (Object) cncVar, (byte) 3));
                return;
            }
            TLRPC.TL_inputInvoiceStarGiftTransfer tL_inputInvoiceStarGiftTransfer = new TLRPC.TL_inputInvoiceStarGiftTransfer();
            tL_inputInvoiceStarGiftTransfer.stargift = q1;
            tL_inputInvoiceStarGiftTransfer.to_id = oj7.s1(this.a).j1(j);
            TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
            tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftTransfer;
            JSONObject u = fy0.u(this.H0, false);
            if (u != null) {
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_payments_getPaymentForm.theme_params = tL_dataJSON;
                tL_dataJSON.data = u.toString();
                tL_payments_getPaymentForm.flags |= 1;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new ng5(this, tL_inputInvoiceStarGiftTransfer, j, j3, cncVar));
        }
    }

    public final void h1() {
        TL_stars.InputSavedStarGift q1;
        long j;
        o61 o61Var = this.b2;
        if (o61Var.R || (q1 = q1()) == null) {
            return;
        }
        db7 db7Var = this.B2;
        String str = null;
        long j2 = 0;
        if (db7Var != null) {
            TLRPC.MessageAction messageAction = db7Var.k.action;
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGift)) {
                return;
            }
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
            j = tL_messageActionStarGift.upgrade_stars;
            if (j <= 0) {
                str = tL_messageActionStarGift.prepaid_upgrade_hash;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift == null) {
                return;
            }
            j = savedStarGift.upgrade_stars;
            if (j <= 0) {
                str = savedStarGift.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.q3 != null) {
            o61Var.setLoading(true);
            yi2 yi2Var = this.q2;
            if (j > 0) {
                TL_stars.upgradeStarGift upgradestargift = new TL_stars.upgradeStarGift();
                upgradestargift.keep_original_details = yi2Var.a.q;
                upgradestargift.stargift = q1;
                ConnectionsManager.getInstance(this.a).sendRequest(upgradestargift, new fs7(this, q1, (byte) 29));
                return;
            }
            int i = 0;
            g7b v = g7b.v(this.a, false);
            if (!v.e) {
                v.o(new dra((Object) this, (Object) v, (byte) 12));
                return;
            }
            TL_stars.TL_payments_sendStarsForm tL_payments_sendStarsForm = new TL_stars.TL_payments_sendStarsForm();
            tL_payments_sendStarsForm.form_id = this.q3.form_id;
            if (TextUtils.isEmpty(str)) {
                TLRPC.TL_inputInvoiceStarGiftUpgrade tL_inputInvoiceStarGiftUpgrade = new TLRPC.TL_inputInvoiceStarGiftUpgrade();
                tL_inputInvoiceStarGiftUpgrade.keep_original_details = yi2Var.a.q;
                tL_inputInvoiceStarGiftUpgrade.stargift = q1;
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftUpgrade;
            } else {
                TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade tL_inputInvoiceStarGiftPrepaidUpgrade = new TLRPC.TL_inputInvoiceStarGiftPrepaidUpgrade();
                tL_inputInvoiceStarGiftPrepaidUpgrade.hash = str;
                tL_inputInvoiceStarGiftPrepaidUpgrade.peer = oj7.s1(this.a).j1(this.O1);
                tL_payments_sendStarsForm.invoice = tL_inputInvoiceStarGiftPrepaidUpgrade;
            }
            ArrayList<TLRPC.TL_labeledPrice> arrayList = this.q3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j2 += tL_labeledPrice.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_sendStarsForm, new ou0((Object) this, (Object) str, (Object) q1, j2, (byte) 5));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:321:0x0377, code lost:
    
        if (D1(r58.a, si3.n(r7)) != false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0387, code lost:
    
        if (r46 > 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03d2, code lost:
    
        if (r44 == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x03d4, code lost:
    
        if (r31 == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x03d8, code lost:
    
        if (r28 <= 0) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x03da, code lost:
    
        r6 = null;
        r4 = ki6.a0(null, null, 2131750114, r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x03eb, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x03ef, code lost:
    
        if (r10 == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x03f1, code lost:
    
        if (r25 != false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x03f3, code lost:
    
        r4 = ki6.a0(null, null, 2131750092, r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0400, code lost:
    
        if (r25 == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x0402, code lost:
    
        r4 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0407, code lost:
    
        r4 = ki6.K(r4, (int) r8, ',', r36);
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0415, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0405, code lost:
    
        r4 = "Gift2InfoOut";
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0418, code lost:
    
        if (r25 == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x041a, code lost:
    
        if (r40 == false) goto L200;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x041c, code lost:
    
        r4 = "Gift2InfoChannelConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0429, code lost:
    
        r4 = ki6.H(',', r4, (int) r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x041f, code lost:
    
        r4 = "Gift2InfoConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0422, code lost:
    
        if (r40 == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0424, code lost:
    
        r4 = "Gift2Info3Channel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0427, code lost:
    
        r4 = "Gift2Info3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x03d0, code lost:
    
        if (r5 > 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00db, code lost:
    
        if (r5.id != r11.id) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0893  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0965  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x08c8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x07ee  */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17, types: [ip2[], k61[], otb[]] */
    /* JADX WARN: Type inference failed for: r13v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h2(db7 db7Var, y6b y6bVar) {
        boolean z;
        TL_stars.StarGift starGift;
        TLRPC.Peer peer;
        TLRPC.Peer peer2;
        long j;
        long j2;
        int i;
        boolean z2;
        boolean z3;
        TLRPC.Peer peer3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String a0;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        int i2;
        TLRPC.TL_textWithEntities tL_textWithEntities4;
        String M0;
        String str2;
        String str3;
        String str4;
        char c;
        CharSequence charSequence;
        int i3;
        CharSequence concat;
        int i4;
        ptb ptbVar;
        TL_stars.StarGift starGift2;
        TLRPC.TL_textWithEntities tL_textWithEntities5;
        String str5;
        boolean z9;
        int i5;
        boolean z10;
        TL_stars.StarGift starGift3;
        TLRPC.Document document;
        boolean z11;
        boolean z12;
        boolean z13;
        int i6;
        CharSequence charSequence2;
        String M02;
        ?? r13;
        CharSequence charSequence3;
        String str6;
        String M03;
        g4b g4bVar;
        String str7;
        String str8;
        boolean z14;
        String M04;
        id6 id6Var;
        int i7;
        int i8;
        TLObject b2;
        boolean z15;
        boolean z16;
        g4b g4bVar2;
        TL_stars.InputSavedStarGift q1;
        if (db7Var == null || db7Var.k == null) {
            return;
        }
        boolean z17 = false;
        this.y2 = false;
        TLRPC.TL_textWithEntities tL_textWithEntities6 = null;
        this.z2 = null;
        this.B2 = db7Var;
        this.A2 = y6bVar;
        this.V1.set(db7Var);
        long e = ilc.h(this.a).e();
        boolean z18 = db7.B0(db7Var.k) == e;
        TLRPC.MessageAction messageAction = db7Var.k.action;
        boolean z19 = messageAction instanceof TLRPC.TL_messageActionStarGift;
        byte b = 3;
        r4b r4bVar = this.W1;
        o61 o61Var = this.b2;
        if (!z19) {
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return;
            }
            if (!(((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift instanceof TL_stars.TL_starGift)) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
                if (tL_messageActionStarGiftUnique.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (tL_messageActionStarGiftUnique.name_hidden) {
                        b2 = null;
                    } else {
                        oj7 s1 = oj7.s1(this.a);
                        TLRPC.Peer peer4 = tL_messageActionStarGiftUnique.from_id;
                        b2 = s1.b2(peer4 != null ? si3.n(peer4) : db7Var.a1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_messageActionStarGiftUnique.gift;
                    boolean z20 = tL_messageActionStarGiftUnique.refunded;
                    k2(tL_starGiftUnique, z20, b2, tL_messageActionStarGiftUnique.message);
                    z11 = tL_messageActionStarGiftUnique.saved;
                    TL_stars.StarGift starGift4 = tL_messageActionStarGiftUnique.gift;
                    boolean z21 = (tL_messageActionStarGiftUnique.upgrade ^ true) == db7Var.Q3();
                    if (db7.B0(db7Var.k) == e) {
                        z21 = false;
                    }
                    if (!this.H2 && !this.I2 && this.B2 != null && (q1 = q1()) != null) {
                        this.H2 = true;
                        g7b.v(this.a, false).J(q1, new g1b(this, b));
                    }
                    if (this.K2 || (g4bVar2 = this.J2) == null || !g4bVar2.o || (r5 = g4bVar2.l) == null) {
                        z15 = z21;
                        z16 = z20;
                    } else {
                        z15 = z21;
                        if (starGift4 != null) {
                            z16 = z20;
                        } else {
                            z16 = z20;
                        }
                        g4bVar2.a();
                        this.J2 = null;
                        r4bVar.b.setAlpha(1.0f);
                        r4bVar.c.setAlpha(0.0f);
                    }
                    z3 = false;
                    peer3 = null;
                    z7 = z18;
                    starGift2 = starGift4;
                    z13 = z15;
                    z12 = z16;
                    z9 = true;
                    str5 = null;
                    if (this.j3) {
                        o61Var.setFilled(z9);
                        o61Var.i(ki6.M0(2131749731, str5), false, z9);
                        o61Var.setOnClickListener(new b1b(this, (byte) 19));
                    }
                    if (starGift2 != null) {
                        str7 = null;
                        str8 = null;
                    } else {
                        str7 = starGift2.owner_address;
                        str8 = starGift2.gift_address;
                    }
                    z14 = starGift2 == null && starGift2.host_id != null;
                    id6 id6Var2 = this.Y1;
                    if (!z12) {
                        id6Var2.setVisibility(0);
                        id6Var2.setText(ki6.M0(2131749993, null));
                        izb.X(id6Var2, gyb.k7, this.H0);
                    } else if (z14 && !TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                        id6Var2.setVisibility(0);
                        id6Var2.setText(bm.H2(bm.Q2(ki6.M0(2131750130, null), -1, 0, new n1b(this, str8, (byte) 2), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                        izb.X(id6Var2, gyb.k5, this.H0);
                    } else if (TextUtils.isEmpty(str7) && TextUtils.isEmpty(str8) && z17 && !z7) {
                        id6Var2.setVisibility(0);
                        if (z13) {
                            M04 = ki6.a0(null, null, (tL_textWithEntities6 == null || TextUtils.isEmpty(tL_textWithEntities6.text)) ? 2131750036 : 2131750035, si3.s(db7.B0(db7Var.k)));
                        } else {
                            M04 = ki6.M0((tL_textWithEntities6 == null || TextUtils.isEmpty(tL_textWithEntities6.text)) ? 2131750129 : 2131750128, null);
                        }
                        id6Var2.setText(M04);
                        izb.X(id6Var2, gyb.k5, this.H0);
                    } else {
                        id6Var2.setVisibility(8);
                    }
                    id6Var = this.a2;
                    if (z14 && !TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                        id6Var.setVisibility(0);
                        id6Var.setText(bm.H2(bm.Q2(ki6.M0(2131750130, null), -1, 0, new n1b(this, str8, (byte) 3), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                    } else if (z3 && !z12 && starGift2 != null && C1(this.a, m1()) && peer3 == null) {
                        id6Var.setVisibility(0);
                        byte b3 = 12;
                        if (m1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z11) {
                                i7 = 0;
                                i8 = 2131750003;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i7 = 0;
                                spannableStringBuilder.setSpan(new ip2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i8 = 2131750006;
                            }
                            spannableStringBuilder.append((CharSequence) bm.Q2(ki6.M0(i8, null), -1, i7, new d1b(this, b3), null));
                            id6Var.setText(bm.H2(spannableStringBuilder, true, bm.M(2.6666667f), bm.M(0.66f)));
                        } else {
                            id6Var.setText(bm.H2(bm.Q2(ki6.M0(z11 ? 2131750202 : 2131750203, null), -1, 0, new d1b(this, b3), null), true, bm.M(2.6666667f), bm.M(0.66f)));
                        }
                    } else {
                        id6Var.setVisibility(8);
                    }
                    if (this.Z2) {
                        w2(0, false, null);
                        this.i1.m0(1);
                        this.Z2 = false;
                    }
                    this.k1.setTitle(this.Q2);
                    z2();
                }
                return;
            }
        }
        byte b4 = 2;
        if (!this.K2 && (g4bVar = this.J2) != null && g4bVar.o && g4bVar.l != null) {
            g4bVar.a();
            this.J2 = null;
            r4bVar.b.setVisibility(0);
            r4bVar.c.setVisibility(4);
        }
        boolean Q3 = db7Var.Q3();
        if (z18) {
            Q3 = false;
        }
        TLRPC.Message message = db7Var.k;
        int i9 = message.date;
        TLRPC.MessageAction messageAction2 = message.action;
        if (messageAction2 instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction2;
            boolean z22 = tL_messageActionStarGift.converted;
            boolean z23 = tL_messageActionStarGift.saved;
            boolean z24 = tL_messageActionStarGift.refunded;
            boolean z25 = tL_messageActionStarGift.name_hidden;
            TL_stars.StarGift starGift5 = tL_messageActionStarGift.gift;
            boolean z26 = tL_messageActionStarGift.can_upgrade;
            long j3 = tL_messageActionStarGift.convert_stars;
            j2 = tL_messageActionStarGift.upgrade_stars;
            TLRPC.TL_textWithEntities tL_textWithEntities7 = tL_messageActionStarGift.message;
            TLRPC.Peer peer5 = tL_messageActionStarGift.from_id;
            tL_textWithEntities = tL_textWithEntities7;
            TLRPC.Peer peer6 = tL_messageActionStarGift.peer;
            z5 = tL_messageActionStarGift.prepaid_upgrade;
            str = tL_messageActionStarGift.prepaid_upgrade_hash;
            TLRPC.Peer peer7 = tL_messageActionStarGift.auction_acquired ? tL_messageActionStarGift.to_id : null;
            peer2 = peer5;
            peer = peer6;
            z4 = z26;
            z3 = z22;
            starGift = starGift5;
            z2 = z25;
            z6 = z23;
            i = tL_messageActionStarGift.gift_num;
            peer3 = peer7;
            z = z24;
            j = j3;
        } else {
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction2;
            boolean z27 = tL_messageActionStarGiftUnique2.saved;
            boolean z28 = tL_messageActionStarGiftUnique2.refunded;
            TL_stars.StarGift starGift6 = tL_messageActionStarGiftUnique2.gift;
            TLRPC.Peer peer8 = tL_messageActionStarGiftUnique2.from_id;
            z = z28;
            starGift = starGift6;
            peer = tL_messageActionStarGiftUnique2.peer;
            peer2 = peer8;
            j = 0;
            j2 = 0;
            i = 0;
            z2 = false;
            z3 = false;
            peer3 = null;
            tL_textWithEntities = null;
            z4 = false;
            z5 = false;
            str = null;
            z6 = z27;
        }
        long j4 = this.O1;
        String s = si3.s(j4);
        boolean v = wlc.v(oj7.s1(this.a).X1(Long.valueOf(j4)));
        boolean z29 = peer != null && si3.n(peer) < 0;
        boolean F1 = F1(this.a, x1());
        r1();
        r4bVar.f(starGift, false, false, F1);
        r4bVar.setShowOptions(b1());
        if (z18) {
            if (i == 0 || starGift.title == null) {
                z7 = z18;
                z8 = Q3;
                str6 = null;
                M03 = ki6.M0(2131749877, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z7 = z18;
                sb.append(starGift.title);
                sb.append(" #");
                z8 = Q3;
                M03 = g37.m(i, ',', sb);
                str6 = null;
            }
            this.Q2 = M03;
            CharSequence charSequence4 = str6;
            if (!z) {
                if (z4) {
                    charSequence4 = bm.V2(ki6.M0(2131749934, str6));
                } else if (j > 0) {
                    charSequence4 = bm.V2(ki6.H(',', z3 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = bm.V2(ki6.M0(2131749941, null));
                }
            }
            r4bVar.i(0, M03, charSequence4, f2(starGift));
        } else {
            z7 = z18;
            z8 = Q3;
            if (!z29 || this.y2) {
                if ((z8 || z4) && j2 > 0) {
                    String M05 = ki6.M0(z8 ? 2131749874 : 2131749878, null);
                    this.Q2 = M05;
                    if (z) {
                        a0 = null;
                    } else if (z8) {
                        tL_textWithEntities2 = tL_textWithEntities;
                        a0 = ki6.a0(null, null, 2131750098, s);
                        r4bVar.i(0, M05, a0, f2(starGift));
                        tL_textWithEntities3 = tL_textWithEntities2;
                        i2 = i9;
                    } else {
                        a0 = ki6.M0(2131750097, null);
                    }
                    tL_textWithEntities2 = tL_textWithEntities;
                    r4bVar.i(0, M05, a0, f2(starGift));
                    tL_textWithEntities3 = tL_textWithEntities2;
                    i2 = i9;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities8 = tL_textWithEntities;
                    if (i == 0 || starGift.title == null) {
                        tL_textWithEntities4 = tL_textWithEntities8;
                        M0 = ki6.M0(z8 ? 2131749874 : 2131749878, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        tL_textWithEntities4 = tL_textWithEntities8;
                        M0 = g37.m(i, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z) {
                        tL_textWithEntities3 = tL_textWithEntities4;
                        i2 = i9;
                        concat = null;
                        i3 = 0;
                        str2 = M0;
                    } else {
                        if (v || q1() == null) {
                            tL_textWithEntities3 = tL_textWithEntities4;
                        } else {
                            db7 db7Var2 = this.B2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (db7Var2 != null) {
                                TLRPC.MessageAction messageAction3 = db7Var2.k.action;
                                tL_textWithEntities3 = tL_textWithEntities4;
                                if (messageAction3 instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction3;
                                    boolean z30 = tL_messageActionStarGift2.peer != null;
                                    db7Var2.Q3();
                                    db7.B0(this.B2.k);
                                    ilc.h(this.a).e();
                                    boolean z31 = z30;
                                    i2 = i9;
                                    int g = ((int) oj7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.B2.k.date);
                                    if (z31) {
                                        TLRPC.Peer peer9 = tL_messageActionStarGift2.peer;
                                        if (peer9 != null) {
                                            i4 = g;
                                            str2 = M0;
                                        }
                                        str2 = M0;
                                        if (z8) {
                                            str3 = null;
                                            str4 = ki6.M0(!z6 ? z29 ? 2131750122 : 2131750127 : z29 ? 2131750121 : 2131750126, null);
                                        } else {
                                            str4 = ki6.a0(null, null, (!z4 || j2 <= 0) ? 2131750115 : 2131750114, s);
                                            str3 = null;
                                        }
                                    } else {
                                        i4 = g;
                                        str2 = M0;
                                    }
                                    if (!tL_messageActionStarGift2.converted) {
                                        if (tL_messageActionStarGift2.convert_stars > 0) {
                                        }
                                    }
                                    if (z8) {
                                    }
                                }
                            } else {
                                tL_textWithEntities3 = tL_textWithEntities4;
                                i2 = i9;
                                str2 = M0;
                                TL_stars.SavedStarGift savedStarGift = this.z2;
                                if (savedStarGift != null) {
                                    int g2 = ((int) oj7.s1(this.a).n4.E3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
                                    if (D1(this.a, j4)) {
                                        int i10 = this.z2.flags;
                                        if (((j4 < 0 ? 2048 : 8) & i10) != 0) {
                                            if ((i10 & 16) != 0) {
                                                if ((i10 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (z8) {
                                }
                            }
                            SpannableStringBuilder V2 = bm.V2(str4);
                            if (v && Z0()) {
                                c = 1;
                                charSequence = bm.G2(bm.S2(ki6.M0(2131750059, str3).replace(' ', (char) 160), new d1b(this, (byte) 7)), true);
                            } else {
                                c = 1;
                                charSequence = "";
                            }
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            i3 = 0;
                            charSequenceArr[0] = V2;
                            charSequenceArr[c] = " ";
                            charSequenceArr[2] = charSequence;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        i2 = i9;
                        str2 = M0;
                        if (z8) {
                        }
                        SpannableStringBuilder V22 = bm.V2(str4);
                        if (v) {
                        }
                        c = 1;
                        charSequence = "";
                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                        i3 = 0;
                        charSequenceArr2[0] = V22;
                        charSequenceArr2[c] = " ";
                        charSequenceArr2[2] = charSequence;
                        concat = TextUtils.concat(charSequenceArr2);
                    }
                    r4bVar.i(i3, str2, concat, f2(starGift));
                }
                ptbVar = this.Z1;
                ptbVar.removeAllViews();
                long n = peer2 == null ? si3.n(peer2) : z8 ? e : j4;
                if (peer == null) {
                    j4 = si3.n(peer);
                } else if (!z8) {
                    j4 = e;
                }
                TLRPC.User X1 = oj7.s1(this.a).X1(Long.valueOf(n));
                if (peer3 == null) {
                    long n2 = si3.n(peer3);
                    this.Z1.n(ki6.M0(2131749873, null), this.a, n2, new f1b(this, n2, (byte) 4), null, z29 ? null : new f1b(this, n2, (byte) 5));
                    starGift2 = starGift;
                } else {
                    if (n != e || z5 || z29) {
                        starGift2 = starGift;
                        this.Z1.n(ki6.M0(2131750142, null), this.a, n, new f1b(this, n, (byte) 7), (n == e || n == 2666000 || wlc.z(X1) || v || z29) ? null : ki6.M0(2131750233, null), z29 ? null : new f1b(this, n, (byte) 8));
                    } else {
                        starGift2 = starGift;
                    }
                    if (j4 != e || z29) {
                        this.Z1.n(ki6.M0(2131749873, null), this.a, j4, new f1b(this, j4, (byte) 9), null, z29 ? null : new f1b(this, j4, (byte) 10));
                    }
                }
                ptbVar.h(i2, ki6.M0(2131744520, null));
                if (starGift2.stars > 0) {
                    String M06 = ki6.M0(2131749784, null);
                    String concat2 = "⭐️ ".concat(ki6.E(starGift2.stars + j2, ','));
                    if (!Z0() || z) {
                        r13 = 0;
                        charSequence3 = "";
                    } else {
                        r13 = 0;
                        charSequence3 = l61.b(ki6.H(',', "Gift2ButtonSell", (int) j), new d1b(this, (byte) 14), this.H0, null);
                    }
                    ptbVar.g(M06, m9b.c1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r13), r13, r13);
                }
                if (starGift2.limited && !z) {
                    m9b.D0(ptbVar, this.a, starGift2, this.H0);
                }
                tL_textWithEntities5 = tL_textWithEntities3;
                if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities5.text) && !z) {
                    ptbVar.c(tL_textWithEntities5.text, tL_textWithEntities5.entities);
                }
                if (z8 && z4 && !z) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                    ip2 ip2Var = this.Y2;
                    if (ip2Var == null) {
                        i6 = 0;
                        ip2Var = new ip2(0, new s4b(o61Var, gyb.u0(gyb.xi, this.H0)));
                        this.Y2 = ip2Var;
                    } else {
                        i6 = 0;
                    }
                    spannableStringBuilder2.setSpan(ip2Var, i6, 1, 33);
                    if (j2 > 0) {
                        charSequence2 = null;
                        M02 = ki6.M0(2131749812, null);
                    } else {
                        charSequence2 = null;
                        M02 = ki6.M0(2131749811, null);
                    }
                    spannableStringBuilder2.append((CharSequence) M02);
                    o61Var.setFilled(true);
                    o61Var.i(spannableStringBuilder2, !this.Z2, true);
                    o61Var.g(charSequence2, !this.Z2);
                    o61Var.setOnClickListener(new b1b(this, (byte) 21));
                } else {
                    if (this.l2 || this.Q1 == null || this.A2 == null || s1() < 0 || this.A2.b(s1()) < 0) {
                        if ((starGift2 instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                            str5 = null;
                            z9 = true;
                            o61Var.setFilled(true);
                            o61Var.i(ki6.M0(2131747473, null), !this.Z2, true);
                            o61Var.g(null, !this.Z2);
                            o61Var.setOnClickListener(new b1b(this, (byte) 18));
                        } else {
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                            ip2 ip2Var2 = this.Y2;
                            if (ip2Var2 == null) {
                                i5 = 0;
                                ip2Var2 = new ip2(0, new s4b(o61Var, gyb.u0(gyb.xi, this.H0)));
                                this.Y2 = ip2Var2;
                            } else {
                                i5 = 0;
                            }
                            z9 = true;
                            spannableStringBuilder3.setSpan(ip2Var2, i5, 1, 33);
                            str5 = null;
                            spannableStringBuilder3.append((CharSequence) ki6.M0(2131750140, null));
                            o61Var.setFilled(true);
                            o61Var.i(spannableStringBuilder3, !this.Z2, true);
                            o61Var.g(null, !this.Z2);
                            o61Var.setOnClickListener(new b1b(this, (byte) 17));
                        }
                        tL_textWithEntities6 = tL_textWithEntities5;
                        z11 = z6;
                        z17 = z2;
                        z12 = z;
                        z13 = z8;
                        if (this.j3) {
                        }
                        if (starGift2 != null) {
                        }
                        if (starGift2 == null) {
                        }
                        id6 id6Var22 = this.Y1;
                        if (!z12) {
                        }
                        id6Var = this.a2;
                        if (z14) {
                        }
                        if (z3) {
                        }
                        id6Var.setVisibility(8);
                        if (this.Z2) {
                        }
                        this.k1.setTitle(this.Q2);
                        z2();
                    }
                    o61Var.setFilled(false);
                    int b5 = this.A2.b(s1());
                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                    spannableStringBuilder4.append((CharSequence) ki6.M0(2131749792, null));
                    Object obj = this.A2.get(b5);
                    if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                        z10 = true;
                    } else {
                        spannableStringBuilder4.append((CharSequence) " e");
                        z10 = true;
                        spannableStringBuilder4.setSpan(new bn(document, o61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                    }
                    o61Var.i(spannableStringBuilder4, this.Z2 ^ z10, z10);
                    o61Var.g(null, this.Z2 ^ z10);
                    o61Var.setOnClickListener(new c1b(this, b5, b4));
                }
                str5 = null;
                z9 = true;
                tL_textWithEntities6 = tL_textWithEntities5;
                z11 = z6;
                z17 = z2;
                z12 = z;
                z13 = z8;
                if (this.j3) {
                }
                if (starGift2 != null) {
                }
                if (starGift2 == null) {
                }
                id6 id6Var222 = this.Y1;
                if (!z12) {
                }
                id6Var = this.a2;
                if (z14) {
                }
                if (z3) {
                }
                id6Var.setVisibility(8);
                if (this.Z2) {
                }
                this.k1.setTitle(this.Q2);
                z2();
            }
            r4bVar.i(0, ki6.M0(2131749879, null), null, f2(starGift));
        }
        i2 = i9;
        tL_textWithEntities3 = tL_textWithEntities;
        ptbVar = this.Z1;
        ptbVar.removeAllViews();
        if (peer2 == null) {
        }
        if (peer == null) {
        }
        TLRPC.User X12 = oj7.s1(this.a).X1(Long.valueOf(n));
        if (peer3 == null) {
        }
        ptbVar.h(i2, ki6.M0(2131744520, null));
        if (starGift2.stars > 0) {
        }
        if (starGift2.limited) {
            m9b.D0(ptbVar, this.a, starGift2, this.H0);
        }
        tL_textWithEntities5 = tL_textWithEntities3;
        if (tL_textWithEntities3 != null) {
            ptbVar.c(tL_textWithEntities5.text, tL_textWithEntities5.entities);
        }
        if (z8) {
        }
        if (this.l2) {
        }
        if (starGift2 instanceof TL_stars.TL_starGift) {
        }
        str5 = null;
        z9 = true;
        o61Var.setFilled(true);
        o61Var.i(ki6.M0(2131747473, null), !this.Z2, true);
        o61Var.g(null, !this.Z2);
        o61Var.setOnClickListener(new b1b(this, (byte) 18));
        tL_textWithEntities6 = tL_textWithEntities5;
        z11 = z6;
        z17 = z2;
        z12 = z;
        z13 = z8;
        if (this.j3) {
        }
        if (starGift2 != null) {
        }
        if (starGift2 == null) {
        }
        id6 id6Var2222 = this.Y1;
        if (!z12) {
        }
        id6Var = this.a2;
        if (z14) {
        }
        if (z3) {
        }
        id6Var.setVisibility(8);
        if (this.Z2) {
        }
        this.k1.setTitle(this.Q2);
        z2();
    }

    public final void i2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, y6b y6bVar) {
        float f;
        g4b g4bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.C2 = str;
        this.D2 = tL_starGiftUnique;
        this.A2 = y6bVar;
        byte b = 1;
        byte b2 = 0;
        this.E2 = (this.d3 != null || tL_starGiftUnique.resell_amount == null || C1(this.a, si3.n(tL_starGiftUnique.owner_id)) || A1(this.a, tL_starGiftUnique) || E1(tL_starGiftUnique)) ? false : true;
        if (!this.K2 && (g4bVar = this.J2) != null && g4bVar.o && (tL_starGiftUnique2 = g4bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            g4bVar.a();
            this.J2 = null;
            r4b r4bVar = this.W1;
            r4bVar.b.setAlpha(1.0f);
            r4bVar.c.setAlpha(0.0f);
        }
        this.V1.b(this.a, this.z2);
        k2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.d3;
        id6 id6Var = this.Y1;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            id6Var.setVisibility(8);
        } else {
            f = 0.66f;
            id6Var.setText(bm.H2(bm.Q2(ki6.M0(2131750130, null), -1, 0, new n1b(this, str3, b2), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            id6Var.setVisibility(0);
            izb.X(id6Var, gyb.k5, this.H0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.d3;
        id6 id6Var2 = this.a2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            id6Var2.setVisibility(8);
        } else {
            id6Var2.setText(bm.H2(bm.Q2(ki6.M0(2131750130, null), -1, 0, new n1b(this, str3, b), null), true, bm.M(2.6666667f), bm.M(f)));
            id6Var2.setVisibility(0);
        }
        A2();
        if (this.E2) {
            l2(tL_starGiftUnique);
            this.b2.setOnClickListener(new b1b(this, (byte) 15));
        }
        boolean d1 = d1();
        o61 o61Var = this.c2;
        if ((o61Var.getVisibility() == 0) != d1) {
            o61Var.setVisibility(d1 ? 0 : 8);
            d3b d3bVar = this.X1;
            d3bVar.setPadding(d3bVar.getPaddingLeft(), d3bVar.getPaddingTop(), d3bVar.getPaddingRight(), bm.M(d1 ? 124.0f : 68.0f));
        }
        if (this.Z2) {
            w2(0, false, null);
            this.i1.m0(1);
            this.Z2 = false;
        }
        z2();
    }

    @Override // vy0, jh0
    public m41 j() {
        return new m41(this.j2, this.H0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ed A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0479 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0312  */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [ip2[], k61[], otb[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v49 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, ptb] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [v4b, vy0, wz0] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, o61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j2(TL_stars.SavedStarGift savedStarGift, y6b y6bVar) {
        long j;
        int i;
        String M0;
        int i2;
        CharSequence charSequence;
        String str;
        String a0;
        int i3;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        TL_stars.StarGift starGift;
        ?? r13;
        SpannableString spannableString;
        TL_stars.StarGift starGift2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z2;
        ?? r7;
        int i4;
        boolean z3;
        TL_stars.StarGift starGift3;
        TLRPC.Document document;
        String str2;
        String str3;
        boolean z4;
        int i5;
        CharSequence charSequence2;
        String M02;
        String str4;
        String M03;
        TL_stars.StarGift starGift4;
        float f;
        float f2;
        ?? r14;
        boolean z5;
        g4b g4bVar;
        if (savedStarGift == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.O1;
        this.y2 = C1(i6, j2);
        this.z2 = savedStarGift;
        this.A2 = y6bVar;
        this.B2 = null;
        boolean z6 = this.K2;
        r4b r4bVar = this.W1;
        if (!z6 && (g4bVar = this.J2) != null && g4bVar.o && g4bVar.l != null) {
            g4bVar.a();
            this.J2 = null;
            r4bVar.b.setVisibility(0);
            r4bVar.c.setVisibility(4);
        }
        this.V1.b(this.a, savedStarGift);
        String s = si3.s(j2);
        long n = si3.n(savedStarGift.from_id);
        boolean v = wlc.v(oj7.s1(this.a).X1(Long.valueOf(n)));
        int g = ((int) oj7.s1(this.a).n4.E3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - savedStarGift.date);
        long e = ilc.h(this.a).e();
        if ((savedStarGift.flags & 2) == 0) {
            n = 2666000;
        }
        int i7 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        boolean z7 = i7 < 0;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = savedStarGift.message;
        boolean z8 = savedStarGift.refunded;
        TL_stars.StarGift starGift5 = savedStarGift.gift;
        if (starGift5 instanceof TL_stars.TL_starGiftUnique) {
            str2 = starGift5.owner_address;
            str3 = starGift5.gift_address;
            z4 = starGift5.host_id != null;
            k2((TL_stars.TL_starGiftUnique) starGift5, z8, !savedStarGift.name_hidden ? oj7.s1(this.a).b2(si3.n(savedStarGift.from_id)) : null, savedStarGift.message);
            i = i7;
        } else {
            boolean z9 = this.y2 && e == n && i7 >= 0;
            boolean F1 = F1(this.a, x1());
            r1();
            r4bVar.f(starGift5, false, false, F1);
            r4bVar.setShowOptions(b1());
            ?? r2 = this.Z1;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (savedStarGift.gift_num == 0 || (starGift4 = savedStarGift.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = ki6.M0(2131749877, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(savedStarGift.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = g37.m(savedStarGift.gift_num, ',', sb);
                    str4 = null;
                }
                this.Q2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (savedStarGift.can_upgrade) {
                        charSequence3 = bm.V2(ki6.M0(2131749934, str4));
                    } else {
                        long j3 = savedStarGift.convert_stars;
                        charSequence3 = j3 > 0 ? bm.V2(ki6.H(',', "Gift2SelfInfoConvert", (int) j3)) : bm.V2(ki6.M0(2131749941, null));
                    }
                }
                r4bVar.i(0, M03, charSequence3, f2(savedStarGift.gift));
            } else {
                j = e;
                if (!z7 || this.y2) {
                    boolean z10 = this.y2;
                    if (!z10 || savedStarGift.can_upgrade) {
                        i = i7;
                        if (savedStarGift.upgrade_stars > 0) {
                            String M04 = ki6.M0(z10 ? 2131749878 : 2131749879, null);
                            this.Q2 = M04;
                            r4bVar.i(0, M04, z8 ? null : this.y2 ? ki6.M0(2131750097, null) : null, f2(savedStarGift.gift));
                            if (j == n || z7) {
                                this.Z1.n(ki6.M0(2131750142, null), this.a, n, new f1b(this, n, (byte) 11), (n != j || n == 2666000 || v || wlc.z(oj7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : ki6.M0(2131750233, null), new f1b(this, n, (byte) 12));
                            }
                            r2.g(ki6.M0(2131744520, null), ki6.a0(null, null, 2131742240, ki6.D0().r0().format(new Date(savedStarGift.date * 1000)), ki6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                            String M05 = ki6.M0(2131749784, null);
                            String concat = "⭐️ ".concat(ki6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                            if (Z0() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = l61.b(ki6.H(',', "Gift2ButtonSell", (int) savedStarGift.convert_stars), new d1b(this, (byte) 14), this.H0, null);
                            }
                            r2.g(M05, m9b.c1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = savedStarGift.gift;
                            if (starGift2.limited && !z8) {
                                m9b.D0(r2, this.a, starGift2, this.H0);
                            }
                            tL_textWithEntities = savedStarGift.message;
                            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !z8) {
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = savedStarGift.message;
                                r2.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            z2 = this.y2;
                            r7 = this.b2;
                            if (!z2 && savedStarGift.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                ip2 ip2Var = this.Y2;
                                if (ip2Var == null) {
                                    i5 = 0;
                                    ip2Var = new ip2(0, new s4b(r7, gyb.u0(gyb.xi, this.H0)));
                                    this.Y2 = ip2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(ip2Var, i5, 1, 33);
                                if (savedStarGift.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = ki6.M0(2131749812, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = ki6.M0(2131749811, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.Z2, true);
                                r7.g(charSequence2, !this.Z2);
                                r7.setOnClickListener(new m2b(this, (byte) 3));
                            } else if (!this.l2 && z2 && this.Q1 != null && this.A2 != null && s1() >= 0 && this.A2.b(s1()) >= 0) {
                                r7.setFilled(false);
                                int b = this.A2.b(s1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) ki6.M0(2131749792, null));
                                Object obj = this.A2.get(b);
                                if (!(obj instanceof TL_stars.SavedStarGift) || (starGift3 = ((TL_stars.SavedStarGift) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new bn(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.Z2 ^ z3, z3);
                                r7.g(null, this.Z2 ^ z3);
                                r7.setOnClickListener(new c1b(this, b, (byte) 3));
                            } else if ((savedStarGift.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(savedStarGift.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(ki6.M0(2131747473, null), !this.Z2, true);
                                r7.g(null, !this.Z2);
                                r7.setOnClickListener(new m2b(this, (byte) 5));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                ip2 ip2Var2 = this.Y2;
                                if (ip2Var2 == null) {
                                    i4 = 0;
                                    ip2Var2 = new ip2(0, new s4b(r7, gyb.u0(gyb.xi, this.H0)));
                                    this.Y2 = ip2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(ip2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) ki6.M0(2131750140, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.Z2, true);
                                r7.g(null, !this.Z2);
                                r7.setOnClickListener(new m2b(this, (byte) 4));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i7;
                    }
                    if (savedStarGift.gift_num == 0 || (starGift = savedStarGift.gift) == null || starGift.title == null) {
                        M0 = ki6.M0(z10 ? 2131749878 : 2131749879, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(savedStarGift.gift.title);
                        sb2.append(" #");
                        M0 = g37.m(savedStarGift.gift_num, ',', sb2);
                    }
                    this.Q2 = M0;
                    if (z8 || !this.y2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && Z0()) {
                            if (this.y2) {
                                a0 = ki6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) savedStarGift.convert_stars);
                            } else {
                                a0 = ki6.K("Gift2Info2Out", (int) savedStarGift.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.y2) {
                            if (savedStarGift.unsaved) {
                                i3 = z7 ? 2131750122 : 2131750127;
                                str = null;
                            } else {
                                str = null;
                                i3 = z7 ? 2131750121 : 2131750126;
                            }
                            a0 = ki6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = ki6.a0(null, null, (!savedStarGift.can_upgrade || savedStarGift.upgrade_stars <= 0) ? 2131750115 : 2131750114, s);
                        }
                        SpannableStringBuilder V2 = bm.V2(a0);
                        if (v || !Z0()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = bm.G2(bm.S2(ki6.M0(2131750059, str).replace(' ', (char) 160), new n2b(this, (byte) 4)), true);
                        }
                        boolean z11 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = V2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    r4bVar.i(i2, M0, charSequence, f2(savedStarGift.gift));
                    if (j == n) {
                    }
                    this.Z1.n(ki6.M0(2131750142, null), this.a, n, new f1b(this, n, (byte) 11), (n != j || n == 2666000 || v || wlc.z(oj7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : ki6.M0(2131750233, null), new f1b(this, n, (byte) 12));
                    r2.g(ki6.M0(2131744520, null), ki6.a0(null, null, 2131742240, ki6.D0().r0().format(new Date(savedStarGift.date * 1000)), ki6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
                    String M052 = ki6.M0(2131749784, null);
                    String concat2 = "⭐️ ".concat(ki6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
                    if (Z0()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, m9b.c1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = savedStarGift.gift;
                    if (starGift2.limited) {
                        m9b.D0(r2, this.a, starGift2, this.H0);
                    }
                    tL_textWithEntities = savedStarGift.message;
                    if (tL_textWithEntities != null) {
                        TLRPC.TL_textWithEntities tL_textWithEntities32 = savedStarGift.message;
                        r2.c(tL_textWithEntities32.text, tL_textWithEntities32.entities);
                    }
                    z2 = this.y2;
                    r7 = this.b2;
                    if (!z2) {
                    }
                    if (!this.l2) {
                    }
                    if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
                    }
                    r7.setFilled(true);
                    r7.i(ki6.M0(2131747473, null), !this.Z2, true);
                    r7.g(null, !this.Z2);
                    r7.setOnClickListener(new m2b(this, (byte) 5));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = ki6.M0(2131749879, null);
                    this.Q2 = M06;
                    r4bVar.i(0, M06, null, e2(savedStarGift.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.Z1.n(ki6.M0(2131750142, null), this.a, n, new f1b(this, n, (byte) 11), (n != j || n == 2666000 || v || wlc.z(oj7.s1(this.a).X1(Long.valueOf(n))) || z7) ? null : ki6.M0(2131750233, null), new f1b(this, n, (byte) 12));
            r2.g(ki6.M0(2131744520, null), ki6.a0(null, null, 2131742240, ki6.D0().r0().format(new Date(savedStarGift.date * 1000)), ki6.D0().o0().format(new Date(savedStarGift.date * 1000))), null, null);
            String M0522 = ki6.M0(2131749784, null);
            String concat22 = "⭐️ ".concat(ki6.E(savedStarGift.gift.stars + savedStarGift.upgrade_stars, ','));
            if (Z0()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, m9b.c1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
            starGift2 = savedStarGift.gift;
            if (starGift2.limited) {
            }
            tL_textWithEntities = savedStarGift.message;
            if (tL_textWithEntities != null) {
            }
            z2 = this.y2;
            r7 = this.b2;
            if (!z2) {
            }
            if (!this.l2) {
            }
            if (savedStarGift.gift instanceof TL_stars.TL_starGift) {
            }
            r7.setFilled(true);
            r7.i(ki6.M0(2131747473, null), !this.Z2, true);
            r7.g(null, !this.Z2);
            r7.setOnClickListener(new m2b(this, (byte) 5));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = savedStarGift.refunded;
        byte b2 = 8;
        id6 id6Var = this.Y1;
        if (z12) {
            id6Var.setVisibility(0);
            id6Var.setText(ki6.M0(2131749993, null));
            izb.X(id6Var, gyb.k7, this.H0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.y2 && (savedStarGift.gift instanceof TL_stars.TL_starGift) && savedStarGift.name_hidden) {
                id6Var.setVisibility(0);
                id6Var.setText(ki6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750129 : 2131750128, null));
                izb.X(id6Var, gyb.k5, this.H0);
            } else {
                id6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            id6Var.setText(bm.H2(bm.Q2(ki6.M0(2131750130, null), -1, 0, new n1b(this, str3, (byte) 7), null), true, bm.M(2.6666667f), bm.M(0.66f)));
            id6Var.setVisibility(0);
            izb.X(id6Var, gyb.k5, this.H0);
        }
        id6 id6Var2 = this.a2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            id6Var2.setText(bm.H2(bm.Q2(ki6.M0(2131750130, null), -1, 0, new n1b(this, str3, b2), null), true, bm.M(f2), bm.M(f)));
            id6Var2.setVisibility(0);
        } else if (this.y2 && C1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (savedStarGift.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new ip2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) bm.Q2(ki6.M0(!savedStarGift.unsaved ? 2131750003 : 2131750006, null), -1, 0, new d1b(this, (byte) 12), null));
                id6Var2.setText(bm.H2(spannableStringBuilder5, true, bm.M(f2), bm.M(f)));
                z5 = false;
            } else {
                z5 = false;
                id6Var2.setText(bm.H2(bm.Q2(ki6.M0(!savedStarGift.unsaved ? 2131750202 : 2131750203, null), -1, 0, new d1b(this, (byte) 12), null), true, bm.M(f2), bm.M(f)));
            }
            id6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            id6Var2.setVisibility(8);
        }
        if (this.Z2) {
            w2(r14, r14, null);
            this.i1.m0(1);
            this.Z2 = r14;
        }
        this.k1.setTitle(this.Q2);
        z2();
    }

    @Override // vy0
    public final void k0() {
        xm5 xm5Var = this.w3;
        if (xm5Var != null) {
            xm5Var.f(true);
            this.w3 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:370:0x0601, code lost:
    
        if (((org.telegram.tgnet.TLRPC.TL_messageActionStarGiftUnique) r7).drop_original_details_stars >= 0) goto L208;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0a57  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0b94  */
    /* JADX WARN: Removed duplicated region for block: B:295:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0a85  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0a49  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a2  */
    /* JADX WARN: Type inference failed for: r10v45, types: [int] */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.lang.String, k61[], otb[]] */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28, types: [java.lang.String, k61[], otb[]] */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v30, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.String, k61[], otb[]] */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r3v27, types: [android.view.ViewGroup, ptb] */
    /* JADX WARN: Type inference failed for: r4v65, types: [android.view.ViewGroup, android.widget.TableRow] */
    /* JADX WARN: Type inference failed for: r4v67, types: [android.view.ViewGroup, mtb] */
    /* JADX WARN: Type inference failed for: r4v69, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r7v28, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r7v46, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r7v64, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v17, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r9v34, types: [android.view.View, android.widget.TextView, nza] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        r4b r4bVar;
        int i;
        int i2;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        Class cls;
        ?? r12;
        ?? r14;
        ?? r10;
        TL_stars.starGiftAttributeOriginalDetails stargiftattributeoriginaldetails;
        float f;
        r4b r4bVar2;
        Class cls2;
        Class cls3;
        Class cls4;
        g4b g4bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        g4b g4bVar2;
        boolean z3;
        ?? r11;
        int i3;
        ?? r112;
        int i4;
        Object obj;
        Spannable spannable2;
        int i5;
        CharSequence V;
        CharSequence V2;
        boolean z4;
        CharSequence V3;
        boolean z5;
        TLRPC.Message message;
        db7 db7Var;
        final byte b;
        String str;
        int i6;
        TL_wallet.nftItem nftitem;
        String str2;
        TL_wallet.nftItem nftitem2;
        String str3;
        q3d q3dVar;
        g4b g4bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = si3.n(tL_starGiftUnique.owner_id);
        long n2 = si3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.Q2 = g37.m(tL_starGiftUnique.num, ',', sb);
        boolean z6 = this.K2;
        r4b r4bVar3 = this.W1;
        if (!z6 && (g4bVar3 = this.J2) != null && g4bVar3.o && (tL_starGiftUnique3 = g4bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            g4bVar3.a();
            this.J2 = null;
            r4bVar3.b.setAlpha(1.0f);
            r4bVar3.c.setAlpha(0.0f);
        } else if (z6 && this.J2 == null) {
            this.J2 = new g4b(r4bVar3);
        }
        boolean z7 = this.d3 == null;
        r4bVar3.setInWallet(z7 && this.a3 == null && u2(tL_starGiftUnique));
        TextPaint textPaint = r4bVar3.H;
        boolean z8 = z7 && D1(this.a, n);
        boolean z9 = z7 && D1(this.a, n2);
        boolean F1 = F1(this.a, x1());
        r1();
        r4bVar3.f(tL_starGiftUnique, z8, z9, F1);
        r4bVar3.setShowOptions(false);
        byte b2 = 9;
        byte b3 = 8;
        byte b4 = 5;
        byte b5 = 6;
        if (this.a3 != null) {
            byte b6 = 7;
            if (this.c3 != null) {
                r4bVar3.j(new m2b(this, b6), this.b3 == null ? null : new b1b(this, b4), new b1b(this, b5), true);
                w0d w0dVar = this.c3;
                r3d r3dVar = w0dVar.b.p0;
                r4bVar3.setWalletCard((r3dVar == null || (nftitem2 = w0dVar.a) == null || (str3 = nftitem2.address) == null || (q3dVar = (q3d) r3dVar.f.get(str3)) == null || !q3dVar.b()) ? false : true);
            } else {
                r4bVar3.j(new b1b(this, b6), this.b3 == null ? null : new b1b(this, b3), new b1b(this, b2), tL_starGiftUnique.host_id != null);
            }
            v0d v0dVar = this.b3;
            if (v0dVar != null) {
                i6 = ((e) v0dVar.c).currentAccount;
                boolean G = r3d.G(i6, v0dVar.a.slug);
                v0d v0dVar2 = this.b3;
                r3d r3dVar2 = v0dVar2.c.p0;
                boolean z10 = (r3dVar2 == null || (nftitem = v0dVar2.b) == null || (str2 = nftitem.address) == null || !str2.equals(r3dVar2.Q0)) ? false : true;
                q4b q4bVar = r4bVar3.K;
                q4bVar.a(R.drawable.filled_card_color, ki6.M0(z10 ? 2131742655 : 2131742661, null), false);
                q4bVar.setAlpha((G || z10) ? 1.0f : 0.5f);
            }
        }
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(ki6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        if (!r4bVar3.P || stargiftattributebackdrop == null) {
            r4bVar = r4bVar3;
            i = 33;
            spannableStringBuilder.setSpan(new ml((byte) 2, uv7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            i = 33;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(stargiftattributebackdrop.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            r4bVar = r4bVar3;
        }
        TL_wallet.walletTransaction wallettransaction = this.d3;
        if (wallettransaction == null || z18.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.d3;
            if (wallettransaction2 != null) {
                charSequence = ki6.M0(wallettransaction2.incoming ? 2131742627 : 2131742626, null);
            } else {
                if (tLObject != null) {
                    i2 = 1;
                    charSequence2 = bm.V2(ki6.a0(null, null, 2131743440, si3.t(tLObject)));
                } else {
                    i2 = 1;
                    if (tL_starGiftUnique.released_by != null || stargiftattributemodel == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            db7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = db7.E5(ry3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        r4b r4bVar4 = r4bVar;
                        r4bVar4.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.h3 = null;
                        ?? r3 = this.Z1;
                        r3.removeAllViews();
                        if (z) {
                            cls = TL_stars.starGiftAttributeBackdrop.class;
                            r12 = 0;
                            r14 = 0;
                            r10 = i2;
                        } else {
                            TLRPC.Peer peer = tL_starGiftUnique.host_id;
                            String str4 = tL_starGiftUnique.owner_address;
                            if (peer != null) {
                                if (TextUtils.isEmpty(str4)) {
                                    b = 0;
                                    str = null;
                                } else {
                                    final String str5 = tL_starGiftUnique.owner_address;
                                    str = null;
                                    b = 0;
                                    T0(r3, ki6.M0(2131750131, null), str5, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: e1b
                                        public final /* synthetic */ v4b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b7 = b;
                                            String str6 = str5;
                                            v4b v4bVar = this.b;
                                            switch (b7) {
                                                case 0:
                                                    bm.g(str6);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str6);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str6);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    byte b7 = b;
                                    int i7 = i2;
                                    this.h3 = ((mtb) this.Z1.p(ki6.M0(2131750132, str), this.a, n2, new f1b(this, n2, b)).getChildAt(i7)).getChildAt(b7);
                                    r12 = b7;
                                    r14 = str;
                                    r10 = i7;
                                    cls = TL_stars.starGiftAttributeBackdrop.class;
                                } else {
                                    r12 = b;
                                    r14 = str;
                                    cls = TL_stars.starGiftAttributeBackdrop.class;
                                    r10 = i2;
                                }
                            } else {
                                cls = TL_stars.starGiftAttributeBackdrop.class;
                                int i8 = i2;
                                if (!TextUtils.isEmpty(str4)) {
                                    final String str6 = tL_starGiftUnique.owner_address;
                                    TableRow T0 = T0(r3, ki6.M0(2131750034, null), str6, this.H0);
                                    final byte b8 = i8 == true ? (byte) 1 : (byte) 0;
                                    T0.setOnClickListener(new View.OnClickListener(this) { // from class: e1b
                                        public final /* synthetic */ v4b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b72 = b8;
                                            String str62 = str6;
                                            v4b v4bVar = this.b;
                                            switch (b72) {
                                                case 0:
                                                    bm.g(str62);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str62);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str62);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                } else if (n != 0) {
                                    r14 = 0;
                                    r12 = 0;
                                    this.h3 = ((mtb) this.Z1.p(ki6.M0(2131750034, null), this.a, n, new f1b(this, n, i8 == true ? (byte) 1 : (byte) 0)).getChildAt(i8 == true ? 1 : 0)).getChildAt(0);
                                    r10 = i8;
                                } else if (tL_starGiftUnique.owner_name != null) {
                                    r3.g(ki6.M0(2131750034, null), tL_starGiftUnique.owner_name, null, null);
                                }
                                r12 = 0;
                                r14 = 0;
                                r10 = i8;
                            }
                        }
                        V0(g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                        V0(g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                        V0(g7b.i(tL_starGiftUnique.attributes, cls));
                        if (!z) {
                            if (this.B2 == null) {
                                r3.g(ki6.M0(2131750002, r14), ki6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                            } else if (this.G2) {
                                r3.g(ki6.M0(2131750002, r14), ki6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(ki6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r14, r14);
                            } else {
                                ?? r4 = (TextView) ((mtb) r3.g(ki6.M0(2131750002, r14), "", r14, r14).getChildAt(r10)).getChildAt(r12);
                                ?? spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                th6 th6Var = new th6(r4, bm.M(90.0f), r12, this.H0);
                                int i9 = gyb.A6;
                                th6Var.a(gyb.p1(0.21f, gyb.u0(i9, this.H0)), gyb.p1(0.08f, gyb.u0(i9, this.H0)));
                                spannableStringBuilder3.setSpan(th6Var, r12, r10, i);
                                r4.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.F2 && !this.G2 && (db7Var = this.B2) != null) {
                                    this.F2 = r10;
                                    int f1 = db7Var.f1();
                                    TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                                    tL_messages_getMessages.id.add(Integer.valueOf(f1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new o32(this, f1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                mj0.h();
                                this.Z1.f(ki6.M0(2131749329, null), o40.j("~", mj0.f(tL_starGiftUnique.value_currency, mj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r10)), ki6.M0(2131749328, null), new mza((Object) this, (Object) tL_starGiftUnique, (Object) mj0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency), (byte) 8), null);
                            }
                        }
                        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                        if (stargiftattributeoriginaldetails != null) {
                            if ((stargiftattributeoriginaldetails.flags & r10) != 0) {
                                long n3 = si3.n(stargiftattributeoriginaldetails.sender_id);
                                f = 14.0f;
                                ?? spannableString = new SpannableString(si3.k(ilc.t0, n3));
                                spannableString.setSpan(new z2b(this, n3), r12, spannableString.length(), i);
                                obj = spannableString;
                            } else {
                                f = 14.0f;
                                obj = null;
                            }
                            long n4 = si3.n(stargiftattributeoriginaldetails.recipient_id);
                            ?? spannableString2 = new SpannableString(si3.k(ilc.t0, n4));
                            spannableString2.setSpan(new a3b(this, n4), r12, spannableString2.length(), i);
                            if (stargiftattributeoriginaldetails.message != null) {
                                TextPaint textPaint2 = new TextPaint((int) r10);
                                textPaint2.setTextSize(bm.M(f));
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(stargiftattributeoriginaldetails.message.text);
                                db7.b(spannableStringBuilder4, stargiftattributeoriginaldetails.message.entities, false, false, false, false, 0);
                                spannable2 = db7.E5(ry3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), r12, null, r12), stargiftattributeoriginaldetails.message.entities, textPaint2.getFontMetricsInt(), r12);
                            } else {
                                spannable2 = null;
                            }
                            String replaceAll = ki6.D0().B0().format(stargiftattributeoriginaldetails.date * 1000).replaceAll("\\.", "/");
                            if (stargiftattributeoriginaldetails.sender_id != stargiftattributeoriginaldetails.recipient_id) {
                                if (obj == null) {
                                    ?? r27 = r10;
                                    i5 = r12;
                                    if (spannable2 == null) {
                                        ?? r8 = new Object[2];
                                        r8[i5] = spannableString2;
                                        r8[r27] = replaceAll;
                                        V2 = ki6.V(null, null, 2131750335, r8);
                                        z4 = r27;
                                    } else {
                                        ?? r82 = new Object[3];
                                        r82[i5] = spannableString2;
                                        r82[r27] = replaceAll;
                                        r82[2] = spannable2;
                                        V = ki6.V(null, null, 2131750334, r82);
                                        z5 = r27;
                                        if (C1(this.a, si3.n(tL_starGiftUnique.owner_id))) {
                                        }
                                        boolean z11 = z5;
                                        ntb b9 = r3.b(V);
                                        b9.setFilled(z11);
                                        nza nzaVar = (nza) b9.getChildAt(0);
                                        nzaVar.setTextSize(z11 ? 1 : 0, 12.0f);
                                        nzaVar.setGravity(17);
                                    }
                                } else if (spannable2 == null) {
                                    ?? r9 = new Object[3];
                                    r9[r12] = obj;
                                    r9[r10] = spannableString2;
                                    r9[2] = replaceAll;
                                    V3 = ki6.V(null, null, 2131750337, r9);
                                } else {
                                    ?? r272 = r10;
                                    i5 = r12;
                                    ?? r122 = new Object[4];
                                    r122[i5] = obj;
                                    r122[r272] = spannableString2;
                                    r122[2] = replaceAll;
                                    r122[3] = spannable2;
                                    V2 = ki6.V(null, null, 2131750336, r122);
                                    z4 = r272;
                                }
                                V = V2;
                                z5 = z4;
                                if (C1(this.a, si3.n(tL_starGiftUnique.owner_id))) {
                                }
                                boolean z112 = z5;
                                ntb b92 = r3.b(V);
                                b92.setFilled(z112);
                                nza nzaVar2 = (nza) b92.getChildAt(0);
                                nzaVar2.setTextSize(z112 ? 1 : 0, 12.0f);
                                nzaVar2.setGravity(17);
                            } else if (spannable2 == null) {
                                Object[] objArr = new Object[2];
                                objArr[r12] = obj;
                                objArr[r10] = replaceAll;
                                V = ki6.V(null, null, 2131750333, objArr);
                                z5 = r10;
                                i5 = r12;
                                if (C1(this.a, si3.n(tL_starGiftUnique.owner_id))) {
                                    TL_stars.SavedStarGift savedStarGift = this.z2;
                                    if (savedStarGift == null || savedStarGift.drop_original_details_stars < 0) {
                                        db7 db7Var2 = this.B2;
                                        if (db7Var2 != null && (message = db7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction = message.action;
                                            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                            }
                                        }
                                    }
                                    ?? linearLayout = new LinearLayout(getContext());
                                    linearLayout.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
                                    linearLayout.setOrientation(i5);
                                    ?? nzaVar3 = new nza(getContext());
                                    izb.X(nzaVar3, gyb.A6, this.H0);
                                    izb.G(nzaVar3, gyb.Rc, this.H0);
                                    nzaVar3.setTextSize(z5, 12.0f);
                                    nzaVar3.setGravity(3);
                                    nzaVar3.setText(V);
                                    linearLayout.addView(nzaVar3, l3f.p(-1, -2, 1.0f, 19));
                                    ImageView imageView = new ImageView(getContext());
                                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                                    int i10 = gyb.xi;
                                    zv9 V4 = gyb.V(gyb.p1(0.1f, gyb.u0(i10, this.H0)), 6, 6);
                                    ezb K = izb.K(0.1f, i10);
                                    cyb cybVar = this.H0;
                                    imageView.setBackground(V4);
                                    izb.j(imageView, V4, null, K, cybVar);
                                    imageView.setImageResource(R.drawable.menu_delete_old);
                                    izb.s(imageView, i10, this.H0, PorterDuff.Mode.SRC_IN);
                                    v9f.a(imageView);
                                    imageView.setOnClickListener(new ny8(this, V, (byte) 20));
                                    linearLayout.addView(imageView, l3f.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                    TableRow tableRow = new TableRow(getContext());
                                    TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                    layoutParams.span = 2;
                                    tableRow.addView(new ntb(r3, linearLayout, true), layoutParams);
                                    r3.addView(tableRow);
                                }
                                boolean z1122 = z5;
                                ntb b922 = r3.b(V);
                                b922.setFilled(z1122);
                                nza nzaVar22 = (nza) b922.getChildAt(0);
                                nzaVar22.setTextSize(z1122 ? 1 : 0, 12.0f);
                                nzaVar22.setGravity(17);
                            } else {
                                Object[] objArr2 = new Object[3];
                                objArr2[r12] = obj;
                                objArr2[r10] = replaceAll;
                                objArr2[2] = spannable2;
                                V3 = ki6.V(null, null, 2131750332, objArr2);
                            }
                            V = V3;
                            z5 = r10;
                            i5 = r12;
                            if (C1(this.a, si3.n(tL_starGiftUnique.owner_id))) {
                            }
                            boolean z11222 = z5;
                            ntb b9222 = r3.b(V);
                            b9222.setFilled(z11222);
                            nza nzaVar222 = (nza) b9222.getChildAt(0);
                            nzaVar222.setTextSize(z11222 ? 1 : 0, 12.0f);
                            nzaVar222.setGravity(17);
                        } else {
                            f = 14.0f;
                        }
                        if (this.d3 != null) {
                            this.h3 = null;
                            r3.removeAllViews();
                            z18 c = z18.c(this.d3);
                            int i11 = c != null ? 0 : 8;
                            LinearLayout linearLayout2 = this.e3;
                            linearLayout2.setVisibility(i11);
                            if (c != null) {
                                long j = c.e;
                                int i12 = c.j;
                                byte b10 = c.a;
                                long j2 = c.g;
                                long j3 = c.f;
                                cls4 = cls;
                                long abs = Math.abs(j);
                                r4bVar2 = r4bVar4;
                                SpannableStringBuilder u = c.u(c.s(abs, false), 0.75f);
                                if (abs != 0) {
                                    cls3 = TL_stars.starGiftAttributePattern.class;
                                    u.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
                                } else {
                                    cls3 = TL_stars.starGiftAttributePattern.class;
                                }
                                cls2 = TL_stars.starGiftAttributeModel.class;
                                u.setSpan(new ForegroundColorSpan(gyb.u0(j > 0 ? gyb.dk : gyb.A6, this.H0)), 0, u.length(), 33);
                                linearLayout2.setVisibility((abs == 0 || (b10 == 9 || b10 == 4)) ? 8 : 0);
                                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.p("GramCapital", u, 2131749257));
                                int indexOf = TextUtils.indexOf(spannableStringBuilder5, u);
                                int length2 = u.length() + indexOf;
                                if (indexOf > 0) {
                                    i3 = 33;
                                    spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                                } else {
                                    i3 = 33;
                                }
                                if (indexOf >= 0 && length2 < spannableStringBuilder5.length()) {
                                    spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), length2, spannableStringBuilder5.length(), i3);
                                }
                                this.f3.setText(spannableStringBuilder5);
                                this.g3.setText(c.D(this.a).q(abs, false));
                                boolean z12 = b10 == 0 || b10 == 1 || b10 == 2;
                                if (b10 == 0 && j3 > 0 && j2 > 0) {
                                    r3.g(ki6.M0(2131749461, null), y18.l(j3), null, null);
                                } else if (z12 && j3 > 0) {
                                    r3.g(ki6.M0(2131749463, null), y18.l(j3), null, null);
                                }
                                if (z12 && j2 > 0) {
                                    CharSequence l = y18.l(j2);
                                    if (j3 > 0) {
                                        double d = (j2 * 100.0d) / j3;
                                        SpannableString spannableString3 = new SpannableString(jo4.x("(", o40.l(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                        spannableString3.setSpan(new fs4(gyb.t6, this.H0), 0, spannableString3.length(), 33);
                                        l = TextUtils.concat(l, " ", spannableString3);
                                    }
                                    r3.g(ki6.M0(2131749503, null), l, null, null);
                                }
                                long j4 = this.d3.fee;
                                if (j4 != 0) {
                                    long abs2 = Math.abs(j4);
                                    StringBuilder sb2 = new StringBuilder("⭐️ ");
                                    BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                    sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(m9b.c1(true, sb2.toString(), 0.8f, null));
                                    CharSequence q = c.D(this.a).q(abs2, true);
                                    if (!TextUtils.isEmpty(q)) {
                                        int length3 = spannableStringBuilder6.length();
                                        spannableStringBuilder6.append((CharSequence) " ~").append(q);
                                        spannableStringBuilder6.setSpan(new fs4(gyb.t6, this.H0), length3, spannableStringBuilder6.length(), 33);
                                    }
                                    r3.g(ki6.M0(2131749466, null), spannableStringBuilder6, null, null);
                                }
                                boolean z13 = b10 == 9;
                                if ((b10 == 3 || z13) && j3 > 0) {
                                    r112 = 0;
                                    r3.g(ki6.M0(z13 ? 2131749465 : 2131749463, null), y18.l(j3), null, null);
                                } else {
                                    r112 = 0;
                                }
                                if (z13 && c.i > 0) {
                                    r3.g(ki6.M0(2131749464, r112), y18.m(c.i), r112, r112);
                                }
                                if (b10 == 5 && i12 > 0) {
                                    r3.g(ki6.M0(2131749467, r112), k1(i12), r112, r112);
                                }
                                if (b10 == 6 && c.k) {
                                    r3.g(ki6.M0(2131749469, r112), y18.l(c.h), r112, r112);
                                }
                                final String str7 = c.l;
                                if (str7 != null && (i4 = c.m) != 0) {
                                    final byte b11 = 2;
                                    T0(r3, ki6.M0(i4, r112), str7, this.H0).setOnClickListener(new View.OnClickListener(this) { // from class: e1b
                                        public final /* synthetic */ v4b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b72 = b11;
                                            String str62 = str7;
                                            v4b v4bVar = this.b;
                                            switch (b72) {
                                                case 0:
                                                    bm.g(str62);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                                case 1:
                                                    bm.g(str62);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                                default:
                                                    bm.g(str62);
                                                    v4bVar.j().Q(R.raw.copy, 36, ki6.M0(2131742755, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (this.d3.date != 0) {
                                    r3.g(ki6.M0(2131742697, null), k1(this.d3.date), null, null);
                                }
                            } else {
                                r4bVar2 = r4bVar4;
                                cls2 = TL_stars.starGiftAttributeModel.class;
                                cls3 = TL_stars.starGiftAttributePattern.class;
                                cls4 = cls;
                                long e = ilc.h(this.a).e();
                                this.Z1.o(ki6.M0(this.d3.incoming ? 2131742548 : 2131742573, null), this.a, e, new f1b(this, e, (byte) 3));
                                long abs3 = Math.abs(this.d3.fee);
                                if (abs3 > 0) {
                                    TextView textView = new TextView(getContext());
                                    textView.setGravity(16);
                                    textView.setIncludeFontPadding(false);
                                    textView.setTextSize(1, f);
                                    izb.X(textView, gyb.A6, this.H0);
                                    textView.setText(m1d.q0(this.a, abs3, this.H0));
                                    r11 = 0;
                                    r3.d(textView, ki6.M0(2131742673, null));
                                } else {
                                    r11 = 0;
                                }
                                if (this.d3.date != 0) {
                                    r3.g(ki6.M0(2131742697, r11), ki6.Q(this.d3.date), r11, r11);
                                }
                            }
                        } else {
                            r4bVar2 = r4bVar4;
                            cls2 = TL_stars.starGiftAttributeModel.class;
                            cls3 = TL_stars.starGiftAttributePattern.class;
                            cls4 = cls;
                        }
                        g4bVar = this.J2;
                        o61 o61Var = this.b2;
                        if (g4bVar != null || !g4bVar.o) {
                            byte b12 = 1;
                            if (this.d3 != null) {
                                o61Var.setFilled(true);
                                o61Var.i(ki6.M0(2131747473, null), !this.Z2, true);
                                o61Var.g(null, !this.Z2);
                                o61Var.setOnClickListener(new b1b(this, (byte) 0));
                            } else {
                                if (!E1(tL_starGiftUnique) || !c1()) {
                                    tL_starGiftUnique2 = tL_starGiftUnique;
                                    if (!C1(this.a, si3.n(tL_starGiftUnique2.owner_id)) && tL_starGiftUnique2.resell_amount != null && !A1(this.a, tL_starGiftUnique2)) {
                                        o61Var.setFilled(true);
                                        l2(tL_starGiftUnique);
                                        o61Var.setOnClickListener(new b1b(this, (byte) 2));
                                    } else if (!this.l2 || this.Q1 == null || this.A2 == null || s1() < 0 || this.A2.b(s1()) < 0) {
                                        o61Var.setFilled(true);
                                        o61Var.i(ki6.M0(2131747473, null), !this.Z2, true);
                                        o61Var.g(null, !this.Z2);
                                        o61Var.setOnClickListener(new b1b(this, (byte) 3));
                                    } else {
                                        o61Var.setFilled(false);
                                        int b13 = this.A2.b(s1());
                                        SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder();
                                        spannableStringBuilder7.append((CharSequence) ki6.M0(2131749792, null));
                                        Object obj2 = this.A2.get(b13);
                                        if (!(obj2 instanceof TL_stars.SavedStarGift) || (starGift = ((TL_stars.SavedStarGift) obj2).gift) == null || (document = starGift.getDocument()) == null) {
                                            z2 = true;
                                        } else {
                                            spannableStringBuilder7.append((CharSequence) " e");
                                            z2 = true;
                                            spannableStringBuilder7.setSpan(new bn(document, o61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder7.length() - 1, spannableStringBuilder7.length(), 33);
                                        }
                                        o61Var.i(spannableStringBuilder7, this.Z2 ^ z2, z2);
                                        o61Var.g(null, this.Z2 ^ z2);
                                        o61Var.setOnClickListener(new c1b(this, b13, (byte) 0));
                                    }
                                    this.k1.setTitle(this.Q2);
                                    g4bVar2 = this.J2;
                                    if (g4bVar2 == null) {
                                        boolean z14 = this.K2;
                                        d1b d1bVar = new d1b(this, (byte) 0);
                                        d1b d1bVar2 = new d1b(this, (byte) 1);
                                        ArrayList arrayList = g4bVar2.f;
                                        r4b r4bVar5 = g4bVar2.a;
                                        TL_stars.TL_starGiftUnique tL_starGiftUnique4 = g4bVar2.l;
                                        if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                            z3 = g4bVar2.o;
                                        } else if (z14) {
                                            mf0 upgradeImageView = r4bVar5.getUpgradeImageView();
                                            j4b j4bVar = r4bVar5.c;
                                            TL_stars.starGiftAttributeModel upgradeImageViewAttribute = r4bVar5.getUpgradeImageViewAttribute();
                                            TL_stars.starGiftAttributePattern upgradePatternAttribute = r4bVar5.getUpgradePatternAttribute();
                                            TL_stars.starGiftAttributeBackdrop upgradeBackdropAttribute = r4bVar5.getUpgradeBackdropAttribute();
                                            TL_stars.starGiftAttributeModel stargiftattributemodel2 = (TL_stars.starGiftAttributeModel) g7b.i(tL_starGiftUnique2.attributes, cls2);
                                            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) g7b.i(tL_starGiftUnique2.attributes, cls3);
                                            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop2 = (TL_stars.starGiftAttributeBackdrop) g7b.i(tL_starGiftUnique2.attributes, cls4);
                                            g4bVar2.o = true;
                                            g4bVar2.l = tL_starGiftUnique2;
                                            g4bVar2.r = d1bVar;
                                            g4bVar2.s = d1bVar2;
                                            g4bVar2.t = (float) Math.random();
                                            g4bVar2.m = System.currentTimeMillis();
                                            g4bVar2.n = 0.0f;
                                            g4bVar2.p = false;
                                            g4bVar2.q = false;
                                            g4bVar2.o = true;
                                            c4b c4bVar = g4bVar2.h;
                                            if (c4bVar != null) {
                                                c4bVar.a();
                                            }
                                            e4b e4bVar = new e4b(j4bVar, stargiftattributemodel2);
                                            if (j4bVar.isAttachedToWindow() && e4bVar.c) {
                                                e4bVar.d.I();
                                            }
                                            g4bVar2.h = new c4b(new a4b(g4bVar2, (byte) 0), g4bVar2.e, new e4b(upgradeImageView, upgradeImageViewAttribute), e4bVar, 0.9f, g4bVar2.t > 0.5f ? 3 : 2);
                                            c4b c4bVar2 = g4bVar2.i;
                                            if (c4bVar2 != null) {
                                                c4bVar2.a();
                                            }
                                            g4bVar2.i = new c4b(new a4b(g4bVar2, (byte) 0), g4bVar2.g, new f4b(upgradePatternAttribute), new f4b(stargiftattributepattern), 1.0f, g4bVar2.t > 0.5f ? 2 : 1);
                                            c4b c4bVar3 = g4bVar2.j;
                                            if (c4bVar3 != null) {
                                                c4bVar3.a();
                                            }
                                            g4bVar2.j = new c4b(new a4b(g4bVar2, (byte) 0), arrayList, new d4b(upgradeBackdropAttribute), new d4b(stargiftattributebackdrop2), 0.5f, g4bVar2.t > 0.5f ? 2 : 1);
                                            c4b c4bVar4 = g4bVar2.k;
                                            if (c4bVar4 != null) {
                                                c4bVar4.a();
                                            }
                                            g4bVar2.k = new c4b(new a4b(g4bVar2, (byte) 0), arrayList, new d4b(upgradeBackdropAttribute), new d4b(stargiftattributebackdrop2), 1.25f, g4bVar2.t > 0.5f ? 2 : 1);
                                            g4bVar2.b();
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            r4b r4bVar6 = r4bVar2;
                                            r4bVar6.b.setAlpha(0.0f);
                                            r4bVar6.c.setAlpha(1.0f);
                                            o61Var.i(ki6.M0(2131749363, null), true, true);
                                            o61Var.setFilled(true);
                                            o61Var.setOnClickListener(new b1b(this, (byte) 4));
                                            int length4 = ((v4b) this.O2.d).N2.length - 1;
                                            gg9 gg9Var = this.j1;
                                            gg9Var.A0(length4);
                                            gg9Var.post(new d1b(this, (byte) 2));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                o61Var.setFilled(true);
                                o61Var.i(ki6.M0(2131750383, null), !this.Z2, true);
                                o61Var.g(null, !this.Z2);
                                o61Var.setOnClickListener(new b1b(this, b12));
                            }
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.k1.setTitle(this.Q2);
                        g4bVar2 = this.J2;
                        if (g4bVar2 == null) {
                        }
                    } else {
                        charSequence2 = stargiftattributemodel.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                r4b r4bVar42 = r4bVar;
                r4bVar42.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.h3 = null;
                ?? r32 = this.Z1;
                r32.removeAllViews();
                if (z) {
                }
                V0(g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
                V0(g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
                V0(g7b.i(tL_starGiftUnique.attributes, cls));
                if (!z) {
                }
                stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
                if (stargiftattributeoriginaldetails != null) {
                }
                if (this.d3 != null) {
                }
                g4bVar = this.J2;
                o61 o61Var2 = this.b2;
                if (g4bVar != null) {
                }
                byte b122 = 1;
                if (this.d3 != null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.k1.setTitle(this.Q2);
                g4bVar2 = this.J2;
                if (g4bVar2 == null) {
                }
            }
        } else {
            charSequence = z18.c(this.d3).e();
        }
        i2 = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        r4b r4bVar422 = r4bVar;
        r4bVar422.h(0, spannableStringBuilder, charSequence, e2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.h3 = null;
        ?? r322 = this.Z1;
        r322.removeAllViews();
        if (z) {
        }
        V0(g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
        V0(g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
        V0(g7b.i(tL_starGiftUnique.attributes, cls));
        if (!z) {
        }
        stargiftattributeoriginaldetails = (TL_stars.starGiftAttributeOriginalDetails) g7b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeOriginalDetails.class);
        if (stargiftattributeoriginaldetails != null) {
        }
        if (this.d3 != null) {
        }
        g4bVar = this.J2;
        o61 o61Var22 = this.b2;
        if (g4bVar != null) {
        }
        byte b1222 = 1;
        if (this.d3 != null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.k1.setTitle(this.Q2);
        g4bVar2 = this.J2;
        if (g4bVar2 == null) {
        }
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            I(gyb.b5);
            r4b r4bVar = this.W1;
            if (r4bVar != null) {
                r4bVar.l();
            }
            ip2 ip2Var = this.Y2;
            if (ip2Var != null) {
                Drawable drawable = ip2Var.c;
                if (drawable instanceof s4b) {
                    ((s4b) drawable).d.setColor(gyb.u0(gyb.xi, this.H0));
                    o61 o61Var = this.b2;
                    if (o61Var != null) {
                        o61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final int l1() {
        if (this.W2.d(1)) {
            return this.m2.getMeasuredHeight();
        }
        if (this.W2.d(2)) {
            return this.v2.getMeasuredHeight();
        }
        if (this.W2.d(3)) {
            return this.x2.getMeasuredHeight();
        }
        if (this.W2.d(4)) {
            return 0;
        }
        return this.X1.getMeasuredHeight();
    }

    public final void l2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        ik resellAmount = tL_starGiftUnique.getResellAmount(jk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        jk jkVar = jk.b;
        o61 o61Var = this.b2;
        if (z) {
            o61Var.i(m9b.u1(m9b.W0(ki6.a0(null, null, 2131745785, tL_starGiftUnique.getResellAmount(jkVar).d()), true), true), !this.Z2, true);
            o61Var.g(y18.p(tL_starGiftUnique) ? null : m9b.U0(ki6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.Z2);
            return;
        }
        o61Var.i(m9b.U0(ki6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.Z2, true);
        ik resellAmount2 = tL_starGiftUnique.getResellAmount(jkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && y18.g(this.a, tL_starGiftUnique, w1())) {
            r4 = m9b.u1(m9b.W0(ki6.a0(null, null, 2131745786, resellAmount2.d()), true), true);
        }
        o61Var.g(r4, !this.Z2);
    }

    public final long m1() {
        TLRPC.Peer peer;
        db7 db7Var = this.B2;
        if (db7Var == null) {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                TL_stars.StarGift starGift = savedStarGift.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? si3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.O1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique != null) {
                return si3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = db7Var.k;
        if (message == null) {
            return 0L;
        }
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.Peer peer2 = ((TLRPC.TL_messageActionStarGift) messageAction).peer;
            return peer2 != null ? si3.n(peer2) : db7Var.Q3() ? db7.B0(this.B2.k) : ilc.h(this.a).e();
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
            return 0L;
        }
        TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
        TL_stars.StarGift starGift2 = tL_messageActionStarGiftUnique.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (peer = starGift2.owner_id) != null) {
            return si3.n(peer);
        }
        TLRPC.Peer peer3 = tL_messageActionStarGiftUnique.peer;
        if (peer3 != null) {
            return si3.n(peer3);
        }
        return 0L;
    }

    public final void m2() {
        r4b r4bVar = this.W1;
        r4bVar.P = true;
        d3b d3bVar = this.X1;
        d3bVar.setPadding(d3bVar.getPaddingLeft(), bm.M(18.0f), d3bVar.getPaddingRight(), d3bVar.getPaddingBottom());
        ptb ptbVar = this.Z1;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ptbVar.getLayoutParams();
        marginLayoutParams.bottomMargin = bm.M(9.33f);
        ptbVar.setLayoutParams(marginLayoutParams);
        r4bVar.d[0].setOnClickListener(new b1b(this, (byte) 14));
        id6 id6Var = r4bVar.E[0];
        if (id6Var != null) {
            id6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final TL_stars.StarGift n1() {
        db7 db7Var = this.B2;
        if (db7Var != null) {
            TLRPC.Message message = db7Var.k;
            if (message == null) {
                return null;
            }
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                return ((TLRPC.TL_messageActionStarGift) messageAction).gift;
            }
            if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                return ((TLRPC.TL_messageActionStarGiftUnique) messageAction).gift;
            }
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                return savedStarGift.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void n2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_peerUser.user_id = ilc.h(this.a).e();
            tL_starGiftUnique.host_id = tL_peerUser;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.W1.setWalletDisplayed(z);
        A2();
    }

    public final String o1() {
        TL_stars.StarGift n1 = n1();
        if (!(n1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) n1).title);
        sb.append(" #");
        return g37.m(r3.num, ',', sb);
    }

    public final void o2(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            y6b y6bVar = this.A2;
            Object obj = (y6bVar == null || i < 0 || i >= y6bVar.e()) ? null : this.A2.get(i);
            if (obj != null) {
                if ((z ? this.U1 : this.T1) != null) {
                    if (obj instanceof TL_stars.SavedStarGift) {
                        if (i1((z ? this.U1 : this.T1).z2, (TL_stars.SavedStarGift) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (j1((z ? this.U1 : this.T1).D2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                g35 g35Var = new g35(this, getContext(), this.a, this.O1, this.H0, this.P1.getRootView());
                if (this.W1.P) {
                    g35Var.m2();
                }
                gl9 gl9Var = this.M2;
                if (gl9Var != null) {
                    g35Var.M2 = gl9Var;
                }
                if (this.d2) {
                    g35Var.d2 = true;
                }
                if (obj instanceof TL_stars.SavedStarGift) {
                    g35Var.j2((TL_stars.SavedStarGift) obj, this.A2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    g35Var.i2(tL_starGiftUnique.slug, tL_starGiftUnique, this.A2);
                }
                bm.E2(g35Var.b);
                if (z) {
                    this.U1 = g35Var;
                } else {
                    this.T1 = g35Var;
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.a).b(this, uv7.J3);
        uv7.f(this.a).b(this, uv7.e4);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        r4b r4bVar;
        t3b t3bVar;
        if (this.W2.c(4) && (r4bVar = this.W1) != null && (t3bVar = r4bVar.N) != null) {
            if (t3bVar.j0) {
                return;
            }
            if (t3bVar.k0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.u2 || this.W2.b <= 0 || this.b2.R || this.l3) {
            super.onBackPressed();
            return;
        }
        db7 db7Var = this.B2;
        if (db7Var != null) {
            h2(db7Var, null);
        } else {
            TL_stars.SavedStarGift savedStarGift = this.z2;
            if (savedStarGift != null) {
                j2(savedStarGift, this.A2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
                if (tL_starGiftUnique != null) {
                    i2(this.C2, tL_starGiftUnique, this.A2);
                }
            }
        }
        w2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.a).n(this, uv7.J3);
        uv7.f(this.a).n(this, uv7.e4);
    }

    public final void p2() {
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        TLRPC.Peer peer = x1.owner_id;
        if (peer == null) {
            peer = x1.host_id;
        }
        long n = si3.n(peer);
        StringBuilder sb = new StringBuilder();
        sb.append(x1.title);
        sb.append(" #");
        this.w2.setText(ki6.a0(null, null, 2131749770, g37.m(x1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131749772, null));
        if (n == ilc.h(this.a).e() && !ilc.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            ip2 ip2Var = this.S2;
            if (ip2Var == null) {
                ip2Var = new ip2(R.drawable.msg_mini_lock3, 0);
                this.S2 = ip2Var;
            }
            spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        o61 o61Var = this.b2;
        o61Var.i(spannableStringBuilder, true, true);
        o61Var.g(null, true);
        o61Var.setOnClickListener(new b1b(this, (byte) 11));
        this.W1.setWearPreview(oj7.s1(this.a).b2(n));
        w2(2, false, null);
        this.u2 = true;
    }

    public final TL_stars.InputSavedStarGift q1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.O1;
        if (j < 0) {
            TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = new TL_stars.TL_inputSavedStarGiftChat();
            tL_inputSavedStarGiftChat.peer = oj7.s1(this.a).j1(j);
            db7 db7Var = this.B2;
            if (db7Var == null || (message3 = db7Var.k) == null) {
                TL_stars.SavedStarGift savedStarGift = this.z2;
                if (savedStarGift != null) {
                    if ((savedStarGift.flags & 2048) == 0) {
                        return null;
                    }
                    tL_inputSavedStarGiftChat.saved_id = savedStarGift.saved_id;
                    return tL_inputSavedStarGiftChat;
                }
                if (this.D2 == null || TextUtils.isEmpty(this.C2)) {
                    return tL_inputSavedStarGiftChat;
                }
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = this.C2;
                return tL_inputSavedStarGiftSlug;
            }
            TLRPC.MessageAction messageAction = message3.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if ((tL_messageActionStarGift.flags & TLObject.FLAG_12) == 0) {
                    return null;
                }
                tL_inputSavedStarGiftChat.saved_id = tL_messageActionStarGift.saved_id;
                return tL_inputSavedStarGiftChat;
            }
            if (!(messageAction instanceof TLRPC.TL_messageActionStarGiftUnique)) {
                return null;
            }
            TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique = (TLRPC.TL_messageActionStarGiftUnique) messageAction;
            if ((tL_messageActionStarGiftUnique.flags & 128) == 0) {
                return null;
            }
            tL_inputSavedStarGiftChat.saved_id = tL_messageActionStarGiftUnique.saved_id;
            return tL_inputSavedStarGiftChat;
        }
        db7 db7Var2 = this.B2;
        if (db7Var2 != null && (message2 = db7Var2.k) != null) {
            TLRPC.MessageAction messageAction2 = message2.action;
            if ((messageAction2 instanceof TLRPC.TL_messageActionStarGift) && (messageAction2.flags & TLObject.FLAG_12) != 0) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) messageAction2;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                oj7 s1 = oj7.s1(this.a);
                TLRPC.Peer peer = tL_messageActionStarGift2.peer;
                tL_inputSavedStarGiftChat2.peer = s1.j1(peer != null ? si3.n(peer) : db7.B0(this.B2.k));
                tL_inputSavedStarGiftChat2.saved_id = tL_messageActionStarGift2.saved_id;
                return tL_inputSavedStarGiftChat2;
            }
        }
        if (db7Var2 != null && (message = db7Var2.k) != null) {
            TLRPC.MessageAction messageAction3 = message.action;
            if ((messageAction3 instanceof TLRPC.TL_messageActionStarGiftUnique) && (messageAction3.flags & 128) != 0) {
                TLRPC.TL_messageActionStarGiftUnique tL_messageActionStarGiftUnique2 = (TLRPC.TL_messageActionStarGiftUnique) messageAction3;
                TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat3 = new TL_stars.TL_inputSavedStarGiftChat();
                oj7 s12 = oj7.s1(this.a);
                TLRPC.Peer peer2 = tL_messageActionStarGiftUnique2.peer;
                tL_inputSavedStarGiftChat3.peer = s12.j1(peer2 != null ? si3.n(peer2) : db7.B0(this.B2.k));
                tL_inputSavedStarGiftChat3.saved_id = tL_messageActionStarGiftUnique2.saved_id;
                return tL_inputSavedStarGiftChat3;
            }
        }
        TL_stars.TL_inputSavedStarGiftUser tL_inputSavedStarGiftUser = new TL_stars.TL_inputSavedStarGiftUser();
        db7 db7Var3 = this.B2;
        if (db7Var3 != null) {
            TLRPC.Message message4 = db7Var3.k;
            if (message4 != null) {
                TLRPC.MessageAction messageAction4 = message4.action;
                if ((messageAction4 instanceof TLRPC.TL_messageActionStarGift) && (messageAction4.flags & 32768) != 0) {
                    tL_inputSavedStarGiftUser.msg_id = ((TLRPC.TL_messageActionStarGift) messageAction4).gift_msg_id;
                    return tL_inputSavedStarGiftUser;
                }
            }
            tL_inputSavedStarGiftUser.msg_id = db7Var3.f1();
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.SavedStarGift savedStarGift2 = this.z2;
        if (savedStarGift2 != null) {
            tL_inputSavedStarGiftUser.msg_id = savedStarGift2.msg_id;
            return tL_inputSavedStarGiftUser;
        }
        if (this.D2 == null || TextUtils.isEmpty(this.C2)) {
            return tL_inputSavedStarGiftUser;
        }
        TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug2 = new TL_stars.TL_inputSavedStarGiftSlug();
        tL_inputSavedStarGiftSlug2.slug = this.C2;
        return tL_inputSavedStarGiftSlug2;
    }

    public final void q2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique x1 = x1();
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 == null || x1 == null) {
            return;
        }
        TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails tL_inputInvoiceStarGiftDropOriginalDetails = new TLRPC.TL_inputInvoiceStarGiftDropOriginalDetails();
        tL_inputInvoiceStarGiftDropOriginalDetails.stargift = q1;
        TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftDropOriginalDetails;
        JSONObject u = fy0.u(this.H0, false);
        if (u != null) {
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_payments_getPaymentForm.theme_params = tL_dataJSON;
            tL_dataJSON.data = u.toString();
            tL_payments_getPaymentForm.flags |= 1;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_payments_getPaymentForm, new jv0((Object) this, (Object) charSequence, (Object) x1, (Object) tL_inputInvoiceStarGiftDropOriginalDetails, (byte) 22));
    }

    public final String r1() {
        TL_stars.StarGift n1 = n1();
        if (!(n1 instanceof TL_stars.TL_starGiftUnique) || n1.slug == null) {
            return null;
        }
        return oj7.s1(this.a).P2 + "/nft/" + n1.slug;
    }

    public final void r2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        xm5 xm5Var = this.w3;
        if ((xm5Var != null && xm5Var.W && this.x3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof yva)) {
                return;
            } else {
                layout = ((yva) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            l61[] l61VarArr = (l61[]) spanned.getSpans(0, spanned.length(), l61.class);
            if (l61VarArr == null || l61VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(l61VarArr[l61VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof yva)) {
                return;
            }
            yva yvaVar = (yva) view;
            primaryHorizontal = (yvaVar.getRightDrawableWidth() / 2.0f) + yvaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        g3b g3bVar = this.P1;
        g3bVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        xm5 xm5Var2 = this.w3;
        if (xm5Var2 != null) {
            xm5Var2.f(true);
            this.w3 = null;
        }
        xm5 xm5Var3 = new xm5(getContext(), 3);
        xm5Var3.q(!z);
        xm5Var3.u(charSequence);
        xm5Var3.p(0.0f, (iArr[0] + primaryHorizontal) - (bm.M(16.0f) + this.s0));
        xm5Var3.setTranslationY(((iArr[1] - bm.M(100.0f)) - (view.getHeight() / 2.0f)) + bm.M((z ? 18 : 0) + 4.33f));
        xm5Var3.d = 3000L;
        xm5Var3.setPadding(bm.M(16.0f) + this.s0, 0, bm.M(16.0f) + this.s0, 0);
        xm5Var3.r0 = new oh(xm5Var3, (byte) 8);
        xm5Var3.w();
        g3bVar.addView(xm5Var3, l3f.c(100.0f, -1));
        this.w3 = xm5Var3;
        this.x3 = view;
    }

    public final int s1() {
        int indexOf;
        y6b y6bVar = this.A2;
        if (y6bVar == null) {
            return -1;
        }
        TL_stars.SavedStarGift savedStarGift = this.z2;
        if (savedStarGift != null) {
            indexOf = y6bVar.indexOf(savedStarGift);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.D2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = y6bVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift n1 = n1();
        for (int i = 0; i < this.A2.e(); i++) {
            Object obj = this.A2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                TL_stars.SavedStarGift savedStarGift2 = this.z2;
                if (savedStarGift2 != null) {
                    if (i1(savedStarGift2, (TL_stars.SavedStarGift) obj)) {
                        return i;
                    }
                }
                if (n1 != null) {
                    TL_stars.StarGift starGift = ((TL_stars.SavedStarGift) obj).gift;
                    if (n1 != starGift) {
                        if ((n1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && n1.id == starGift.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof TL_stars.TL_starGiftUnique) && j1(this.D2, (TL_stars.TL_starGiftUnique) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void s2(int i, Context context, boolean z) {
        LinearLayout i2 = ss9.i(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(64.0f);
        int i3 = gyb.xi;
        ShapeDrawable H = gyb.H(M, gyb.u0(i3, this.H0));
        ezb M2 = izb.M(i3);
        cyb cybVar = this.H0;
        frameLayout.setBackground(H);
        izb.j(frameLayout, H, M2, null, cybVar);
        i2.addView(frameLayout, l3f.t(64, 64, 49, 0, 6, 0, 0));
        jb9 jb9Var = new jb9(context);
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        jb9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(jb9Var, l3f.r(64, 64, 17));
        jb9Var.d();
        TextView b = obf.b(context, 20.0f, gyb.A6, true, null);
        b.setGravity(17);
        b.setText(ki6.M0(z ? 2131749942 : 2131749848, null));
        i2.addView(b, l3f.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = obf.b(context, 14.0f, gyb.z6, false, null);
        b2.setGravity(17);
        b2.setText(ki6.a0(null, null, z ? 2131749943 : 2131749849, ki6.c0(Math.max(10, i))));
        i2.addView(b2, l3f.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, context);
        alertDialog$Builder.n(i2);
        alertDialog$Builder.j(ki6.M0(2131747473, null), null);
        alertDialog$Builder.o();
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        db7 db7Var;
        TLRPC.Message message;
        String str;
        if (oj7.s1(this.a).x2()) {
            i5.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.a3;
        if (nftitem != null && (str = this.C2) != null && this.D2 != null) {
            TL_stars.getUniqueStarGift getuniquestargift = new TL_stars.getUniqueStarGift();
            getuniquestargift.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift, new kw8(this, nftitem, str, (byte) 19));
        }
        if (this.C2 != null && this.D2 == null) {
            de deVar = new de(3, null, getContext());
            deVar.r(500L);
            TL_stars.getUniqueStarGift getuniquestargift2 = new TL_stars.getUniqueStarGift();
            getuniquestargift2.slug = this.C2;
            ConnectionsManager.getInstance(this.a).sendRequest(getuniquestargift2, new fs7(this, deVar, (byte) 27));
        } else if (this.z2 == null && (db7Var = this.B2) != null && (message = db7Var.k) != null) {
            TLRPC.MessageAction messageAction = message.action;
            if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                TLRPC.TL_messageActionStarGift tL_messageActionStarGift = (TLRPC.TL_messageActionStarGift) messageAction;
                if (tL_messageActionStarGift.upgraded) {
                    if (tL_messageActionStarGift.upgrade_msg_id != 0) {
                        de deVar2 = new de(3, null, getContext());
                        deVar2.r(500L);
                        TLRPC.TL_messages_getMessages tL_messages_getMessages = new TLRPC.TL_messages_getMessages();
                        tL_messages_getMessages.id.add(Integer.valueOf(tL_messageActionStarGift.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_getMessages, new kw8(this, tL_messageActionStarGift, deVar2, (byte) 17));
                        return;
                    }
                    if (q1() != null) {
                        de deVar3 = new de(3, null, getContext());
                        deVar3.r(500L);
                        g7b.v(this.a, false).J(q1(), new wo9(this, deVar3, (byte) 11));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override // vy0
    public final void t0(int i) {
        super.t0(i);
        bm.r3(this, 0, false, null);
    }

    public final TL_stars.SavedStarGift t1(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            y6b y6bVar = this.A2;
            Object obj = (y6bVar == null || i < 0 || i >= y6bVar.e()) ? null : this.A2.get(i);
            if (obj instanceof TL_stars.SavedStarGift) {
                return (TL_stars.SavedStarGift) obj;
            }
        }
        return null;
    }

    public final boolean t2() {
        if (!y18.p(x1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.H0, getContext());
        String M0 = ki6.M0(2131749855, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ki6.M0(2131749443, null);
        if (c1()) {
            alertDialog$Builder.j(ki6.M0(2131750383, null), new t1b(this, (byte) 2));
            alertDialog$Builder.g(ki6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.j(ki6.M0(2131747473, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final TL_stars.TL_starGiftUnique u1(boolean z) {
        int s1 = s1();
        if (s1 >= 0) {
            int i = (z ? 1 : -1) + s1;
            int i2 = this.P2;
            if (i2 >= 0 && (!z ? i2 < s1 : i2 > s1)) {
                i = i2;
            }
            y6b y6bVar = this.A2;
            Object obj = (y6bVar == null || i < 0 || i >= y6bVar.e()) ? null : this.A2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final boolean u2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!ft8.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || y18.p(tL_starGiftUnique)) {
            return false;
        }
        c D = c.D(this.a);
        return c.b(tL_starGiftUnique.owner_address, D.y()) || D.B().c(tL_starGiftUnique.gift_address);
    }

    public final void v2(boolean z, de deVar, u11 u11Var, Runnable runnable) {
        u11Var.d();
        ilc h = ilc.h(this.a);
        TL_account.tmpPassword tmppassword = h.y;
        if (tmppassword != null && tmppassword.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        TL_account.tmpPassword tmppassword2 = h.y;
        if (tmppassword2 == null) {
            W1(z, u11Var, runnable);
        } else {
            z1(tmppassword2.tmp_password, null, z, new ab5(this, z, u11Var, runnable, deVar));
        }
    }

    public final long w1() {
        if (this.D2 != null && this.E2) {
            long j = this.O1;
            if (j != 0) {
                return j;
            }
        }
        return ilc.h(this.a).e();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w2(int i, boolean z, kc8 kc8Var) {
        int i2;
        xm5 xm5Var;
        g4b g4bVar;
        ValueAnimator valueAnimator = this.X2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.X2 = null;
        }
        r4b r4bVar = this.W1;
        if (i != 1) {
            bm.r(r4bVar.q0);
        }
        if (!this.Z2) {
            this.V2 = Float.valueOf(this.P1.b());
        }
        w3b w3bVar = this.W2;
        this.W2 = new w3b(w3bVar == null ? (byte) 0 : w3bVar.b, i);
        wy0 wy0Var = this.O2;
        int finalHeight = r4bVar.getFinalHeight();
        int l1 = l1();
        if (this.W2.d(1)) {
            FrameLayout frameLayout = this.h2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                wy0Var.H(finalHeight, l1 + i2);
                if (this.W2.b == 0 && (g4bVar = this.J2) != null) {
                    g4bVar.c();
                }
                w3b w3bVar2 = this.W2;
                d3b d3bVar = this.x2;
                d3b d3bVar2 = this.v2;
                d3b d3bVar3 = this.m2;
                d3b d3bVar4 = this.X1;
                if (z) {
                    w3bVar2.c = 1.0f;
                    L1();
                    d3bVar4.setVisibility(i == 0 ? 0 : 8);
                    d3bVar3.setVisibility(i == 1 ? 0 : 8);
                    d3bVar2.setVisibility(i == 2 ? 0 : 8);
                    d3bVar.setVisibility(i != 3 ? 8 : 0);
                    y2();
                    if (kc8Var != null) {
                        kc8Var.run();
                    }
                } else {
                    d3bVar4.setVisibility(w3bVar2.b(0) ? 0 : 8);
                    d3bVar3.setVisibility(this.W2.b(1) ? 0 : 8);
                    d3bVar2.setVisibility(this.W2.b(2) ? 0 : 8);
                    d3bVar.setVisibility(this.W2.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.X2 = ofFloat;
                    ofFloat.addUpdateListener(new gaa(this, (byte) 13));
                    this.X2.addListener(new v2b(this, i, kc8Var));
                    this.X2.setInterpolator(f73.h);
                    this.X2.setDuration(320L);
                    this.X2.start();
                    w3b w3bVar3 = this.W2;
                    mf0[] mf0VarArr = r4bVar.d;
                    byte b = w3bVar3.a;
                    byte b2 = w3bVar3.b;
                    if (b != b2) {
                        gb9 y = mf0VarArr[b].getImageReceiver().y();
                        gb9 y2 = mf0VarArr[b2].getImageReceiver().y();
                        if (y2 != null && y != null) {
                            y2.P(false, y.p());
                        }
                    }
                }
                xm5Var = this.w3;
                if (xm5Var == null) {
                    xm5Var.f(true);
                    this.w3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        wy0Var.H(finalHeight, l1 + i2);
        if (this.W2.b == 0) {
            g4bVar.c();
        }
        w3b w3bVar22 = this.W2;
        d3b d3bVar5 = this.x2;
        d3b d3bVar22 = this.v2;
        d3b d3bVar32 = this.m2;
        d3b d3bVar42 = this.X1;
        if (z) {
        }
        xm5Var = this.w3;
        if (xm5Var == null) {
        }
    }

    public final TL_stars.TL_starGiftUnique x1() {
        TL_stars.StarGift n1 = n1();
        if (n1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) n1;
        }
        return null;
    }

    public final void x2(boolean z) {
        v4b v4bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique x1 = x1();
        if (x1 == null) {
            return;
        }
        oj7.e1().edit().putInt("statusgiftpage", 3).apply();
        boolean F1 = F1(this.a, x1());
        boolean z2 = !F1;
        boolean F12 = F1(this.a, x1());
        o61 o61Var = this.b2;
        if (F12) {
            oj7.s1(this.a).v5(m1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            v4bVar = this;
        } else {
            long m1 = m1();
            if (m1 >= 0) {
                if (!ilc.h(this.a).p()) {
                    e41 P = j().P(R.raw.star_premium_2, bm.Q2(ki6.M0(2131750374, null), -1, 2, new d1b(this, (byte) 8), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                oj7 s1 = oj7.s1(this.a);
                o61Var.setLoading(true);
                oj7.s1(this.a).G0().a(m1, new zec((Object) this, (Object) s1, m1, (byte) 8));
                return;
            }
            v4bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = x1.id;
            oj7.s1(v4bVar.a).v5(v4bVar.m1(), tL_inputEmojiStatusCollectible, x1, null);
        }
        q4b q4bVar = v4bVar.W1.J[1];
        if (F1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750376;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750373;
        }
        q4bVar.a(i, ki6.M0(i2, null), true);
        if (v4bVar.u2) {
            v4bVar.dismiss();
            return;
        }
        kc8 kc8Var = new kc8((byte) 15, (Object) v4bVar, z2);
        if (v4bVar.W2.c(0)) {
            kc8Var.run();
        } else {
            v4bVar.w2(0, true, kc8Var);
        }
        o61Var.i(ki6.M0(2131747473, null), !v4bVar.Z2, true);
        o61Var.g(null, !v4bVar.Z2);
        o61Var.setOnClickListener(new b1b(v4bVar, (byte) 16));
    }

    public final boolean y1(boolean z) {
        return (t1(z) == null && u1(z) == null) ? false : true;
    }

    public final void y2() {
        FrameLayout frameLayout = this.h2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.j2;
        FrameLayout frameLayout3 = this.f2;
        if (visibility != 0) {
            frameLayout3.setTranslationY(0.0f);
            frameLayout.setTranslationY(0.0f);
            frameLayout2.setTranslationY(0.0f);
        } else {
            frameLayout3.setTranslationY(this.W2.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.W2.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.W2.a(1) * (-frameLayout.getMeasuredHeight()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, ab5 ab5Var) {
        TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl;
        TL_stars.InputSavedStarGift q1 = q1();
        if (q1 == null) {
            if (ab5Var != null) {
                ab5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            TL_stars.withdrawStarGift withdrawstargift = new TL_stars.withdrawStarGift();
            withdrawstargift.keep_on_profile = this.v3;
            withdrawstargift.stargift = q1;
            withdrawstargift.tmp_password = bArr;
            getstargiftwithdrawalurl = withdrawstargift;
        } else {
            TL_stars.getStarGiftWithdrawalUrl getstargiftwithdrawalurl2 = new TL_stars.getStarGiftWithdrawalUrl();
            getstargiftwithdrawalurl2.stargift = q1;
            getstargiftwithdrawalurl2.tmp_password = bArr;
            getstargiftwithdrawalurl = getstargiftwithdrawalurl2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(getstargiftwithdrawalurl, new ek1(this, ab5Var, twoStepVerificationActivity, z));
    }

    public final void z2() {
        boolean y1 = y1(false);
        c3b c3bVar = this.Q1;
        c3bVar.setPosition(y1 ? 1 : 0);
        c3bVar.D(false);
        if (this.A2 == null || y1(true) || this.A2.e() >= this.A2.c()) {
            return;
        }
        this.A2.a();
    }
}
