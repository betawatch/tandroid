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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class yr4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, kqb kqbVar) {
        int i2;
        int i3;
        String e;
        String str2;
        String str3;
        nx0 nx0Var = new nx0(1, kqbVar, (Context) activity, false);
        nx0Var.L(pqb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = gl.M(80.0f);
        int i4 = pqb.Fi;
        ShapeDrawable K = pqb.K(M, pqb.v0(i4, kqbVar));
        jrb M2 = nrb.M(i4);
        frameLayout.setBackground(K);
        nrb.j(frameLayout, K, M2, null, kqbVar);
        linearLayout.addView(frameLayout, que.t(80, 80, 1, 0, 16, 0, 16));
        m49 m49Var = new m49(activity);
        m49Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        m49Var.f(i3, i2, i2, null);
        m49Var.d();
        m49Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            m49Var.setScaleX(0.86f);
            m49Var.setScaleY(0.86f);
        } else {
            m49Var.setTranslationY(gl.M(2.0f));
        }
        frameLayout.addView(m49Var, que.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? cec.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e2 = di0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e3 = di0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = sc6.a0(null, null, 2131750465, b00.i("@", str));
            str2 = sc6.a0(null, null, 2131750467, sc6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : me4.y("(", e2, ")"));
            e = uv6.o(ce7.s1(pdc.t0).N2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = sc6.a0(null, null, 2131750469, d98.f().e("+" + str));
            String a03 = sc6.a0(null, null, 2131750470, sc6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : me4.y("(", e2, ")"));
            e = d98.f().e("+" + str);
            str2 = a03;
            str3 = a02;
        }
        kg kgVar = e != null ? new kg(e, i, nx0Var, kqbVar) : null;
        SpannableStringBuilder O2 = gl.O2(str3, -1, 0, kgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        fn2 fn2Var = new fn2(R.drawable.mini_gram_16, 0);
        fn2Var.d = false;
        fn2Var.F = gl.M(13.0f);
        spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder H2 = gl.H2(gl.T2(str2), spannableString, "TON");
        s76 s76Var = new s76(activity, null);
        s76Var.setTypeface(gl.o());
        s76Var.setGravity(17);
        int i5 = pqb.j5;
        nrb.X(s76Var, i5, kqbVar);
        nrb.G(s76Var, pqb.o6, kqbVar);
        s76Var.setTextSize(1, 16.0f);
        s76Var.setText(O2);
        linearLayout.addView(s76Var, que.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = gl.M(28.0f);
        int M4 = gl.M(28.0f);
        int i6 = pqb.Ti;
        ShapeDrawable c0 = pqb.c0(M3, M4, pqb.v0(i6, kqbVar));
        jrb M5 = nrb.M(i6);
        frameLayout2.setBackground(c0);
        nrb.j(frameLayout2, c0, M5, null, kqbVar);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(gl.M(28.0f));
        rb0 rb0Var = new rb0((kqb) null);
        rb0Var.k(tLObject);
        de0Var.g(tLObject, rb0Var);
        frameLayout2.addView(de0Var, que.e(28, 28, 51));
        TextView textView = new TextView(activity);
        nrb.X(textView, i5, kqbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(yv3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, que.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, que.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        nrb.X(textView2, i5, kqbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(H2);
        linearLayout.addView(textView2, que.t(-1, -2, 1, 32, 0, 32, 19));
        d51 d51Var = new d51(kqbVar, activity, true);
        d51Var.setRoundRadius(24);
        d51Var.i(sc6.M0(2131750466, null), false, true);
        d51Var.setOnClickListener(new se3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(d51Var, que.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (kgVar != null) {
            d51 d51Var2 = new d51(kqbVar, activity, true);
            d51Var2.setRoundRadius(24);
            d51Var2.e();
            d51Var2.i(sc6.M0(i == 0 ? 2131750468 : 2131750471, null), false, true);
            d51Var2.setOnClickListener(new se3(kgVar, nx0Var, (byte) 16));
            linearLayout.addView(d51Var2, que.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        nx0Var.O = linearLayout;
        nx0Var.show();
    }
}
