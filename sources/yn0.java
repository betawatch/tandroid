// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.Date;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class yn0 {
    public static void a(ie ieVar, boolean z) {
        osa osaVar = ieVar.f;
        if (osaVar != null) {
            osaVar.setTextSize(1, 20.0f);
        }
        zv3 zv3Var = ieVar.n;
        if (zv3Var != null) {
            zv3Var.setTextSize(1, 14.0f);
        }
        zv3 zv3Var2 = ieVar.n;
        if (zv3Var2 != null) {
            zv3Var2.setLineSpacing(hm.L(2.5f), 1.0f);
        }
        if (z) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) ieVar.u0.getLayoutParams()).topMargin = hm.L(-14.0f);
    }

    public static String b(s67 s67Var) {
        if (s67Var == null) {
            return "";
        }
        String Y0 = s67Var.Y0();
        if (Y0 != null) {
            return Y0;
        }
        TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-s67.B1(s67Var.k.peer_id)));
        return N0 != null ? N0.title : "";
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, wqb wqbVar, Runnable runnable) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            return;
        }
        if (!str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
            j(frameLayout.getContext(), tL_error);
            return;
        }
        String format = nd6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
        SpannableStringBuilder N2 = hm.N2(nd6.M0(2131749434, "GiftPremiumActivateErrorText"), brb.xj, 0, runnable, null);
        new d41(frameLayout, wqbVar).I(R.raw.chats_infotip, nd6.M0(2131749433, null), hm.G2(N2, hm.S2("**" + format + "**"), "%1$s")).j();
        try {
            frameLayout.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, wqb wqbVar) {
        int i;
        String str2;
        int i2 = tL_messageMediaGiveaway.quantity;
        String G = nd6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = nd6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = nd6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = nd6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        boolean z2 = tL_messageMediaGiveaway.channels.size() > 1;
        boolean z3 = (tL_messageMediaGiveaway.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        String M0 = nd6.M0(2131753455, "BoostingGiveAwayAbout");
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.K(z ? "BoostingStarsGiveawayHowItWorksText" : "BoostingStarsGiveawayHowItWorksTextGroup", (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i2, z ? "BoostingGiveawayHowItWorksText" : "BoostingGiveawayHowItWorksTextGroup", str, Integer.valueOf(i2), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = tL_messageMediaGiveaway.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str4;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i2, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                int size = tL_messageMediaGiveaway.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = nd6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i2);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i2, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i2);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i2, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i3 = i;
            String G3 = nd6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i3]);
            Integer valueOf3 = Integer.valueOf(i2);
            Object[] objArr5 = new Object[4];
            objArr5[i3] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i2, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i2);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i2, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (!tL_payments_giveawayInfo.participating) {
            String str5 = tL_payments_giveawayInfo.disallowed_country;
            if (str5 != null && !str5.isEmpty()) {
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.M0(2131753363, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                ow6.s(null, null, z ? 2131753365 : 2131753364, new Object[]{N0 != null ? N0.title : ""}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                ow6.s("BoostingGiveawayNotEligible", null, 2131753366, new Object[]{nd6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                ow6.s("BoostingGiveawayTakePart", null, 2131753327, new Object[]{str, str2}, spannableStringBuilder);
            }
        } else if (z2) {
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
        } else {
            ow6.s("BoostingGiveawayParticipant", null, 2131753362, new Object[]{str}, spannableStringBuilder);
        }
        ieVar.U = spannableStringBuilder;
        alertDialog$Builder.j(nd6.M0(2131747526, "OK"), new ou9((byte) 22));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, wqb wqbVar) {
        String str2;
        int i;
        int i2;
        String M0;
        if (tL_messageMediaGiveaway.until_date == 0) {
            tL_messageMediaGiveaway.until_date = tL_payments_giveawayInfoResults.finish_date;
        }
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = nd6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = nd6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = nd6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = nd6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        boolean z2 = tL_messageMediaGiveaway.channels.size() > 1;
        boolean z3 = (tL_messageMediaGiveaway.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        String M02 = nd6.M0(2131753439, "BoostingGiveawayEnd");
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i2 = 2;
            i = 1;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.K(z ? "BoostingStarsGiveawayHowItWorksTextEnd" : "BoostingStarsGiveawayHowItWorksTextEndGroup", (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i3, z ? "BoostingGiveawayHowItWorksTextEnd" : "BoostingGiveawayHowItWorksTextEndGroup", str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = tL_messageMediaGiveaway.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str4;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                int size = tL_messageMediaGiveaway.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = nd6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = nd6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = tL_payments_giveawayInfoResults.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) hm.S2(nd6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = nd6.M0(2131753444, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(hm.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = brb.p7;
            asb.X(textView, i5, wqbVar);
            ShapeDrawable c0 = brb.c0(hm.L(10.0f), hm.L(10.0f), brb.p1(0.1f, brb.v0(i5, wqbVar)));
            wrb K = asb.K(0.1f, i5);
            textView.setBackground(c0);
            asb.j(textView, c0, K, null, wqbVar);
            textView.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
            ieVar.c = textView;
            ieVar.U = spannableStringBuilder;
            alertDialog$Builder.j(nd6.M0(2131751974, "Close"), new ou9((byte) 22));
            a(alertDialog$Builder.o(), true);
            return;
        }
        ieVar.U = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = nd6.M0(2131753318, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(nd6.M0(2131753320, "BoostingGiveawayViewPrize"), new zg0(tL_payments_giveawayInfoResults, (byte) 8));
            }
            alertDialog$Builder.g(nd6.M0(2131751974, "Close"), new ou9((byte) 22));
        } else {
            M0 = nd6.M0(2131753319, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(nd6.M0(2131751974, "Close"), new ou9((byte) 22));
        }
        zv3 zv3Var = new zv3(activity);
        op7.i(zv3Var);
        asb.X(zv3Var, brb.j5, wqbVar);
        zv3Var.setTextSize(1, 14.0f);
        zv3Var.setGravity(17);
        zv3Var.setText(M0);
        int L = hm.L(8.0f);
        int L2 = hm.L(8.0f);
        int i6 = brb.pi;
        ShapeDrawable c02 = brb.c0(L, L2, brb.v0(i6, wqbVar));
        wrb M = asb.M(i6);
        zv3Var.setBackground(c02);
        asb.j(zv3Var, c02, M, null, wqbVar);
        zv3Var.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(9.0f));
        ieVar.d = zv3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        hm.d3(new lh(d41.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (i < 60) {
            str = nd6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = nd6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = nd6.G(i2, "Hours", new Object[0]);
            } else {
                str = nd6.G(i2, "Hours", new Object[0]) + " " + nd6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M0 = nd6.M0(2131752514, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.a0("CantBoostTooOftenDescription", null, 2131752513, str));
        alertDialog$Builder.j(nd6.M0(2131747526, null), new rn0((byte) 2));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder S2;
        byte b = 0;
        if (j == aec.h(aec.t0).n) {
            S2 = hm.S2(nd6.M0(2131753459, null));
        } else {
            boolean y = fh3.y(j);
            int i = aec.t0;
            S2 = y ? hm.S2(nd6.a0("BoostingGiftLinkForwardedTo", null, 2131753460, ye7.t1(i).N0(Long.valueOf(-j)).title)) : hm.S2(nd6.a0("BoostingGiftLinkForwardedTo", null, 2131753460, nec.k(ye7.t1(i).Y1(Long.valueOf(j)), true)));
        }
        hm.d3(new on0(S2, b), 450L);
    }

    public static void i(long j, my0 my0Var) {
        TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-j));
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M0 = nd6.M0(2131753299, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.G(oo0.b(), "BoostingGetMoreBoostByGiftingCount", N0.title));
        alertDialog$Builder.g(nd6.M0(2131749437, "GiftPremium"), new tn0(my0Var));
        alertDialog$Builder.j(nd6.M0(2131751974, "Close"), new ou9((byte) 22));
        alertDialog$Builder.o();
    }

    public static void j(Context context, TLRPC.TL_error tL_error) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null || TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(context, tL_error.text, 1).show();
    }
}
