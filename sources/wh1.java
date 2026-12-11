// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wh1 extends p65 implements nu7 {
    public final long S;
    public FrameLayout T;
    public rw4 U;
    public n82 V;
    public yb W;

    public wh1(long j) {
        this.S = j;
        this.N = true;
        this.M = am.M(60.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0569  */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v35 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void K0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, ewb ewbVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        lf0 lf0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final vy0 h = gp9.h(1, ewbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = gp9.j(context, 1);
        j2.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, b1f.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        lf0 lf0Var2 = new lf0(context);
        lf0Var2.setRoundRadius(am.M(30.0f));
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.q(X1);
        lf0Var2.g(X1, zc0Var);
        n7f.a(lf0Var2);
        frameLayout2.addView(lf0Var2, b1f.e(60, 60, ru7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = am.M(10.0f);
            int i2 = jwb.h5;
            ShapeDrawable b0 = jwb.b0(M, jwb.w0(i2, ewbVar));
            dxb M2 = hxb.M(i2);
            frameLayout3.setBackground(b0);
            hxb.j(frameLayout3, b0, M2, null, ewbVar);
            frameLayout3.setPadding(am.M(1.33f), am.M(1.33f), am.M(1.33f), am.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = am.M(10.0f);
            int i3 = jwb.jk;
            ShapeDrawable b02 = jwb.b0(M3, jwb.w0(i3, ewbVar));
            dxb M4 = hxb.M(i3);
            textView2.setBackground(b02);
            hxb.j(textView2, b02, M4, null, ewbVar);
            textView2.setTypeface(am.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(am.M(5.33f), 0, am.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) t7b.J0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(t7b.V0(sb.toString(), 0.75f, new wo2[1]));
            frameLayout3.addView(textView2, b1f.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, b1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = ah4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-am.M(2.0825f));
        int i4 = jwb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(k, i4, ewbVar, mode);
        frameLayout.addView(k, b1f.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, b1f.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        lf0 lf0Var3 = new lf0(context);
        lf0Var3.setRoundRadius(am.M(30.0f));
        frameLayout4.addView(lf0Var3, b1f.e(60, 60, ru7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = am.M(10.0f);
        int i5 = jwb.h5;
        Drawable b03 = jwb.b0(M5, jwb.w0(i5, ewbVar));
        dxb M6 = hxb.M(i5);
        frameLayout5.setBackground(b03);
        hxb.j(frameLayout5, b03, M6, null, ewbVar);
        frameLayout5.setPadding(am.M(1.33f), am.M(1.33f), am.M(1.33f), am.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = am.M(10.0f);
        int i6 = jwb.Di;
        Drawable b04 = jwb.b0(M7, jwb.w0(i6, ewbVar));
        dxb M8 = hxb.M(i6);
        textView3.setBackground(b04);
        hxb.j(textView3, b04, M8, null, ewbVar);
        textView3.setTypeface(am.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(am.M(5.33f), 0, am.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) ec.K0(starrefprogram.commission_permille)));
        wo2 wo2Var = new wo2(R.drawable.msg_link_1, 0);
        wo2Var.I = 0.65f;
        wo2Var.J = 0.65f;
        wo2Var.H = 0.7f;
        float M9 = am.M(-2.0f);
        float M10 = am.M(0.0f);
        wo2Var.r = M9;
        wo2Var.s = M10;
        spannableString.setSpan(wo2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, b1f.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, b1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, b1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = jwb.G6;
        hxb.X(textView4, i7, ewbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(jh6.M0(2131752463, null));
        textView4.setTypeface(am.o());
        j2.addView(textView4, b1f.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = am.M(28.0f);
        int i8 = jwb.a7;
        ShapeDrawable b05 = jwb.b0(M11, jwb.w0(i8, ewbVar));
        dxb M12 = hxb.M(i8);
        linearLayout2.setBackground(b05);
        hxb.j(linearLayout2, b05, M12, null, ewbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        hxb.X(textView5, i7, ewbVar);
        textView5.setText(jh6.a0(null, null, 2131752462, fi3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, b1f.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = jwb.r5;
        hxb.s(imageView, i9, ewbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, b1f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, b1f.t(-2, 28, 1, 4, 0, 4, 0));
        n7f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        hxb.X(textView6, i7, ewbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        ru7.i(textView6);
        SpannableString spannableString2 = new SpannableString(t7b.J0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new dgc(am.o()), 0, spannableString2.length(), 33);
        textView6.setText(t7b.c1(false, jh6.V(null, null, 2131752472, spannableString2), 0.725f, null));
        TextView m = zr8.m(j2, textView6, b1f.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        hxb.X(m, i7, ewbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        ru7.i(m);
        String r = rjc.r(X1);
        String K0 = ec.K0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = jh6.M0(2131752470, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = jh6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = K0;
                objArr[2] = G;
                m.setText(ay3.m(am.V2(jh6.a0(null, null, 2131752471, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(m, b1f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    hxb.X(textView7, i7, ewbVar);
                    textView7.setTextSize(1, 14.0f);
                    gp9.q(textView7, 17, null, 2131752455);
                    j2.addView(textView7, b1f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = jwb.b0(am.M(28.0f), jwb.w0(i8, ewbVar));
                    dxb M13 = hxb.M(i8);
                    linearLayout3.setBackground(b06);
                    hxb.j(linearLayout3, b06, M13, null, ewbVar);
                    int M14 = am.M(28.0f);
                    int w0 = jwb.w0(i8, ewbVar);
                    int w02 = jwb.w0(i8, ewbVar);
                    int i11 = jwb.i6;
                    int v = jwb.v(w02, jwb.w0(i11, ewbVar));
                    pg0 i0 = jwb.i0(M14, M14, M14, M14, w0, v, v);
                    dxb M15 = hxb.M(i8);
                    dxb p = hxb.p(i8, i11);
                    linearLayout3.setBackground(i0);
                    hxb.j(linearLayout3, i0, M15, p, ewbVar);
                    lf0 lf0Var4 = new lf0(context);
                    lf0Var4.setRoundRadius(am.M(14.0f));
                    linearLayout3.addView(lf0Var4, b1f.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    hxb.X(textView8, i7, ewbVar);
                    linearLayout3.addView(textView8, b1f.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    hxb.s(imageView2, i9, ewbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, b1f.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, b1f.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    lf0Var = lf0Var4;
                    textView = textView8;
                } else {
                    lf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                l61 l61Var = new l61(ewbVar, context, true);
                l61Var.i(jh6.M0(2131752477, null), false, true);
                j2.addView(l61Var, b1f.o(-1, 48));
                hc6 hc6Var = new hc6(context, ewbVar);
                hc6Var.setText(am.Q2(jh6.M0(2131752476, null), -1, 0, new gh1(context, (byte) 0), null));
                hc6Var.setGravity(17);
                hc6Var.setTextSize(1, 12.0f);
                hxb.X(hc6Var, jwb.B6, ewbVar);
                hxb.G(hc6Var, jwb.Xc, ewbVar);
                j2.addView(hc6Var, b1f.t(-1, -2, 49, 14, 14, 14, 6));
                h.N = j2;
                final byte b = 0;
                lf0Var2.setOnClickListener(new View.OnClickListener() { // from class: hh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        vy0 vy0Var = h;
                        switch (b2) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    vy0Var.dismiss();
                                    S.presentFragment(ProfileActivity.b3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    vy0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new rh1(bundle, vy0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                l61Var.setOnClickListener(new ih1(l61Var, jArr, i, starrefprogram, h, j, z, context, ewbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                ad7 ad7Var = new ad7((Object) jArr, i, (Object) lf0Var3, (Object) lf0Var, (Object) textView, (byte) 7);
                ad7Var.run();
                if (linearLayout != null) {
                    tu0.g(i).n();
                    tu0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new ue(i, h, ewbVar, linearLayout4, jArr, ad7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: hh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        vy0 vy0Var = h;
                        switch (b22) {
                            case 0:
                                e S = LaunchActivity.S();
                                if (S != null) {
                                    vy0Var.dismiss();
                                    S.presentFragment(ProfileActivity.b3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    vy0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new rh1(bundle, vy0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.H(i5);
                h.show();
            }
            G = jh6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = K0;
        objArr2[2] = G;
        m.setText(ay3.m(am.V2(jh6.a0(null, null, 2131752471, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(m, b1f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        l61 l61Var2 = new l61(ewbVar, context, true);
        l61Var2.i(jh6.M0(2131752477, null), false, true);
        j2.addView(l61Var2, b1f.o(-1, 48));
        hc6 hc6Var2 = new hc6(context, ewbVar);
        hc6Var2.setText(am.Q2(jh6.M0(2131752476, null), -1, 0, new gh1(context, (byte) 0), null));
        hc6Var2.setGravity(17);
        hc6Var2.setTextSize(1, 12.0f);
        hxb.X(hc6Var2, jwb.B6, ewbVar);
        hxb.G(hc6Var2, jwb.Xc, ewbVar);
        j2.addView(hc6Var2, b1f.t(-1, -2, 49, 14, 14, 14, 6));
        h.N = j2;
        final byte b3 = 0;
        lf0Var2.setOnClickListener(new View.OnClickListener() { // from class: hh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                vy0 vy0Var = h;
                switch (b22) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            vy0Var.dismiss();
                            S.presentFragment(ProfileActivity.b3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            vy0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new rh1(bundle, vy0Var));
                            break;
                        }
                        break;
                }
            }
        });
        l61Var2.setOnClickListener(new ih1(l61Var2, jArr, i, starrefprogram, h, j, z, context, ewbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        ad7 ad7Var2 = new ad7((Object) jArr, i, (Object) lf0Var3, (Object) lf0Var, (Object) textView, (byte) 7);
        ad7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: hh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                vy0 vy0Var = h;
                switch (b222) {
                    case 0:
                        e S = LaunchActivity.S();
                        if (S != null) {
                            vy0Var.dismiss();
                            S.presentFragment(ProfileActivity.b3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            vy0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new rh1(bundle, vy0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.H(i5);
        h.show();
    }

    public static vy0 L0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, ewb ewbVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        vy0 vy0Var;
        int i2;
        char c;
        String G;
        int i3;
        char c2;
        String G2;
        int i4;
        LinearLayout linearLayout2;
        TL_payments.connectedBotStarRef connectedbotstarref2;
        if (connectedbotstarref == null || context == null) {
            return null;
        }
        vy0 h = gp9.h(1, ewbVar, context, false);
        TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = gp9.j(context, 1);
        j2.setPadding(am.M(16.0f), am.M(20.0f), am.M(16.0f), am.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = jwb.K(am.M(40.0f), jwb.w0(connectedbotstarref.revoked ? jwb.lk : jwb.Di, ewbVar));
        dxb M = hxb.M(connectedbotstarref.revoked ? jwb.lk : jwb.Di);
        view.setBackground(K);
        hxb.j(view, K, M, null, ewbVar);
        frameLayout.addView(view, b1f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, b1f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = am.M(50.0f);
            int i5 = jwb.h5;
            Drawable b0 = jwb.b0(M2, jwb.w0(i5, ewbVar));
            dxb M3 = hxb.M(i5);
            frameLayout2.setBackground(b0);
            hxb.j(frameLayout2, b0, M3, null, ewbVar);
            frameLayout.addView(frameLayout2, b1f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(am.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = jwb.b0(am.M(9.5f), jwb.w0(connectedbotstarref.revoked ? jwb.lk : jwb.jk, ewbVar));
            dxb M4 = hxb.M(connectedbotstarref.revoked ? jwb.lk : jwb.jk);
            textView.setBackground(b02);
            hxb.j(textView, b02, M4, null, ewbVar);
            textView.setTextColor(-1);
            textView.setPadding(am.M(6.66f), 0, am.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            wo2 wo2Var = new wo2(R.drawable.mini_reply_user, 0);
            wo2Var.I = 0.937f;
            wo2Var.J = 0.937f;
            float f = -am.M(1.33f);
            float M5 = am.M(1.0f);
            wo2Var.r = f;
            wo2Var.s = M5;
            wo2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, b1f.d(-1, 19.0f, ru7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, b1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = jwb.G6;
        hxb.X(textView2, i6, ewbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(jh6.M0(2131752451, null));
        textView2.setTypeface(am.o());
        j2.addView(textView2, b1f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = am.M(28.0f);
        int i7 = jwb.a7;
        ShapeDrawable b03 = jwb.b0(M6, jwb.w0(i7, ewbVar));
        dxb M7 = hxb.M(i7);
        linearLayout3.setBackground(b03);
        hxb.j(linearLayout3, b03, M7, null, ewbVar);
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(am.M(14.0f));
        zc0 zc0Var = new zc0((ewb) null);
        linearLayout3.addView(lf0Var, b1f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        hxb.X(textView3, i6, ewbVar);
        textView3.setText(fi3.k(i, connectedbotstarref.bot_id));
        zc0Var.q(X1);
        lf0Var.g(X1, zc0Var);
        linearLayout3.addView(textView3, b1f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = jwb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView2, i8, ewbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, b1f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, b1f.t(-2, 28, 1, 4, 0, 4, 0));
        n7f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        hxb.X(textView4, i6, ewbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(am.V2(jh6.M0(2131752453, null)));
            vy0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String K0 = ec.K0(i9);
                String r = rjc.r(X1);
                int i10 = connectedbotstarref.duration_months;
                vy0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = jh6.M0(2131752470, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = jh6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = jh6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = K0;
                objArr[1] = r;
                objArr[2] = G2;
                gp9.r(null, null, 2131752454, objArr, textView4);
            } else {
                vy0Var = h;
                i2 = i8;
                String K02 = ec.K0(i9);
                String r2 = rjc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = jh6.M0(2131752470, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = jh6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = jh6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = K02;
                objArr2[1] = r2;
                objArr2[2] = G;
                gp9.r(null, null, 2131752452, objArr2, textView4);
            }
        }
        j2.addView(textView4, b1f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            hxb.X(textView5, i6, ewbVar);
            textView5.setTextSize(1, 14.0f);
            gp9.q(textView5, 17, null, 2131752455);
            j2.addView(textView5, b1f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = jwb.b0(am.M(28.0f), jwb.w0(i7, ewbVar));
            dxb M8 = hxb.M(i7);
            linearLayout4.setBackground(b04);
            hxb.j(linearLayout4, b04, M8, null, ewbVar);
            lf0 lf0Var2 = new lf0(context);
            lf0Var2.setRoundRadius(am.M(14.0f));
            zc0 zc0Var2 = new zc0((ewb) null);
            linearLayout4.addView(lf0Var2, b1f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            hxb.X(textView6, i6, ewbVar);
            if (j >= 0) {
                TLRPC.User X12 = li7.s1(i).X1(Long.valueOf(j));
                zc0Var2.q(X12);
                lf0Var2.g(X12, zc0Var2);
                textView6.setText(rjc.r(X12));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
                zc0Var2.p(M0);
                lf0Var2.g(M0, zc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, b1f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            hxb.s(imageView3, i2, ewbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, b1f.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, b1f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        hxb.X(textView7, i6, ewbVar);
        int M9 = am.M(8.0f);
        int i12 = i4;
        int w0 = jwb.w0(i12, ewbVar);
        int w02 = jwb.w0(i12, ewbVar);
        int i13 = jwb.i6;
        int v = jwb.v(w02, jwb.w0(i13, ewbVar));
        pg0 i0 = jwb.i0(M9, M9, M9, M9, w0, v, v);
        dxb M10 = hxb.M(i12);
        dxb p = hxb.p(i12, i13);
        textView7.setBackground(i0);
        hxb.j(textView7, i0, M10, p, ewbVar);
        textView7.setPadding(am.M(16.0f), am.M(14.66f), am.M(16.0f), am.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, b1f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        l61 l61Var = new l61(ewbVar, context, true);
        if (connectedbotstarref.revoked) {
            l61Var.i(jh6.M0(2131752456, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new wo2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) jh6.M0(2131752461, null));
            l61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(l61Var, b1f.o(-1, 48));
        hc6 hc6Var = new hc6(context, ewbVar);
        long j3 = connectedbotstarref.participants;
        hc6Var.setText(j3 <= 0 ? jh6.a0(null, null, 2131752459, rjc.r(X1)) : jh6.G((int) j3, "ChannelAffiliateProgramLinkOpened", rjc.r(X1)));
        hc6Var.setGravity(17);
        hc6Var.setTextSize(1, 12.0f);
        hxb.X(hc6Var, jwb.B6, ewbVar);
        hxb.G(hc6Var, jwb.Xc, ewbVar);
        j2.addView(hc6Var, b1f.t(-1, -2, 49, 14, 12, 14, 2));
        vy0 vy0Var2 = vy0Var;
        vy0Var2.N = j2;
        bf7 bf7Var = new bf7(connectedbotstarref, vy0Var2, ewbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new u81(bf7Var, (byte) 7));
        }
        oh1 oh1Var = new oh1(connectedbotstarref, i, vy0Var2, context, j, ewbVar, bf7Var);
        vy0 vy0Var3 = vy0Var2;
        l61Var.setOnClickListener(oh1Var);
        vy0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            tu0.g(i).n();
            tu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener oh1Var2 = new oh1(i, vy0Var3, ewbVar, linearLayout5, j, context, connectedbotstarref);
            vy0Var3 = vy0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(oh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new cd1((Object) vy0Var3, (Object) connectedbotstarref2, (byte) 1));
        vy0Var3.H(jwb.h5);
        e S = LaunchActivity.S();
        if (!am.R1() && S != null && !am.v1(S)) {
            vy0Var3.U(S);
        }
        vy0Var3.show();
        return vy0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0(ArrayList arrayList, rhc rhcVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        vb vbVar = (vb) p0(getParentActivity());
        ggc ggcVar = new ggc(-2);
        ggcVar.c = vbVar;
        arrayList.add(ggcVar);
        arrayList.add(cc.i(R.drawable.menu_feature_reliable, jh6.M0(2131752482, null), jh6.M0(2131752483, null)));
        arrayList.add(cc.i(R.drawable.menu_feature_transparent, jh6.M0(2131752480, null), jh6.M0(2131752481, null)));
        arrayList.add(cc.i(R.drawable.menu_feature_simple, jh6.M0(2131752478, null), jh6.M0(2131752479, null)));
        arrayList.add(ggc.C(1, null));
        tu0 g = tu0.g(this.currentAccount);
        long j = this.S;
        qu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(ggc.v(jh6.M0(2131752450, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = sh1.b;
                ggc L = ggc.L(sh1.class);
                L.H = connectedbotstarref;
                L.s = true;
                arrayList.add(L);
            }
            if (!d.d || d.g) {
                arrayList.add(ggc.p(29));
                arrayList.add(ggc.p(29));
                arrayList.add(ggc.p(29));
            }
            arrayList.add(ggc.C(2, null));
        }
        ru0 e = tu0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = jh6.M0(2131752449, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) jh6.M0(2131752448, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(jh6.M0(2131752446, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(jh6.M0(2131752445, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(jh6.M0(2131752447, null).concat("v"));
                }
                int i4 = uh1.b;
                ggc L2 = ggc.L(uh1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = sh1.b;
                    ggc L3 = ggc.L(sh1.class);
                    L3.H = obj;
                    L3.s = true;
                    arrayList.add(L3);
                }
                if (e.d || e.h) {
                    arrayList.add(ggc.p(29));
                    arrayList.add(ggc.p(29));
                    arrayList.add(ggc.p(29));
                }
                arrayList.add(ggc.C(3, null));
            }
            wo2 wo2Var = new wo2(R.drawable.arrow_more, 0);
            wo2Var.f = true;
            wo2Var.I = 0.6f;
            wo2Var.J = 0.6f;
            spannableString.setSpan(wo2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new qh1(this, i3, tu0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = uh1.b;
            ggc L22 = ggc.L(uh1.class);
            L22.m = M0;
            L22.n = spannableStringBuilder;
            arrayList.add(L22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(ggc.p(29));
            arrayList.add(ggc.p(29));
            arrayList.add(ggc.p(29));
            arrayList.add(ggc.C(3, null));
        }
        arrayList.add(ggc.k(this.V));
    }

    public final /* synthetic */ void F0(Context context, int i) {
        yb ybVar = this.W;
        if (ybVar != null) {
            Object obj = ybVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                K0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                L0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void G0(TLObject tLObject, ce ceVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            tu0 g = tu0.g(this.currentAccount);
            long j = this.S;
            qu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            li7.s1(i).k4(connectedstarrefbots.users, false);
            for (int i2 = 0; i2 < connectedstarrefbots.connected_bots.size(); i2++) {
                TL_payments.connectedBotStarRef connectedbotstarref = connectedstarrefbots.connected_bots.get(i2);
                int i3 = 0;
                while (true) {
                    if (i3 >= arrayList.size()) {
                        break;
                    }
                    if (((TL_payments.connectedBotStarRef) arrayList.get(i3)).bot_id != connectedbotstarref.bot_id) {
                        i3++;
                    } else if (connectedbotstarref.revoked) {
                        arrayList.remove(i3);
                        d.c = Math.max(d.c - 1, 0);
                    } else {
                        arrayList.set(i3, connectedbotstarref);
                    }
                }
            }
            ru7.f(i).k(ru7.P3, Long.valueOf(d.b));
            d.a();
            ru0 e = tu0.g(this.currentAccount).e(j);
            e.c = 0;
            e.d = false;
            e.i = false;
            e.f = 0L;
            e.j = null;
            e.h = false;
            e.a();
            this.W.O(true);
        }
        ceVar.dismiss();
    }

    public final void H0(TL_payments.connectedBotStarRef connectedbotstarref) {
        ce ceVar = new ce(3, null, getParentActivity());
        ceVar.r(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = li7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new jm(this, ceVar, (byte) 10));
    }

    public final void I0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = jh6.M0(2131748734, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = am.V2(jh6.a0(null, null, 2131748733, rjc.r(user)));
        alertDialog$Builder.j(jh6.M0(2131748732, null), new q11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean J0(Context context, View view, int i) {
        yb ybVar = this.W;
        if (ybVar != null) {
            Object obj = ybVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                uz5 K = uz5.K(this, view);
                K.l(R.drawable.msg_bot, jh6.M0(2131746366, null), new i41(this, X1, (byte) 21), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, jh6.M0(2131752887, null), new i41(this, connectedbotstarref, (byte) 22), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, jh6.M0(2131751721, null), new xw0(this, connectedbotstarref, X1, (byte) 16), false);
                K.m(R.drawable.msg_leave, new bf7(this, context, X1, connectedbotstarref, (byte) 23), jh6.M0(2131748732, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = am.M(238.0f);
        byte b = 4;
        n82 n82Var = new n82(context, b);
        this.V = n82Var;
        hxb.h(jwb.i5, null, n82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        rw4 rw4Var = new rw4(context, 1, 3);
        this.U = rw4Var;
        rw4Var.setImportantForAccessibility(4);
        hw4 hw4Var = this.U.b;
        hw4Var.z = jwb.Uk;
        hw4Var.A = jwb.Vk;
        hw4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, b1f.d(ru7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        k0(jh6.M0(2131752441, null), am.V2(jh6.M0(2131752442, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new q11((Object) this, (Object) context, (byte) 8));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.c.setItemAnimator(he3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yb ybVar;
        int i3 = ru7.P3;
        long j = this.S;
        if (i != i3) {
            if (i == ru7.O3 && ((Long) objArr[0]).longValue() == j && (ybVar = this.W) != null) {
                ybVar.O(true);
                return;
            }
            return;
        }
        if (((Long) objArr[0]).longValue() == j) {
            yb ybVar2 = this.W;
            if (ybVar2 != null) {
                ybVar2.O(true);
            }
            tu0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // p65
    public final df9 l0() {
        yb ybVar = new yb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = ybVar;
        return ybVar;
    }

    @Override // p65
    public final k3b n0() {
        xb xbVar = new xb(getParentActivity(), (byte) 1);
        xbVar.c();
        return xbVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ru7.f(this.currentAccount).b(this, ru7.P3);
        ru7.f(this.currentAccount).b(this, ru7.O3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ru7.f(this.currentAccount).n(this, ru7.P3);
        ru7.f(this.currentAccount).n(this, ru7.O3);
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        rw4 rw4Var = this.U;
        if (rw4Var != null) {
            rw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        rw4 rw4Var = this.U;
        if (rw4Var != null) {
            rw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
