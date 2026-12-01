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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public abstract class zs4 {
    public static void a(Activity activity, int i, String str, TLObject tLObject, TL_fragment.TL_collectibleInfo tL_collectibleInfo, atb atbVar) {
        int i2;
        int i3;
        String e;
        String str2;
        String str3;
        yx0 yx0Var = new yx0(1, atbVar, (Context) activity, false);
        yx0Var.I(etb.h5);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = gl.M(80.0f);
        int i4 = etb.Fi;
        ShapeDrawable K = etb.K(M, etb.v0(i4, atbVar));
        ytb M2 = cub.M(i4);
        frameLayout.setBackground(K);
        cub.j(frameLayout, K, M2, null, atbVar);
        linearLayout.addView(frameLayout, vxe.t(80, 80, 1, 0, 16, 0, 16));
        w69 w69Var = new w69(activity);
        w69Var.setScaleType(ImageView.ScaleType.CENTER);
        if (i == 0) {
            i2 = 70;
            i3 = R.raw.fragment_username;
        } else {
            i2 = 78;
            i3 = R.raw.fragment;
        }
        w69Var.f(i3, i2, i2, null);
        w69Var.d();
        w69Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        if (i == 0) {
            w69Var.setScaleX(0.86f);
            w69Var.setScaleY(0.86f);
        } else {
            w69Var.setTranslationY(gl.M(2.0f));
        }
        frameLayout.addView(w69Var, vxe.r(-1, -1, 17));
        String r = tLObject instanceof TLRPC.User ? rgc.r((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "";
        String e2 = ni0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
        String str4 = r;
        String e3 = ni0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
        if (i == 0) {
            String a0 = ue6.a0(null, null, 2131750465, m00.i("@", str));
            str2 = ue6.a0(null, null, 2131750467, ue6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : rw6.o("(", e2, ")"));
            e = rw6.p(fg7.s1(dgc.t0).N2, "/", str, new StringBuilder());
            str3 = a0;
        } else {
            if (i != 1) {
                return;
            }
            String a02 = ue6.a0(null, null, 2131750469, pb8.f().e("+" + str));
            String a03 = ue6.a0(null, null, 2131750470, ue6.Q(tL_collectibleInfo.purchase_date), e3, TextUtils.isEmpty(e2) ? "" : rw6.o("(", e2, ")"));
            e = pb8.f().e("+" + str);
            str2 = a03;
            str3 = a02;
        }
        kg kgVar = e != null ? new kg(e, i, yx0Var, atbVar) : null;
        SpannableStringBuilder O2 = gl.O2(str3, -1, 0, kgVar, null);
        SpannableString spannableString = new SpannableString("TON");
        zn2 zn2Var = new zn2(R.drawable.mini_gram_16, 0);
        zn2Var.d = false;
        zn2Var.F = gl.M(13.0f);
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder H2 = gl.H2(gl.T2(str2), spannableString, "TON");
        t96 t96Var = new t96(activity, null);
        t96Var.setTypeface(gl.o());
        t96Var.setGravity(17);
        int i5 = etb.j5;
        cub.X(t96Var, i5, atbVar);
        cub.G(t96Var, etb.o6, atbVar);
        t96Var.setTextSize(1, 16.0f);
        t96Var.setText(O2);
        linearLayout.addView(t96Var, vxe.t(-1, -2, 1, 42, 0, 42, 0));
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M3 = gl.M(28.0f);
        int M4 = gl.M(28.0f);
        int i6 = etb.Ti;
        ShapeDrawable c0 = etb.c0(M3, M4, etb.v0(i6, atbVar));
        ytb M5 = cub.M(i6);
        frameLayout2.setBackground(c0);
        cub.j(frameLayout2, c0, M5, null, atbVar);
        ne0 ne0Var = new ne0(activity);
        ne0Var.setRoundRadius(gl.M(28.0f));
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.k(tLObject);
        ne0Var.g(tLObject, bc0Var);
        frameLayout2.addView(ne0Var, vxe.e(28, 28, 51));
        TextView textView = new TextView(activity);
        cub.X(textView, i5, atbVar);
        textView.setTextSize(1, 13.0f);
        textView.setSingleLine();
        textView.setText(yw3.m(str4, textView.getPaint().getFontMetricsInt(), false, null, 0));
        frameLayout2.addView(textView, vxe.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
        linearLayout.addView(frameLayout2, vxe.t(-2, 28, 1, 42, 10, 42, 18));
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        cub.X(textView2, i5, atbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setText(H2);
        linearLayout.addView(textView2, vxe.t(-1, -2, 1, 32, 0, 32, 19));
        o51 o51Var = new o51(atbVar, activity, true);
        o51Var.setRoundRadius(24);
        o51Var.i(ue6.M0(2131750466, null), false, true);
        o51Var.setOnClickListener(new pf3(activity, tL_collectibleInfo, (byte) 15));
        linearLayout.addView(o51Var, vxe.k(6.0f, 0.0f, 6.0f, 0.0f, -1, 48));
        if (kgVar != null) {
            o51 o51Var2 = new o51(atbVar, activity, true);
            o51Var2.setRoundRadius(24);
            o51Var2.e();
            o51Var2.i(ue6.M0(i == 0 ? 2131750468 : 2131750471, null), false, true);
            o51Var2.setOnClickListener(new pf3(kgVar, yx0Var, (byte) 16));
            linearLayout.addView(o51Var2, vxe.k(6.0f, 6.0f, 6.0f, 0.0f, -1, 48));
        }
        yx0Var.N = linearLayout;
        yx0Var.show();
    }
}
