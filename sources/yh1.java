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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yh1 extends p65 implements zu7 {
    public final long S;
    public FrameLayout T;
    public tw4 U;
    public q82 V;
    public zb W;

    public yh1(long j) {
        this.S = j;
        this.N = true;
        this.M = bm.M(60.0f);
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
    public static void J0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, iwb iwbVar, boolean z) {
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
        final vy0 h = op9.h(1, iwbVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout j2 = op9.j(context, 1);
        j2.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, k1f.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        lf0 lf0Var2 = new lf0(context);
        lf0Var2.setRoundRadius(bm.M(30.0f));
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.q(X1);
        lf0Var2.g(X1, zc0Var);
        w7f.a(lf0Var2);
        frameLayout2.addView(lf0Var2, k1f.e(60, 60, dv7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = bm.M(10.0f);
            int i2 = nwb.h5;
            ShapeDrawable b0 = nwb.b0(M, nwb.w0(i2, iwbVar));
            hxb M2 = lxb.M(i2);
            frameLayout3.setBackground(b0);
            lxb.j(frameLayout3, b0, M2, null, iwbVar);
            frameLayout3.setPadding(bm.M(1.33f), bm.M(1.33f), bm.M(1.33f), bm.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = bm.M(10.0f);
            int i3 = nwb.jk;
            ShapeDrawable b02 = nwb.b0(M3, nwb.w0(i3, iwbVar));
            hxb M4 = lxb.M(i3);
            textView2.setBackground(b02);
            lxb.j(textView2, b02, M4, null, iwbVar);
            textView2.setTypeface(bm.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(bm.M(5.33f), 0, bm.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) y7b.I0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(y7b.U0(sb.toString(), 0.75f, new wo2[1]));
            frameLayout3.addView(textView2, k1f.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = bh4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-bm.M(2.0825f));
        int i4 = nwb.E6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(k, i4, iwbVar, mode);
        frameLayout.addView(k, k1f.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, k1f.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        lf0 lf0Var3 = new lf0(context);
        lf0Var3.setRoundRadius(bm.M(30.0f));
        frameLayout4.addView(lf0Var3, k1f.e(60, 60, dv7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = bm.M(10.0f);
        int i5 = nwb.h5;
        Drawable b03 = nwb.b0(M5, nwb.w0(i5, iwbVar));
        hxb M6 = lxb.M(i5);
        frameLayout5.setBackground(b03);
        lxb.j(frameLayout5, b03, M6, null, iwbVar);
        frameLayout5.setPadding(bm.M(1.33f), bm.M(1.33f), bm.M(1.33f), bm.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = bm.M(10.0f);
        int i6 = nwb.Di;
        Drawable b04 = nwb.b0(M7, nwb.w0(i6, iwbVar));
        hxb M8 = lxb.M(i6);
        textView3.setBackground(b04);
        lxb.j(textView3, b04, M8, null, iwbVar);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(bm.M(5.33f), 0, bm.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.J0(starrefprogram.commission_permille)));
        wo2 wo2Var = new wo2(R.drawable.msg_link_1, 0);
        wo2Var.I = 0.65f;
        wo2Var.J = 0.65f;
        wo2Var.H = 0.7f;
        float M9 = bm.M(-2.0f);
        float M10 = bm.M(0.0f);
        wo2Var.r = M9;
        wo2Var.s = M10;
        spannableString.setSpan(wo2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, k1f.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, k1f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        j2.addView(frameLayout, k1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i7 = nwb.G6;
        lxb.X(textView4, i7, iwbVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(kh6.M0(2131752462, null));
        textView4.setTypeface(bm.o());
        j2.addView(textView4, k1f.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = bm.M(28.0f);
        int i8 = nwb.a7;
        ShapeDrawable b05 = nwb.b0(M11, nwb.w0(i8, iwbVar));
        hxb M12 = lxb.M(i8);
        linearLayout2.setBackground(b05);
        lxb.j(linearLayout2, b05, M12, null, iwbVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        lxb.X(textView5, i7, iwbVar);
        textView5.setText(kh6.a0(null, null, 2131752461, gi3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, k1f.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i9 = nwb.r5;
        lxb.s(imageView, i9, iwbVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, k1f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout2, k1f.t(-2, 28, 1, 4, 0, 4, 0));
        w7f.a(linearLayout2);
        TextView textView6 = new TextView(context);
        lxb.X(textView6, i7, iwbVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        dv7.i(textView6);
        SpannableString spannableString2 = new SpannableString(y7b.I0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new pgc(bm.o()), 0, spannableString2.length(), 33);
        textView6.setText(y7b.b1(false, kh6.V(null, null, 2131752471, spannableString2), 0.725f, null));
        TextView m = js8.m(j2, textView6, k1f.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        lxb.X(m, i7, iwbVar);
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        dv7.i(m);
        String r = bkc.r(X1);
        String J0 = fc.J0(starrefprogram.commission_permille);
        int i10 = starrefprogram.duration_months;
        if (i10 <= 0) {
            G = kh6.M0(2131752469, null);
        } else {
            if (i10 < 12 || i10 % 12 != 0) {
                str = r;
                r15 = 0;
                G = kh6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = J0;
                objArr[2] = G;
                m.setText(dy3.m(bm.V2(kh6.a0(null, null, 2131752470, objArr)), m.getPaint().getFontMetricsInt(), r15, null, r15));
                j2.addView(m, k1f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    lxb.X(textView7, i7, iwbVar);
                    textView7.setTextSize(1, 14.0f);
                    op9.q(textView7, 17, null, 2131752454);
                    j2.addView(textView7, k1f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable b06 = nwb.b0(bm.M(28.0f), nwb.w0(i8, iwbVar));
                    hxb M13 = lxb.M(i8);
                    linearLayout3.setBackground(b06);
                    lxb.j(linearLayout3, b06, M13, null, iwbVar);
                    int M14 = bm.M(28.0f);
                    int w0 = nwb.w0(i8, iwbVar);
                    int w02 = nwb.w0(i8, iwbVar);
                    int i11 = nwb.i6;
                    int v = nwb.v(w02, nwb.w0(i11, iwbVar));
                    pg0 i0 = nwb.i0(M14, M14, M14, M14, w0, v, v);
                    hxb M15 = lxb.M(i8);
                    hxb p = lxb.p(i8, i11);
                    linearLayout3.setBackground(i0);
                    lxb.j(linearLayout3, i0, M15, p, iwbVar);
                    lf0 lf0Var4 = new lf0(context);
                    lf0Var4.setRoundRadius(bm.M(14.0f));
                    linearLayout3.addView(lf0Var4, k1f.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    lxb.X(textView8, i7, iwbVar);
                    linearLayout3.addView(textView8, k1f.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    lxb.s(imageView2, i9, iwbVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, k1f.t(-2, -2, 16, 2, 0, 5, 0));
                    j2.addView(linearLayout3, k1f.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    lf0Var = lf0Var4;
                    textView = textView8;
                } else {
                    lf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                l61 l61Var = new l61(iwbVar, context, true);
                l61Var.i(kh6.M0(2131752476, null), false, true);
                j2.addView(l61Var, k1f.o(-1, 48));
                ic6 ic6Var = new ic6(context, iwbVar);
                ic6Var.setText(bm.Q2(kh6.M0(2131752475, null), -1, 0, new ih1(context, (byte) 0), null));
                ic6Var.setGravity(17);
                ic6Var.setTextSize(1, 12.0f);
                lxb.X(ic6Var, nwb.B6, iwbVar);
                lxb.G(ic6Var, nwb.Xc, iwbVar);
                j2.addView(ic6Var, k1f.t(-1, -2, 49, 14, 14, 14, 6));
                h.N = j2;
                final byte b = 0;
                lf0Var2.setOnClickListener(new View.OnClickListener() { // from class: jh1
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
                                    S.presentFragment(ProfileActivity.a3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    vy0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new th1(bundle, vy0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                l61Var.setOnClickListener(new kh1(l61Var, jArr, i, starrefprogram, h, j, z, context, iwbVar, X1));
                h.setOnDismissListener(new h5((byte) 6));
                md7 md7Var = new md7((Object) jArr, i, (Object) lf0Var3, (Object) lf0Var, (Object) textView, (byte) 7);
                md7Var.run();
                if (linearLayout != null) {
                    tu0.g(i).n();
                    tu0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new ve(i, h, iwbVar, linearLayout4, jArr, md7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: jh1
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
                                    S.presentFragment(ProfileActivity.a3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e S2 = LaunchActivity.S();
                                if (S2 != null) {
                                    vy0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    S2.presentFragment(new th1(bundle, vy0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                h.I(i5);
                h.show();
            }
            G = kh6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = J0;
        objArr2[2] = G;
        m.setText(dy3.m(bm.V2(kh6.a0(null, null, 2131752470, objArr2)), m.getPaint().getFontMetricsInt(), r15, null, r15));
        j2.addView(m, k1f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        l61 l61Var2 = new l61(iwbVar, context, true);
        l61Var2.i(kh6.M0(2131752476, null), false, true);
        j2.addView(l61Var2, k1f.o(-1, 48));
        ic6 ic6Var2 = new ic6(context, iwbVar);
        ic6Var2.setText(bm.Q2(kh6.M0(2131752475, null), -1, 0, new ih1(context, (byte) 0), null));
        ic6Var2.setGravity(17);
        ic6Var2.setTextSize(1, 12.0f);
        lxb.X(ic6Var2, nwb.B6, iwbVar);
        lxb.G(ic6Var2, nwb.Xc, iwbVar);
        j2.addView(ic6Var2, k1f.t(-1, -2, 49, 14, 14, 14, 6));
        h.N = j2;
        final byte b3 = 0;
        lf0Var2.setOnClickListener(new View.OnClickListener() { // from class: jh1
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
                            S.presentFragment(ProfileActivity.a3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            vy0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new th1(bundle, vy0Var));
                            break;
                        }
                        break;
                }
            }
        });
        l61Var2.setOnClickListener(new kh1(l61Var2, jArr, i, starrefprogram, h, j, z, context, iwbVar, X1));
        h.setOnDismissListener(new h5((byte) 6));
        md7 md7Var2 = new md7((Object) jArr, i, (Object) lf0Var3, (Object) lf0Var, (Object) textView, (byte) 7);
        md7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: jh1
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
                            S.presentFragment(ProfileActivity.a3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            vy0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            S2.presentFragment(new th1(bundle, vy0Var));
                            break;
                        }
                        break;
                }
            }
        });
        h.I(i5);
        h.show();
    }

    public static vy0 K0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, iwb iwbVar) {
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
        vy0 h = op9.h(1, iwbVar, context, false);
        TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout j2 = op9.j(context, 1);
        j2.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        j2.setClipChildren(false);
        j2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable K = nwb.K(bm.M(40.0f), nwb.w0(connectedbotstarref.revoked ? nwb.lk : nwb.Di, iwbVar));
        hxb M = lxb.M(connectedbotstarref.revoked ? nwb.lk : nwb.Di);
        view.setBackground(K);
        lxb.j(view, K, M, null, iwbVar);
        frameLayout.addView(view, k1f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, k1f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = bm.M(50.0f);
            int i5 = nwb.h5;
            Drawable b0 = nwb.b0(M2, nwb.w0(i5, iwbVar));
            hxb M3 = lxb.M(i5);
            frameLayout2.setBackground(b0);
            lxb.j(frameLayout2, b0, M3, null, iwbVar);
            frameLayout.addView(frameLayout2, k1f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 12.0f);
            Drawable b02 = nwb.b0(bm.M(9.5f), nwb.w0(connectedbotstarref.revoked ? nwb.lk : nwb.jk, iwbVar));
            hxb M4 = lxb.M(connectedbotstarref.revoked ? nwb.lk : nwb.jk);
            textView.setBackground(b02);
            lxb.j(textView, b02, M4, null, iwbVar);
            textView.setTextColor(-1);
            textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            wo2 wo2Var = new wo2(R.drawable.mini_reply_user, 0);
            wo2Var.I = 0.937f;
            wo2Var.J = 0.937f;
            float f = -bm.M(1.33f);
            float M5 = bm.M(1.0f);
            wo2Var.r = f;
            wo2Var.s = M5;
            wo2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, k1f.d(-1, 19.0f, dv7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        j2.addView(frameLayout, k1f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i6 = nwb.G6;
        lxb.X(textView2, i6, iwbVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(kh6.M0(2131752450, null));
        textView2.setTypeface(bm.o());
        j2.addView(textView2, k1f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = bm.M(28.0f);
        int i7 = nwb.a7;
        ShapeDrawable b03 = nwb.b0(M6, nwb.w0(i7, iwbVar));
        hxb M7 = lxb.M(i7);
        linearLayout3.setBackground(b03);
        lxb.j(linearLayout3, b03, M7, null, iwbVar);
        lf0 lf0Var = new lf0(context);
        lf0Var.setRoundRadius(bm.M(14.0f));
        zc0 zc0Var = new zc0((iwb) null);
        linearLayout3.addView(lf0Var, k1f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        lxb.X(textView3, i6, iwbVar);
        textView3.setText(gi3.k(i, connectedbotstarref.bot_id));
        zc0Var.q(X1);
        lf0Var.g(X1, zc0Var);
        linearLayout3.addView(textView3, k1f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i8 = nwb.r5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        lxb.s(imageView2, i8, iwbVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, k1f.t(-2, -2, 16, 5, 0, 8, 0));
        j2.addView(linearLayout3, k1f.t(-2, 28, 1, 4, 0, 4, 0));
        w7f.a(linearLayout3);
        TextView textView4 = new TextView(context);
        lxb.X(textView4, i6, iwbVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(bm.V2(kh6.M0(2131752452, null)));
            vy0Var = h;
            i2 = i8;
            linearLayout = linearLayout3;
        } else {
            int i9 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String J0 = fc.J0(i9);
                String r = bkc.r(X1);
                int i10 = connectedbotstarref.duration_months;
                vy0Var = h;
                i2 = i8;
                if (i10 <= 0) {
                    G2 = kh6.M0(2131752469, null);
                    c2 = 0;
                } else if (i10 < 12 || i10 % 12 != 0) {
                    c2 = 0;
                    G2 = kh6.G(i10, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = kh6.G(i10 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = J0;
                objArr[1] = r;
                objArr[2] = G2;
                op9.r(null, null, 2131752453, objArr, textView4);
            } else {
                vy0Var = h;
                i2 = i8;
                String J02 = fc.J0(i9);
                String r2 = bkc.r(X1);
                int i11 = connectedbotstarref.duration_months;
                if (i11 <= 0) {
                    G = kh6.M0(2131752469, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i11 < 12 || i11 % 12 != 0) {
                        c = 0;
                        G = kh6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = kh6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = J02;
                objArr2[1] = r2;
                objArr2[2] = G;
                op9.r(null, null, 2131752451, objArr2, textView4);
            }
        }
        j2.addView(textView4, k1f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i7;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            lxb.X(textView5, i6, iwbVar);
            textView5.setTextSize(1, 14.0f);
            op9.q(textView5, 17, null, 2131752454);
            j2.addView(textView5, k1f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable b04 = nwb.b0(bm.M(28.0f), nwb.w0(i7, iwbVar));
            hxb M8 = lxb.M(i7);
            linearLayout4.setBackground(b04);
            lxb.j(linearLayout4, b04, M8, null, iwbVar);
            lf0 lf0Var2 = new lf0(context);
            lf0Var2.setRoundRadius(bm.M(14.0f));
            zc0 zc0Var2 = new zc0((iwb) null);
            linearLayout4.addView(lf0Var2, k1f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            lxb.X(textView6, i6, iwbVar);
            if (j >= 0) {
                TLRPC.User X12 = xi7.s1(i).X1(Long.valueOf(j));
                zc0Var2.q(X12);
                lf0Var2.g(X12, zc0Var2);
                textView6.setText(bkc.r(X12));
                i4 = i7;
            } else {
                i4 = i7;
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
                zc0Var2.p(M0);
                lf0Var2.g(M0, zc0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, k1f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            lxb.s(imageView3, i2, iwbVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, k1f.t(-2, -2, 16, 2, 0, 5, 0));
            j2.addView(linearLayout4, k1f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        lxb.X(textView7, i6, iwbVar);
        int M9 = bm.M(8.0f);
        int i12 = i4;
        int w0 = nwb.w0(i12, iwbVar);
        int w02 = nwb.w0(i12, iwbVar);
        int i13 = nwb.i6;
        int v = nwb.v(w02, nwb.w0(i13, iwbVar));
        pg0 i0 = nwb.i0(M9, M9, M9, M9, w0, v, v);
        hxb M10 = lxb.M(i12);
        hxb p = lxb.p(i12, i13);
        textView7.setBackground(i0);
        lxb.j(textView7, i0, M10, p, iwbVar);
        textView7.setPadding(bm.M(16.0f), bm.M(14.66f), bm.M(16.0f), bm.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        j2.addView(textView7, k1f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        l61 l61Var = new l61(iwbVar, context, true);
        if (connectedbotstarref.revoked) {
            l61Var.i(kh6.M0(2131752455, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new wo2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) kh6.M0(2131752460, null));
            l61Var.i(spannableStringBuilder2, false, true);
        }
        j2.addView(l61Var, k1f.o(-1, 48));
        ic6 ic6Var = new ic6(context, iwbVar);
        long j3 = connectedbotstarref.participants;
        ic6Var.setText(j3 <= 0 ? kh6.a0(null, null, 2131752458, bkc.r(X1)) : kh6.G((int) j3, "ChannelAffiliateProgramLinkOpened", bkc.r(X1)));
        ic6Var.setGravity(17);
        ic6Var.setTextSize(1, 12.0f);
        lxb.X(ic6Var, nwb.B6, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        j2.addView(ic6Var, k1f.t(-1, -2, 49, 14, 12, 14, 2));
        vy0 vy0Var2 = vy0Var;
        vy0Var2.N = j2;
        nf7 nf7Var = new nf7(connectedbotstarref, vy0Var2, iwbVar, X1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new u81(nf7Var, (byte) 7));
        }
        qh1 qh1Var = new qh1(connectedbotstarref, i, vy0Var2, context, j, iwbVar, nf7Var);
        vy0 vy0Var3 = vy0Var2;
        l61Var.setOnClickListener(qh1Var);
        vy0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            tu0.g(i).n();
            tu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener qh1Var2 = new qh1(i, vy0Var3, iwbVar, linearLayout5, j, context, connectedbotstarref);
            vy0Var3 = vy0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(qh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new cd1((Object) vy0Var3, (Object) connectedbotstarref2, (byte) 1));
        vy0Var3.I(nwb.h5);
        e S = LaunchActivity.S();
        if (!bm.R1() && S != null && !bm.v1(S)) {
            vy0Var3.U(S);
        }
        vy0Var3.show();
        return vy0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0(ArrayList arrayList, bic bicVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) o0(getParentActivity());
        sgc sgcVar = new sgc(-2);
        sgcVar.c = wbVar;
        arrayList.add(sgcVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, kh6.M0(2131752481, null), kh6.M0(2131752482, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, kh6.M0(2131752479, null), kh6.M0(2131752480, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, kh6.M0(2131752477, null), kh6.M0(2131752478, null)));
        arrayList.add(sgc.C(1, null));
        tu0 g = tu0.g(this.currentAccount);
        long j = this.S;
        qu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(sgc.v(kh6.M0(2131752449, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = uh1.b;
                sgc L = sgc.L(uh1.class);
                L.H = connectedbotstarref;
                L.s = true;
                arrayList.add(L);
            }
            if (!d.d || d.g) {
                arrayList.add(sgc.p(29));
                arrayList.add(sgc.p(29));
                arrayList.add(sgc.p(29));
            }
            arrayList.add(sgc.C(2, null));
        }
        ru0 e = tu0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = kh6.M0(2131752448, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) kh6.M0(2131752447, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(kh6.M0(2131752445, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(kh6.M0(2131752444, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(kh6.M0(2131752446, null).concat("v"));
                }
                int i4 = wh1.b;
                sgc L2 = sgc.L(wh1.class);
                L2.m = M0;
                L2.n = spannableStringBuilder;
                arrayList.add(L2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = uh1.b;
                    sgc L3 = sgc.L(uh1.class);
                    L3.H = obj;
                    L3.s = true;
                    arrayList.add(L3);
                }
                if (e.d || e.h) {
                    arrayList.add(sgc.p(29));
                    arrayList.add(sgc.p(29));
                    arrayList.add(sgc.p(29));
                }
                arrayList.add(sgc.C(3, null));
            }
            wo2 wo2Var = new wo2(R.drawable.arrow_more, 0);
            wo2Var.f = true;
            wo2Var.I = 0.6f;
            wo2Var.J = 0.6f;
            spannableString.setSpan(wo2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new sh1(this, i3, tu0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = wh1.b;
            sgc L22 = sgc.L(wh1.class);
            L22.m = M0;
            L22.n = spannableStringBuilder;
            arrayList.add(L22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(sgc.p(29));
            arrayList.add(sgc.p(29));
            arrayList.add(sgc.p(29));
            arrayList.add(sgc.C(3, null));
        }
        arrayList.add(sgc.k(this.V));
    }

    public final /* synthetic */ void E0(Context context, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                J0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                K0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void F0(TLObject tLObject, de deVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            tu0 g = tu0.g(this.currentAccount);
            long j = this.S;
            qu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            xi7.s1(i).k4(connectedstarrefbots.users, false);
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
            dv7.f(i).k(dv7.P3, Long.valueOf(d.b));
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
        deVar.dismiss();
    }

    public final void G0(TL_payments.connectedBotStarRef connectedbotstarref) {
        de deVar = new de(3, null, getParentActivity());
        deVar.r(200L);
        TL_payments.editConnectedStarRefBot editconnectedstarrefbot = new TL_payments.editConnectedStarRefBot();
        editconnectedstarrefbot.link = connectedbotstarref.url;
        editconnectedstarrefbot.peer = xi7.s1(this.currentAccount).j1(this.S);
        editconnectedstarrefbot.revoked = true;
        getConnectionsManager().sendRequest(editconnectedstarrefbot, new km(this, deVar, (byte) 10));
    }

    public final void H0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = kh6.M0(2131748742, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0(null, null, 2131748741, bkc.r(user)));
        alertDialog$Builder.j(kh6.M0(2131748740, null), new q11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean I0(Context context, View view, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(connectedbotstarref.bot_id));
                wz5 K = wz5.K(this, view);
                K.l(R.drawable.msg_bot, kh6.M0(2131746374, null), new i41(this, X1, (byte) 21), X1.bot_has_main_app);
                K.l(R.drawable.msg_bot, kh6.M0(2131752886, null), new i41(this, connectedbotstarref, (byte) 22), !X1.bot_has_main_app);
                K.b(R.drawable.msg_link2, kh6.M0(2131751720, null), new cw0(this, connectedbotstarref, X1, (byte) 17), false);
                K.m(R.drawable.msg_leave, new nf7(this, context, X1, connectedbotstarref, (byte) 23), kh6.M0(2131748740, null), !connectedbotstarref.revoked, true);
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
        this.F = bm.M(238.0f);
        byte b = 4;
        q82 q82Var = new q82(context, b);
        this.V = q82Var;
        lxb.h(nwb.i5, null, q82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        tw4 tw4Var = new tw4(context, 1, 3);
        this.U = tw4Var;
        tw4Var.setImportantForAccessibility(4);
        jw4 jw4Var = this.U.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, k1f.d(dv7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(kh6.M0(2131752440, null), bm.V2(kh6.M0(2131752441, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new q11((Object) this, (Object) context, (byte) 8));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.c.setItemAnimator(je3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = dv7.P3;
        long j = this.S;
        if (i != i3) {
            if (i == dv7.O3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.W) != null) {
                zbVar.O(true);
                return;
            }
            return;
        }
        if (((Long) objArr[0]).longValue() == j) {
            zb zbVar2 = this.W;
            if (zbVar2 != null) {
                zbVar2.O(true);
            }
            tu0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // p65
    public final mf9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = zbVar;
        return zbVar;
    }

    @Override // p65
    public final o3b m0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.P3);
        dv7.f(this.currentAccount).b(this, dv7.O3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.P3);
        dv7.f(this.currentAccount).n(this, dv7.O3);
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        tw4 tw4Var = this.U;
        if (tw4Var != null) {
            tw4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // p65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        tw4 tw4Var = this.U;
        if (tw4Var != null) {
            tw4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
