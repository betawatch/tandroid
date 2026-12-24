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
import org.telegram.tlgen.TLMethod_payments_editConnectedStarRefBot;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wh1 extends s75 implements tw7 {
    public final long S;
    public FrameLayout T;
    public ox4 U;
    public i82 V;
    public zb W;

    public wh1(long j) {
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
    public static void K0(Context context, int i, final TL_payments.starRefProgram starrefprogram, long j, k0c k0cVar, boolean z) {
        long[] jArr;
        String str;
        ?? r15;
        String G;
        mf0 mf0Var;
        TextView textView;
        LinearLayout linearLayout;
        if (starrefprogram == null || context == null) {
            return;
        }
        final ry0 g = nu9.g(1, k0cVar, context, false);
        long[] jArr2 = {j};
        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(starrefprogram.bot_id));
        LinearLayout i2 = nu9.i(context, 1);
        i2.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        i2.setClipChildren(false);
        i2.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipToPadding(false);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipToPadding(false);
        frameLayout2.setClipChildren(false);
        frameLayout.addView(frameLayout2, n6f.d(60, 60.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var2 = new mf0(context);
        mf0Var2.setRoundRadius(bm.M(30.0f));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.q(Z1);
        mf0Var2.g(Z1, ad0Var);
        bdf.a(mf0Var2);
        frameLayout2.addView(mf0Var2, n6f.e(60, 60, xw7.D1));
        if (starrefprogram.daily_revenue_per_user.positive()) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = bm.M(10.0f);
            int i3 = p0c.b5;
            ShapeDrawable Z = p0c.Z(M, p0c.u0(i3, k0cVar));
            n1c M2 = r1c.M(i3);
            frameLayout3.setBackground(Z);
            r1c.j(frameLayout3, Z, M2, null, k0cVar);
            frameLayout3.setPadding(bm.M(1.33f), bm.M(1.33f), bm.M(1.33f), bm.M(1.33f));
            TextView textView2 = new TextView(context);
            int M3 = bm.M(10.0f);
            int i4 = p0c.dk;
            ShapeDrawable Z2 = p0c.Z(M3, p0c.u0(i4, k0cVar));
            n1c M4 = r1c.M(i4);
            textView2.setBackground(Z2);
            r1c.j(textView2, Z2, M4, null, k0cVar);
            textView2.setTypeface(bm.o());
            textView2.setTextSize(1, 10.0f);
            textView2.setPadding(bm.M(5.33f), 0, bm.M(5.33f), 0);
            textView2.setTextColor(-1);
            textView2.setGravity(17);
            StringBuilder sb = new StringBuilder("⭐️ ");
            jArr = jArr2;
            sb.append((Object) fbb.J0(starrefprogram.daily_revenue_per_user, 1.0f, ','));
            textView2.setText(fbb.V0(sb.toString(), 0.75f, new gp2[1]));
            frameLayout3.addView(textView2, n6f.c(15.66f, -2));
            frameLayout2.addView(frameLayout3, n6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        } else {
            jArr = jArr2;
        }
        ImageView k = ho4.k(context, R.drawable.msg_arrow_avatar);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        k.setScaleType(scaleType);
        k.setTranslationX(-bm.M(2.0825f));
        int i5 = p0c.y6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(k, i5, k0cVar, mode);
        frameLayout.addView(k, n6f.d(36, 60.0f, 17, 60.0f, 0.0f, 60.0f, 0.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        frameLayout.addView(frameLayout4, n6f.d(60, 60.0f, 21, 0.0f, 0.0f, 5.66f, 0.0f));
        mf0 mf0Var3 = new mf0(context);
        mf0Var3.setRoundRadius(bm.M(30.0f));
        frameLayout4.addView(mf0Var3, n6f.e(60, 60, xw7.D1));
        FrameLayout frameLayout5 = new FrameLayout(context);
        int M5 = bm.M(10.0f);
        int i6 = p0c.b5;
        Drawable Z3 = p0c.Z(M5, p0c.u0(i6, k0cVar));
        n1c M6 = r1c.M(i6);
        frameLayout5.setBackground(Z3);
        r1c.j(frameLayout5, Z3, M6, null, k0cVar);
        frameLayout5.setPadding(bm.M(1.33f), bm.M(1.33f), bm.M(1.33f), bm.M(1.33f));
        TextView textView3 = new TextView(context);
        int M7 = bm.M(10.0f);
        int i7 = p0c.xi;
        Drawable Z4 = p0c.Z(M7, p0c.u0(i7, k0cVar));
        n1c M8 = r1c.M(i7);
        textView3.setBackground(Z4);
        r1c.j(textView3, Z4, M8, null, k0cVar);
        textView3.setTypeface(bm.o());
        textView3.setTextSize(1, 10.0f);
        textView3.setPadding(bm.M(5.33f), 0, bm.M(5.33f), 0);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        SpannableString spannableString = new SpannableString("s " + ((Object) fc.K0(starrefprogram.commission_permille)));
        gp2 gp2Var = new gp2(R.drawable.msg_link_1, 0);
        gp2Var.I = 0.65f;
        gp2Var.J = 0.65f;
        gp2Var.H = 0.7f;
        float M9 = bm.M(-2.0f);
        float M10 = bm.M(0.0f);
        gp2Var.r = M9;
        gp2Var.s = M10;
        spannableString.setSpan(gp2Var, 0, 1, 33);
        textView3.setText(spannableString);
        frameLayout5.addView(textView3, n6f.c(15.66f, -2));
        frameLayout4.addView(frameLayout5, n6f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, -4.0f));
        i2.addView(frameLayout, n6f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        int i8 = p0c.A6;
        r1c.X(textView4, i8, k0cVar);
        textView4.setTextSize(1, 20.0f);
        textView4.setGravity(17);
        textView4.setText(wi6.M0(2131752463, null));
        textView4.setTypeface(bm.o());
        i2.addView(textView4, n6f.k(0.0f, 21.0f, 0.0f, 9.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        int M11 = bm.M(28.0f);
        int i9 = p0c.U6;
        ShapeDrawable Z5 = p0c.Z(M11, p0c.u0(i9, k0cVar));
        n1c M12 = r1c.M(i9);
        linearLayout2.setBackground(Z5);
        r1c.j(linearLayout2, Z5, M12, null, k0cVar);
        TextView textView5 = new TextView(context);
        textView5.setTextSize(1, 13.0f);
        r1c.X(textView5, i8, k0cVar);
        textView5.setText(wi6.a0(null, null, 2131752462, qi3.k(i, starrefprogram.bot_id)));
        linearLayout2.addView(textView5, n6f.t(-2, -2, 16, 11, 0, 0, 0));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(scaleType);
        int i10 = p0c.l5;
        r1c.s(imageView, i10, k0cVar, mode);
        imageView.setImageResource(R.drawable.settings_arrow);
        imageView.setScaleX(1.2f);
        imageView.setScaleY(1.2f);
        linearLayout2.addView(imageView, n6f.t(-2, -2, 16, 5, 0, 8, 0));
        i2.addView(linearLayout2, n6f.t(-2, 28, 1, 4, 0, 4, 0));
        bdf.a(linearLayout2);
        TextView textView6 = new TextView(context);
        r1c.X(textView6, i8, k0cVar);
        textView6.setTextSize(1, 14.0f);
        textView6.setGravity(17);
        xw7.i(textView6);
        SpannableString spannableString2 = new SpannableString(fbb.J0(starrefprogram.daily_revenue_per_user, 0.95f, ','));
        spannableString2.setSpan(new vkc(bm.o()), 0, spannableString2.length(), 33);
        textView6.setText(fbb.c1(false, wi6.V(null, null, 2131752472, spannableString2), 0.725f, null));
        TextView j2 = nu9.j(i2, textView6, n6f.k(0.0f, 10.0f, 0.0f, 20.0f, -1, -2), context);
        r1c.X(j2, i8, k0cVar);
        j2.setTextSize(1, 14.0f);
        j2.setGravity(17);
        xw7.i(j2);
        String r = moc.r(Z1);
        String K0 = fc.K0(starrefprogram.commission_permille);
        int i11 = starrefprogram.duration_months;
        if (i11 <= 0) {
            G = wi6.M0(2131752470, null);
        } else {
            if (i11 < 12 || i11 % 12 != 0) {
                str = r;
                r15 = 0;
                G = wi6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                Object[] objArr = new Object[3];
                objArr[r15] = str;
                objArr[1] = K0;
                objArr[2] = G;
                j2.setText(sy3.m(bm.W2(wi6.a0(null, null, 2131752471, objArr)), j2.getPaint().getFontMetricsInt(), r15, null, r15));
                i2.addView(j2, n6f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
                if (j < 0) {
                    TextView textView7 = new TextView(context);
                    r1c.X(textView7, i8, k0cVar);
                    textView7.setTextSize(1, 14.0f);
                    nu9.q(textView7, 17, null, 2131752455);
                    i2.addView(textView7, n6f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(0);
                    ShapeDrawable Z6 = p0c.Z(bm.M(28.0f), p0c.u0(i9, k0cVar));
                    n1c M13 = r1c.M(i9);
                    linearLayout3.setBackground(Z6);
                    r1c.j(linearLayout3, Z6, M13, null, k0cVar);
                    int M14 = bm.M(28.0f);
                    int u0 = p0c.u0(i9, k0cVar);
                    int u02 = p0c.u0(i9, k0cVar);
                    int i12 = p0c.c6;
                    int s = p0c.s(u02, p0c.u0(i12, k0cVar));
                    tx9 h0 = p0c.h0(M14, M14, M14, M14, u0, s, s);
                    n1c M15 = r1c.M(i9);
                    n1c p = r1c.p(i9, i12);
                    linearLayout3.setBackground(h0);
                    r1c.j(linearLayout3, h0, M15, p, k0cVar);
                    mf0 mf0Var4 = new mf0(context);
                    mf0Var4.setRoundRadius(bm.M(14.0f));
                    linearLayout3.addView(mf0Var4, n6f.o(28, 28));
                    TextView textView8 = new TextView(context);
                    textView8.setTextSize(1, 13.0f);
                    r1c.X(textView8, i8, k0cVar);
                    linearLayout3.addView(textView8, n6f.t(-2, -2, 16, 6, 0, 0, 0));
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setScaleType(scaleType);
                    r1c.s(imageView2, i10, k0cVar, mode);
                    imageView2.setImageResource(R.drawable.arrows_select);
                    linearLayout3.addView(imageView2, n6f.t(-2, -2, 16, 2, 0, 5, 0));
                    i2.addView(linearLayout3, n6f.t(-2, 28, 1, 0, 11, 0, 20));
                    linearLayout = linearLayout3;
                    mf0Var = mf0Var4;
                    textView = textView8;
                } else {
                    mf0Var = null;
                    textView = null;
                    linearLayout = null;
                }
                l61 l61Var = new l61(k0cVar, context, true);
                l61Var.i(wi6.M0(2131752477, null), false, true);
                i2.addView(l61Var, n6f.o(-1, 48));
                ud6 ud6Var = new ud6(context, k0cVar);
                ud6Var.setText(bm.R2(wi6.M0(2131752476, null), -1, 0, new gh1(context, (byte) 0), null));
                ud6Var.setGravity(17);
                ud6Var.setTextSize(1, 12.0f);
                r1c.X(ud6Var, p0c.v6, k0cVar);
                r1c.G(ud6Var, p0c.Rc, k0cVar);
                i2.addView(ud6Var, n6f.t(-1, -2, 49, 14, 14, 14, 6));
                g.N = i2;
                final byte b = 0;
                mf0Var2.setOnClickListener(new View.OnClickListener() { // from class: hh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b2 = b;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        ry0 ry0Var = g;
                        switch (b2) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    ry0Var.dismiss();
                                    T.presentFragment(ProfileActivity.d3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    ry0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    T2.presentFragment(new rh1(bundle, ry0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                l61Var.setOnClickListener(new ih1(l61Var, jArr, i, starrefprogram, g, j, z, context, k0cVar, Z1));
                g.setOnDismissListener(new h5((byte) 6));
                ef7 ef7Var = new ef7((Object) jArr, i, (Object) mf0Var3, (Object) mf0Var, (Object) textView, (byte) 7);
                ef7Var.run();
                if (linearLayout != null) {
                    pu0.g(i).n();
                    pu0.g(i).o();
                    LinearLayout linearLayout4 = linearLayout;
                    linearLayout4.setOnClickListener(new ve(i, g, k0cVar, linearLayout4, jArr, ef7Var));
                }
                final byte b2 = 1;
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: hh1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b22 = b2;
                        TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                        ry0 ry0Var = g;
                        switch (b22) {
                            case 0:
                                e T = LaunchActivity.T();
                                if (T != null) {
                                    ry0Var.dismiss();
                                    T.presentFragment(ProfileActivity.d3(starrefprogram2.bot_id));
                                    break;
                                }
                                break;
                            default:
                                e T2 = LaunchActivity.T();
                                if (T2 != null) {
                                    ry0Var.dismiss();
                                    Bundle bundle = new Bundle();
                                    bundle.putLong("user_id", starrefprogram2.bot_id);
                                    T2.presentFragment(new rh1(bundle, ry0Var));
                                    break;
                                }
                                break;
                        }
                    }
                });
                g.H(i6);
                g.show();
            }
            G = wi6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
        }
        str = r;
        r15 = 0;
        Object[] objArr2 = new Object[3];
        objArr2[r15] = str;
        objArr2[1] = K0;
        objArr2[2] = G;
        j2.setText(sy3.m(bm.W2(wi6.a0(null, null, 2131752471, objArr2)), j2.getPaint().getFontMetricsInt(), r15, null, r15));
        i2.addView(j2, n6f.k(0.0f, 0.0f, 0.0f, 22.0f, -1, -2));
        if (j < 0) {
        }
        l61 l61Var2 = new l61(k0cVar, context, true);
        l61Var2.i(wi6.M0(2131752477, null), false, true);
        i2.addView(l61Var2, n6f.o(-1, 48));
        ud6 ud6Var2 = new ud6(context, k0cVar);
        ud6Var2.setText(bm.R2(wi6.M0(2131752476, null), -1, 0, new gh1(context, (byte) 0), null));
        ud6Var2.setGravity(17);
        ud6Var2.setTextSize(1, 12.0f);
        r1c.X(ud6Var2, p0c.v6, k0cVar);
        r1c.G(ud6Var2, p0c.Rc, k0cVar);
        i2.addView(ud6Var2, n6f.t(-1, -2, 49, 14, 14, 14, 6));
        g.N = i2;
        final byte b3 = 0;
        mf0Var2.setOnClickListener(new View.OnClickListener() { // from class: hh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b22 = b3;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                ry0 ry0Var = g;
                switch (b22) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ry0Var.dismiss();
                            T.presentFragment(ProfileActivity.d3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            ry0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            T2.presentFragment(new rh1(bundle, ry0Var));
                            break;
                        }
                        break;
                }
            }
        });
        l61Var2.setOnClickListener(new ih1(l61Var2, jArr, i, starrefprogram, g, j, z, context, k0cVar, Z1));
        g.setOnDismissListener(new h5((byte) 6));
        ef7 ef7Var2 = new ef7((Object) jArr, i, (Object) mf0Var3, (Object) mf0Var, (Object) textView, (byte) 7);
        ef7Var2.run();
        if (linearLayout != null) {
        }
        final byte b22 = 1;
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: hh1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b222 = b22;
                TL_payments.starRefProgram starrefprogram2 = starrefprogram;
                ry0 ry0Var = g;
                switch (b222) {
                    case 0:
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ry0Var.dismiss();
                            T.presentFragment(ProfileActivity.d3(starrefprogram2.bot_id));
                            break;
                        }
                        break;
                    default:
                        e T2 = LaunchActivity.T();
                        if (T2 != null) {
                            ry0Var.dismiss();
                            Bundle bundle = new Bundle();
                            bundle.putLong("user_id", starrefprogram2.bot_id);
                            T2.presentFragment(new rh1(bundle, ry0Var));
                            break;
                        }
                        break;
                }
            }
        });
        g.H(i6);
        g.show();
    }

    public static ry0 L0(Context context, int i, TL_payments.connectedBotStarRef connectedbotstarref, long j, k0c k0cVar) {
        ImageView.ScaleType scaleType;
        LinearLayout linearLayout;
        ry0 ry0Var;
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
        ry0 g = nu9.g(1, k0cVar, context, false);
        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(connectedbotstarref.bot_id));
        LinearLayout i5 = nu9.i(context, 1);
        i5.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        i5.setClipChildren(false);
        i5.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(context);
        View view = new View(context);
        Drawable I = p0c.I(bm.M(40.0f), p0c.u0(connectedbotstarref.revoked ? p0c.fk : p0c.xi, k0cVar));
        n1c M = r1c.M(connectedbotstarref.revoked ? p0c.fk : p0c.xi);
        view.setBackground(I);
        r1c.j(view, I, M, null, k0cVar);
        frameLayout.addView(view, n6f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType2);
        imageView.setImageResource(connectedbotstarref.revoked ? R.drawable.msg_link_2 : R.drawable.msg_limit_links);
        imageView.setScaleX(connectedbotstarref.revoked ? 2.0f : 1.8f);
        imageView.setScaleY(connectedbotstarref.revoked ? 2.0f : 1.8f);
        frameLayout.addView(imageView, n6f.d(80, 80.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f));
        if (connectedbotstarref.participants > 0) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            int M2 = bm.M(50.0f);
            int i6 = p0c.b5;
            Drawable Z = p0c.Z(M2, p0c.u0(i6, k0cVar));
            n1c M3 = r1c.M(i6);
            frameLayout2.setBackground(Z);
            r1c.j(frameLayout2, Z, M3, null, k0cVar);
            frameLayout.addView(frameLayout2, n6f.d(-2, -2.0f, 49, 0.0f, 66.0f, 0.0f, 0.0f));
            TextView textView = new TextView(context);
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 12.0f);
            Drawable Z2 = p0c.Z(bm.M(9.5f), p0c.u0(connectedbotstarref.revoked ? p0c.fk : p0c.dk, k0cVar));
            n1c M4 = r1c.M(connectedbotstarref.revoked ? p0c.fk : p0c.dk);
            textView.setBackground(Z2);
            r1c.j(textView, Z2, M4, null, k0cVar);
            textView.setTextColor(-1);
            textView.setPadding(bm.M(6.66f), 0, bm.M(6.66f), 0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "s ");
            gp2 gp2Var = new gp2(R.drawable.mini_reply_user, 0);
            gp2Var.I = 0.937f;
            gp2Var.J = 0.937f;
            float f = -bm.M(1.33f);
            float M5 = bm.M(1.0f);
            gp2Var.r = f;
            gp2Var.s = M5;
            gp2Var.H = 0.8f;
            scaleType = scaleType2;
            spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) String.valueOf(connectedbotstarref.participants));
            textView.setText(spannableStringBuilder);
            textView.setGravity(17);
            frameLayout2.addView(textView, n6f.d(-1, 19.0f, xw7.D1, 1.33f, 1.33f, 1.33f, 1.33f));
        } else {
            scaleType = scaleType2;
        }
        i5.addView(frameLayout, n6f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView2 = new TextView(context);
        int i7 = p0c.A6;
        r1c.X(textView2, i7, k0cVar);
        textView2.setTextSize(1, 20.0f);
        textView2.setGravity(17);
        textView2.setText(wi6.M0(2131752451, null));
        textView2.setTypeface(bm.o());
        i5.addView(textView2, n6f.k(20.0f, 16.0f, 20.0f, 9.33f, -1, -2));
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(0);
        int M6 = bm.M(28.0f);
        int i8 = p0c.U6;
        ShapeDrawable Z3 = p0c.Z(M6, p0c.u0(i8, k0cVar));
        n1c M7 = r1c.M(i8);
        linearLayout3.setBackground(Z3);
        r1c.j(linearLayout3, Z3, M7, null, k0cVar);
        mf0 mf0Var = new mf0(context);
        mf0Var.setRoundRadius(bm.M(14.0f));
        ad0 ad0Var = new ad0((k0c) null);
        linearLayout3.addView(mf0Var, n6f.o(28, 28));
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 13.0f);
        r1c.X(textView3, i7, k0cVar);
        textView3.setText(qi3.k(i, connectedbotstarref.bot_id));
        ad0Var.q(Z1);
        mf0Var.g(Z1, ad0Var);
        linearLayout3.addView(textView3, n6f.t(-2, -2, 16, 6, 0, 0, 0));
        ImageView imageView2 = new ImageView(context);
        ImageView.ScaleType scaleType3 = scaleType;
        imageView2.setScaleType(scaleType3);
        int i9 = p0c.l5;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView2, i9, k0cVar, mode);
        imageView2.setImageResource(R.drawable.settings_arrow);
        imageView2.setScaleX(1.2f);
        imageView2.setScaleY(1.2f);
        linearLayout3.addView(imageView2, n6f.t(-2, -2, 16, 5, 0, 8, 0));
        i5.addView(linearLayout3, n6f.t(-2, 28, 1, 4, 0, 4, 0));
        bdf.a(linearLayout3);
        TextView textView4 = new TextView(context);
        r1c.X(textView4, i7, k0cVar);
        textView4.setTextSize(1, 14.0f);
        textView4.setGravity(17);
        if (connectedbotstarref.revoked) {
            textView4.setText(bm.W2(wi6.M0(2131752453, null)));
            ry0Var = g;
            i2 = i9;
            linearLayout = linearLayout3;
        } else {
            int i10 = connectedbotstarref.commission_permille;
            linearLayout = linearLayout3;
            if (j < 0) {
                String K0 = fc.K0(i10);
                String r = moc.r(Z1);
                int i11 = connectedbotstarref.duration_months;
                ry0Var = g;
                i2 = i9;
                if (i11 <= 0) {
                    G2 = wi6.M0(2131752470, null);
                    c2 = 0;
                } else if (i11 < 12 || i11 % 12 != 0) {
                    c2 = 0;
                    G2 = wi6.G(i11, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                } else {
                    c2 = 0;
                    G2 = wi6.G(i11 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                }
                Object[] objArr = new Object[3];
                objArr[c2] = K0;
                objArr[1] = r;
                objArr[2] = G2;
                nu9.r(null, null, 2131752454, objArr, textView4);
            } else {
                ry0Var = g;
                i2 = i9;
                String K02 = fc.K0(i10);
                String r2 = moc.r(Z1);
                int i12 = connectedbotstarref.duration_months;
                if (i12 <= 0) {
                    G = wi6.M0(2131752470, null);
                    i3 = 3;
                    c = 0;
                } else {
                    if (i12 < 12 || i12 % 12 != 0) {
                        c = 0;
                        G = wi6.G(i12, "ChannelAffiliateProgramJoinText_Months", new Object[0]);
                    } else {
                        c = 0;
                        G = wi6.G(i12 / 12, "ChannelAffiliateProgramJoinText_Years", new Object[0]);
                    }
                    i3 = 3;
                }
                Object[] objArr2 = new Object[i3];
                objArr2[c] = K02;
                objArr2[1] = r2;
                objArr2[2] = G;
                nu9.r(null, null, 2131752452, objArr2, textView4);
            }
        }
        i5.addView(textView4, n6f.k(20.0f, 19.0f, 20.0f, 18.0f, -1, -2));
        if (connectedbotstarref.revoked) {
            i4 = i8;
            linearLayout2 = null;
        } else {
            TextView textView5 = new TextView(context);
            r1c.X(textView5, i7, k0cVar);
            textView5.setTextSize(1, 14.0f);
            nu9.q(textView5, 17, null, 2131752455);
            i5.addView(textView5, n6f.k(20.0f, 0.0f, 20.0f, 0.0f, -1, -2));
            LinearLayout linearLayout4 = new LinearLayout(context);
            linearLayout4.setOrientation(0);
            Drawable Z4 = p0c.Z(bm.M(28.0f), p0c.u0(i8, k0cVar));
            n1c M8 = r1c.M(i8);
            linearLayout4.setBackground(Z4);
            r1c.j(linearLayout4, Z4, M8, null, k0cVar);
            mf0 mf0Var2 = new mf0(context);
            mf0Var2.setRoundRadius(bm.M(14.0f));
            ad0 ad0Var2 = new ad0((k0c) null);
            linearLayout4.addView(mf0Var2, n6f.o(28, 28));
            TextView textView6 = new TextView(context);
            textView6.setTextSize(1, 13.0f);
            r1c.X(textView6, i7, k0cVar);
            if (j >= 0) {
                TLRPC.User Z12 = pk7.u1(i).Z1(Long.valueOf(j));
                ad0Var2.q(Z12);
                mf0Var2.g(Z12, ad0Var2);
                textView6.setText(moc.r(Z12));
                i4 = i8;
            } else {
                i4 = i8;
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
                ad0Var2.p(M0);
                mf0Var2.g(M0, ad0Var2);
                textView6.setText(M0 == null ? "" : M0.title);
            }
            linearLayout4.addView(textView6, n6f.t(-2, -2, 16, 6, 0, 0, 0));
            ImageView imageView3 = new ImageView(context);
            imageView3.setScaleType(scaleType3);
            r1c.s(imageView3, i2, k0cVar, mode);
            imageView3.setImageResource(R.drawable.arrows_select);
            linearLayout4.addView(imageView3, n6f.t(-2, -2, 16, 2, 0, 5, 0));
            i5.addView(linearLayout4, n6f.t(-2, 28, 1, 0, 9, 0, 22));
            linearLayout2 = linearLayout4;
        }
        TextView textView7 = new TextView(context);
        textView7.setTextSize(1, 16.0f);
        textView7.setGravity(17);
        r1c.X(textView7, i7, k0cVar);
        int M9 = bm.M(8.0f);
        int i13 = i4;
        int u0 = p0c.u0(i13, k0cVar);
        int u02 = p0c.u0(i13, k0cVar);
        int i14 = p0c.c6;
        int s = p0c.s(u02, p0c.u0(i14, k0cVar));
        tx9 h0 = p0c.h0(M9, M9, M9, M9, u0, s, s);
        n1c M10 = r1c.M(i13);
        n1c p = r1c.p(i13, i14);
        textView7.setBackground(h0);
        r1c.j(textView7, h0, M10, p, k0cVar);
        textView7.setPadding(bm.M(16.0f), bm.M(14.66f), bm.M(16.0f), bm.M(14.66f));
        String str = connectedbotstarref.url;
        textView7.setText((str == null || !str.startsWith("https://")) ? connectedbotstarref.url : connectedbotstarref.url.substring(8));
        i5.addView(textView7, n6f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 12.0f));
        l61 l61Var = new l61(k0cVar, context, true);
        if (connectedbotstarref.revoked) {
            l61Var.i(wi6.M0(2131752456, null), false, true);
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) "c ");
            spannableStringBuilder2.setSpan(new gp2(R.drawable.msg_copy_filled, 0), 0, 1, 33);
            spannableStringBuilder2.append((CharSequence) wi6.M0(2131752461, null));
            l61Var.i(spannableStringBuilder2, false, true);
        }
        i5.addView(l61Var, n6f.o(-1, 48));
        ud6 ud6Var = new ud6(context, k0cVar);
        long j2 = connectedbotstarref.participants;
        ud6Var.setText(j2 <= 0 ? wi6.a0(null, null, 2131752459, moc.r(Z1)) : wi6.G((int) j2, "ChannelAffiliateProgramLinkOpened", moc.r(Z1)));
        ud6Var.setGravity(17);
        ud6Var.setTextSize(1, 12.0f);
        r1c.X(ud6Var, p0c.v6, k0cVar);
        r1c.G(ud6Var, p0c.Rc, k0cVar);
        i5.addView(ud6Var, n6f.t(-1, -2, 49, 14, 12, 14, 2));
        ry0 ry0Var2 = ry0Var;
        ry0Var2.N = i5;
        og7 og7Var = new og7(connectedbotstarref, ry0Var2, k0cVar, Z1, (byte) 24);
        if (!connectedbotstarref.revoked) {
            textView7.setOnClickListener(new u81(og7Var, (byte) 7));
        }
        oh1 oh1Var = new oh1(connectedbotstarref, i, ry0Var2, context, j, k0cVar, og7Var);
        ry0 ry0Var3 = ry0Var2;
        l61Var.setOnClickListener(oh1Var);
        ry0Var3.setOnDismissListener(new h5((byte) 6));
        if (linearLayout2 != null) {
            pu0.g(i).n();
            pu0.g(i).o();
            LinearLayout linearLayout5 = linearLayout2;
            View.OnClickListener oh1Var2 = new oh1(i, ry0Var3, k0cVar, linearLayout5, j, context, connectedbotstarref);
            ry0Var3 = ry0Var3;
            connectedbotstarref2 = connectedbotstarref;
            linearLayout5.setOnClickListener(oh1Var2);
        } else {
            connectedbotstarref2 = connectedbotstarref;
        }
        linearLayout.setOnClickListener(new cd1((Object) ry0Var3, (Object) connectedbotstarref2, (byte) 1));
        ry0Var3.H(p0c.b5);
        e T = LaunchActivity.T();
        if (!bm.S1() && T != null && !bm.w1(T)) {
            ry0Var3.U(T);
        }
        ry0Var3.show();
        return ry0Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x01a0 A[LOOP:0: B:20:0x019a->B:22:0x01a0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0(ArrayList arrayList, jmc jmcVar) {
        SpannableString spannableString;
        if (getParentActivity() == null) {
            return;
        }
        wb wbVar = (wb) p0(getParentActivity());
        ykc ykcVar = new ykc(-2);
        ykcVar.c = wbVar;
        arrayList.add(ykcVar);
        arrayList.add(dc.i(R.drawable.menu_feature_reliable, wi6.M0(2131752482, null), wi6.M0(2131752483, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_transparent, wi6.M0(2131752480, null), wi6.M0(2131752481, null)));
        arrayList.add(dc.i(R.drawable.menu_feature_simple, wi6.M0(2131752478, null), wi6.M0(2131752479, null)));
        arrayList.add(ykc.D(1, null));
        pu0 g = pu0.g(this.currentAccount);
        long j = this.S;
        mu0 d = g.d(j);
        ArrayList arrayList2 = d.e;
        if (!arrayList2.isEmpty() || d.c > 0) {
            arrayList.add(ykc.v(wi6.M0(2131752450, null)));
            for (int i = 0; i < arrayList2.size(); i++) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) arrayList2.get(i);
                int i2 = sh1.b;
                ykc M = ykc.M(sh1.class);
                M.H = connectedbotstarref;
                M.s = true;
                arrayList.add(M);
            }
            if (!d.d || d.g) {
                arrayList.add(ykc.p(29));
                arrayList.add(ykc.p(29));
                arrayList.add(ykc.p(29));
            }
            arrayList.add(ykc.D(2, null));
        }
        nu0 e = pu0.g(this.currentAccount).e(j);
        ArrayList arrayList3 = e.e;
        if (!arrayList3.isEmpty() || e.c > 0) {
            String M0 = wi6.M0(2131752449, null);
            int i3 = e.g;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) wi6.M0(2131752448, null)).append((CharSequence) " ");
            if (i3 == 1) {
                spannableString = new SpannableString(wi6.M0(2131752446, null).concat("v"));
            } else if (i3 == 2) {
                spannableString = new SpannableString(wi6.M0(2131752445, null).concat("v"));
            } else {
                if (i3 == 3) {
                    spannableString = new SpannableString(wi6.M0(2131752447, null).concat("v"));
                }
                int i4 = uh1.b;
                ykc M2 = ykc.M(uh1.class);
                M2.m = M0;
                M2.n = spannableStringBuilder;
                arrayList.add(M2);
                for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                    Object obj = arrayList3.get(i5);
                    int i6 = sh1.b;
                    ykc M3 = ykc.M(sh1.class);
                    M3.H = obj;
                    M3.s = true;
                    arrayList.add(M3);
                }
                if (e.d || e.h) {
                    arrayList.add(ykc.p(29));
                    arrayList.add(ykc.p(29));
                    arrayList.add(ykc.p(29));
                }
                arrayList.add(ykc.D(3, null));
            }
            gp2 gp2Var = new gp2(R.drawable.arrow_more, 0);
            gp2Var.f = true;
            gp2Var.I = 0.6f;
            gp2Var.J = 0.6f;
            spannableString.setSpan(gp2Var, spannableString.length() - 1, spannableString.length(), 33);
            spannableString.setSpan(new qh1(this, i3, pu0.g(this.currentAccount).e(j)), 0, spannableString.length(), 33);
            spannableStringBuilder.append((CharSequence) spannableString);
            int i42 = uh1.b;
            ykc M22 = ykc.M(uh1.class);
            M22.m = M0;
            M22.n = spannableStringBuilder;
            arrayList.add(M22);
            while (i5 < arrayList3.size()) {
            }
            if (e.d) {
            }
            arrayList.add(ykc.p(29));
            arrayList.add(ykc.p(29));
            arrayList.add(ykc.p(29));
            arrayList.add(ykc.D(3, null));
        }
        arrayList.add(ykc.k(this.V));
    }

    public final /* synthetic */ void F0(Context context, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.starRefProgram) {
                K0(context, this.currentAccount, (TL_payments.starRefProgram) obj, this.S, this.resourceProvider, false);
            } else if (obj instanceof TL_payments.connectedBotStarRef) {
                L0(context, this.currentAccount, (TL_payments.connectedBotStarRef) obj, this.S, this.resourceProvider);
            }
        }
    }

    public final void G0(TLObject tLObject, de deVar) {
        if (tLObject instanceof TL_payments.connectedStarRefBots) {
            TL_payments.connectedStarRefBots connectedstarrefbots = (TL_payments.connectedStarRefBots) tLObject;
            pu0 g = pu0.g(this.currentAccount);
            long j = this.S;
            mu0 d = g.d(j);
            ArrayList arrayList = d.e;
            int i = d.a;
            pk7.u1(i).m4(connectedstarrefbots.users, false);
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
            xw7.f(i).k(xw7.S3, Long.valueOf(d.b));
            d.a();
            nu0 e = pu0.g(this.currentAccount).e(j);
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

    public final void H0(TL_payments.connectedBotStarRef connectedbotstarref) {
        de deVar = new de(3, null, getParentActivity());
        deVar.r(200L);
        TLMethod_payments_editConnectedStarRefBot tLMethod_payments_editConnectedStarRefBot = new TLMethod_payments_editConnectedStarRefBot();
        tLMethod_payments_editConnectedStarRefBot.link = connectedbotstarref.url;
        tLMethod_payments_editConnectedStarRefBot.peer = pk7.u1(this.currentAccount).l1(this.S);
        tLMethod_payments_editConnectedStarRefBot.revoked = true;
        getConnectionsManager().sendRequest(tLMethod_payments_editConnectedStarRefBot, new km(this, deVar, (byte) 10));
    }

    public final void I0(Context context, TLRPC.User user, TL_payments.connectedBotStarRef connectedbotstarref) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, context);
        String M0 = wi6.M0(2131748676, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.W2(wi6.a0(null, null, 2131748675, moc.r(user)));
        alertDialog$Builder.j(wi6.M0(2131748674, null), new n11((Object) this, (Object) connectedbotstarref, (byte) 9));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    public final boolean J0(Context context, View view, int i) {
        zb zbVar = this.W;
        if (zbVar != null) {
            Object obj = zbVar.G(i).H;
            if (obj instanceof TL_payments.connectedBotStarRef) {
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj;
                TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(connectedbotstarref.bot_id));
                g16 K = g16.K(this, view);
                K.l(R.drawable.msg_bot, wi6.M0(2131746300, null), new f41(this, Z1, (byte) 21), Z1.bot_has_main_app);
                K.l(R.drawable.msg_bot, wi6.M0(2131752887, null), new f41(this, connectedbotstarref, (byte) 22), !Z1.bot_has_main_app);
                K.b(R.drawable.msg_link2, wi6.M0(2131751718, null), new tw0(this, connectedbotstarref, Z1, (byte) 16), false);
                K.m(R.drawable.msg_leave, new og7(this, context, Z1, connectedbotstarref, (byte) 23), wi6.M0(2131748674, null), !connectedbotstarref.revoked, true);
                K.Y(5);
                K.c0();
                return true;
            }
        }
        return false;
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.H = false;
        this.F = bm.M(238.0f);
        byte b = 4;
        i82 i82Var = new i82(context, b);
        this.V = i82Var;
        r1c.h(p0c.c5, null, i82Var);
        super.createView(context);
        this.T = new FrameLayout(context);
        ox4 ox4Var = new ox4(context, 1, 3);
        this.U = ox4Var;
        ox4Var.setImportantForAccessibility(4);
        ex4 ex4Var = this.U.b;
        ex4Var.z = p0c.Ok;
        ex4Var.A = p0c.Pk;
        ex4Var.b();
        this.U.setStarParticlesView(this.e);
        this.T.addView(this.U, n6f.d(xw7.T2, 190.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        j0(wi6.M0(2131752441, null), bm.W2(wi6.M0(2131752442, null)), this.T, null);
        this.c.setOnItemClickListener(new l0(this, context, b));
        this.c.setOnItemLongClickListener(new n11((Object) this, (Object) context, (byte) 8));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.c.setItemAnimator(qe3Var);
        this.c.setOnScrollListener(new y(this, (byte) 14));
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zb zbVar;
        int i3 = xw7.S3;
        long j = this.S;
        if (i != i3) {
            if (i == xw7.R3 && ((Long) objArr[0]).longValue() == j && (zbVar = this.W) != null) {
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
            pu0.g(this.currentAccount).d(j).a();
        }
    }

    @Override // s75
    public final gi9 k0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new c(this, (byte) 23), getResourceProvider(), (byte) 1);
        this.W = zbVar;
        return zbVar;
    }

    @Override // s75
    public final v6b m0() {
        yb ybVar = new yb(getParentActivity(), (byte) 1);
        ybVar.c();
        return ybVar;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.S3);
        xw7.f(this.currentAccount).b(this, xw7.R3);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xw7.f(this.currentAccount).n(this, xw7.S3);
        xw7.f(this.currentAccount).n(this, xw7.R3);
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ox4 ox4Var = this.U;
        if (ox4Var != null) {
            ox4Var.setPaused(true);
            this.U.setDialogVisible(true);
        }
    }

    @Override // s75, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ox4 ox4Var = this.U;
        if (ox4Var != null) {
            ox4Var.setPaused(false);
            this.U.setDialogVisible(false);
        }
    }
}
