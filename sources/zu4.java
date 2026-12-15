// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class zu4 {
    public static final String[][] a = {new String[]{"Gold", "Light Olive"}, new String[]{"Yellow", "Amber"}, new String[]{"Light Green", "Malachite"}, new String[]{"Green", "Emerald"}, new String[]{"Teal", "Pacific Cyan"}, new String[]{"Blue", "Navy Blue"}, new String[]{"Violet", "Electric Indigo"}, new String[]{"Rose", "Electric Purple"}, new String[]{"Pink", "Mexican Pink"}, new String[]{"Red", "Fire Engine"}, new String[]{"Dark Red", "Burgundy"}, new String[]{"Orange", "Coral Red"}, new String[]{"Silver", "Steel Grey"}, new String[]{"Pine", "Pine Green"}, new String[]{"Brown", "Chocolate"}, new String[]{"Black", "Black"}, new String[]{"Dark Teal", "Indigo Dye"}, new String[]{"Deep Blue", "Neon Blue"}, new String[]{"Deep Violet", "Grape"}};

    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, yxb yxbVar) {
        int i2;
        int i3;
        String a0;
        String f;
        String str2;
        if (i == 0) {
            vy0 vy0Var = new vy0(1, yxbVar, (Context) activity, false);
            vy0Var.I(cyb.b5);
            vy0Var.t0 = false;
            LinearLayout k = zu2.k(activity, 1);
            String o = d37.o(lj7.s1(dlc.t0).P2, "/", str, new StringBuilder());
            yu4 yu4Var = new yu4(activity, str);
            k.addView(yu4Var, h3f.o(-1, rv7.b3));
            ImageView imageView = new ImageView(activity);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(R.drawable.ic_ab_other);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            imageView.setBackground(cyb.c0(553648127, 1, -1));
            imageView.setContentDescription(hi6.M0(2131754834, null));
            imageView.setOnClickListener(new hi(vy0Var, imageView, yxbVar, activity, tL_collectibleInfo, (byte) 8));
            yu4Var.addView(imageView, h3f.d(40, 40.0f, 53, 0.0f, 8.0f, 8.0f, 0.0f));
            mj0 h = mj0.h();
            long j = tL_collectibleInfo.amount;
            String str3 = tL_collectibleInfo.currency;
            String f2 = mj0.f(str3, h.g(str3), j, true);
            boolean z = "TON".equals(tL_collectibleInfo.crypto_currency) || "GRAM".equals(tL_collectibleInfo.crypto_currency);
            long j2 = tL_collectibleInfo.crypto_amount;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z ? m5d.f(m5d.d(j2), false) : h.e(j2, tL_collectibleInfo.crypto_currency));
            if (!TextUtils.isEmpty(f2)) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ≈").append((CharSequence) f2);
                spannableStringBuilder.setSpan(new es4(cyb.t6, yxbVar), length, spannableStringBuilder.length(), 33);
            }
            jtb jtbVar = new jtb(activity, yxbVar);
            itb[] itbVarArr = new itb[1];
            jtbVar.g(hi6.M0(2131750465, null), hi6.f0(tL_collectibleInfo.purchase_date), itbVarArr, null);
            itbVarArr[0].setMinWidth(bm.M(102.33f));
            jtbVar.g(hi6.M0(2131750470, null), spannableStringBuilder, null, null);
            k.addView(jtbVar, h3f.k(14.0f, 14.0f, 14.0f, 0.0f, -1, -2));
            o61 o61Var = new o61(yxbVar, activity, true);
            o61Var.setRoundRadius(24);
            o61Var.i(hi6.M0(2131750468, null), false, true);
            o61Var.setOnClickListener(new c0(o, vy0Var, yxbVar, (byte) 29));
            k.addView(o61Var, h3f.k(14.0f, 14.0f, 14.0f, 8.0f, -1, 48));
            vy0Var.N = k;
            vy0Var.show();
            return;
        }
        vy0 vy0Var2 = new vy0(1, yxbVar, (Context) activity, false);
        vy0Var2.I(cyb.b5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(80.0f);
        int i4 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.u0(i4, yxbVar));
        azb M2 = ezb.M(i4);
        frameLayout.setBackground(H);
        ezb.j(frameLayout, H, M2, null, yxbVar);
        linearLayout.addView(frameLayout, h3f.t(80, 80, 1, 0, 16, 0, 16));
        gb9 gb9Var = new gb9(activity);
        gb9Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        gb9Var.f(i3, i2, i2, null);
        gb9Var.d();
        gb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            gb9Var.setScaleX(0.86f);
            gb9Var.setScaleY(0.86f);
        } else {
            gb9Var.setTranslationY(bm.M(2.0f));
        }
        frameLayout.addView(gb9Var, h3f.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? rlc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e = mj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String e2 = mj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a02 = hi6.a0(null, null, 2131750464, o40.j("@", str));
            a0 = hi6.a0(null, null, 2131750467, hi6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : io4.x("(", e, ")"));
            f = d37.o(lj7.s1(dlc.t0).P2, "/", str, new StringBuilder());
            str2 = a02;
        } else {
            if (i != 1) {
                return;
            }
            String a03 = hi6.a0(null, null, 2131750471, vf8.g().f("+" + str));
            a0 = hi6.a0(null, null, 2131750472, hi6.Q(tL_collectibleInfo.purchase_date), e2, TextUtils.isEmpty(e) ? "" : io4.x("(", e, ")"));
            f = vf8.g().f("+" + str);
            str2 = a03;
        }
        fh fhVar = f != null ? new fh(f, i, vy0Var2, yxbVar) : null;
        SpannableStringBuilder Q2 = bm.Q2(str2, -1, 0, fhVar, null);
        SpannableString spannableString = new SpannableString("TON");
        ip2 ip2Var = new ip2(R.drawable.mini_gram_16, 0);
        ip2Var.d = false;
        ip2Var.F = bm.M(13.0f);
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder J2 = bm.J2(bm.V2(a0), spannableString, "TON");
        fd6 fd6Var = new fd6(activity, null);
        fd6Var.setTypeface(bm.o());
        fd6Var.setGravity(17);
        int i5 = cyb.d5;
        ezb.X(fd6Var, i5, yxbVar);
        ezb.G(fd6Var, cyb.i6, yxbVar);
        fd6Var.setTextSize(1, 16.0f);
        fd6Var.setText(Q2);
        linearLayout.addView(fd6Var, h3f.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = bm.M(28.0f);
        int M4 = bm.M(28.0f);
        int i6 = cyb.Li;
        ShapeDrawable Z = cyb.Z(M3, M4, cyb.u0(i6, yxbVar));
        azb M5 = ezb.M(i6);
        frameLayout2.setBackground(Z);
        ezb.j(frameLayout2, Z, M5, null, yxbVar);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.k(tLObject);
        mf0Var.g(tLObject, ad0Var);
        frameLayout2.addView(mf0Var, h3f.e(28, 28, 51));
        TextView textView = new TextView(activity);
        ezb.X(textView, i5, yxbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(qy3.m(r, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, h3f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, h3f.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        ezb.X(textView2, i5, yxbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(J2);
        linearLayout.addView(textView2, h3f.t(-1, -2, 1, 32, 0, 32, 19));
        o61 o61Var2 = new o61(yxbVar, activity, true);
        o61Var2.setRoundRadius(24);
        o61Var2.i(hi6.M0(2131750466, null), false, true);
        o61Var2.setOnClickListener(new eh3(activity, tL_collectibleInfo, (byte) 16));
        linearLayout.addView(o61Var2, h3f.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (fhVar != null) {
            o61 o61Var3 = new o61(yxbVar, activity, true);
            o61Var3.setRoundRadius(24);
            o61Var3.e();
            o61Var3.i(hi6.M0(i == 0 ? 2131750468 : 2131750473, null), false, true);
            o61Var3.setOnClickListener(new eh3(fhVar, vy0Var2, (byte) 17));
            linearLayout.addView(o61Var3, h3f.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        vy0Var2.N = linearLayout;
        vy0Var2.show();
    }
}
