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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ym0 {
    public static void a(id idVar, boolean z) {
        nta ntaVar = idVar.f;
        if (ntaVar != null) {
            ntaVar.setTextSize(1, 20.0f);
        }
        gv3 gv3Var = idVar.n;
        if (gv3Var != null) {
            gv3Var.setTextSize(1, 14.0f);
        }
        gv3 gv3Var2 = idVar.n;
        if (gv3Var2 != null) {
            gv3Var2.setLineSpacing(hl.M(2.5f), 1.0f);
        }
        if (z) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) idVar.u0.getLayoutParams()).topMargin = hl.M(-14.0f);
    }

    public static String b(a77 a77Var) {
        if (a77Var == null) {
            return "";
        }
        String Y0 = a77Var.Y0();
        if (Y0 != null) {
            return Y0;
        }
        TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(-a77.B1(a77Var.k.peer_id)));
        return M0 != null ? M0.title : "";
    }

    public static void c(TLRPC.TL_error tL_error, FrameLayout frameLayout, trb trbVar, Runnable runnable) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            return;
        }
        if (!str.contains("PREMIUM_SUB_ACTIVE_UNTIL_")) {
            j(frameLayout.getContext(), tL_error);
            return;
        }
        String format = xd6.D0().n0().format(new Date(Long.parseLong(tL_error.text.replace("PREMIUM_SUB_ACTIVE_UNTIL_", "")) * 1000));
        SpannableStringBuilder O2 = hl.O2(xd6.M0(2131749458, "GiftPremiumActivateErrorText"), xrb.xj, 0, runnable, null);
        new e31(frameLayout, trbVar).I(R.raw.chats_infotip, xd6.M0(2131749457, null), hl.H2(O2, hl.T2("**" + format + "**"), "%1$s")).j();
        try {
            frameLayout.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }

    public static void d(boolean z, String str, TLRPC.TL_payments_giveawayInfo tL_payments_giveawayInfo, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, trb trbVar) {
        int i;
        String str2;
        int i2 = tL_messageMediaGiveaway.quantity;
        String G = xd6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = xd6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = xd6.D0().o0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        String format3 = xd6.D0().t0().format(new Date(tL_payments_giveawayInfo.start_date * 1000));
        boolean z2 = tL_messageMediaGiveaway.channels.size() > 1;
        boolean z3 = (tL_messageMediaGiveaway.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        String M0 = xd6.M0(2131753479, "BoostingGiveAwayAbout");
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i = 0;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.K(z ? "BoostingStarsGiveawayHowItWorksText" : "BoostingStarsGiveawayHowItWorksTextGroup", (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            i = 0;
            str2 = format;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i2, z ? "BoostingGiveawayHowItWorksText" : "BoostingGiveawayHowItWorksTextGroup", str, Integer.valueOf(i2), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = tL_messageMediaGiveaway.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[2];
            objArr[i] = str;
            objArr[1] = str4;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i2, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                int size = tL_messageMediaGiveaway.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[i] = format2;
                objArr2[1] = format3;
                String G2 = xd6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i2);
                Object[] objArr3 = new Object[4];
                objArr3[i] = str2;
                objArr3[1] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i2, "BoostingGiveawayHowItWorksSubTextDateSeveral1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i2);
                Object[] objArr4 = new Object[5];
                objArr4[i] = str2;
                objArr4[1] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i2, "BoostingGiveawayHowItWorksSubTextDate", objArr4)));
            }
        } else if (z2) {
            int i3 = i;
            String G3 = xd6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[i3]);
            Integer valueOf3 = Integer.valueOf(i2);
            Object[] objArr5 = new Object[4];
            objArr5[i3] = str2;
            objArr5[1] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i2, "BoostingGiveawayHowItWorksSubTextSeveral1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i2);
            Object[] objArr6 = new Object[3];
            objArr6[i] = str2;
            objArr6[1] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i2, "BoostingGiveawayHowItWorksSubText", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        if (!tL_payments_giveawayInfo.participating) {
            String str5 = tL_payments_giveawayInfo.disallowed_country;
            if (str5 != null && !str5.isEmpty()) {
                spannableStringBuilder.append((CharSequence) hl.T2(xd6.M0(2131753387, "BoostingGiveawayNotEligibleCountry")));
            } else if (tL_payments_giveawayInfo.admin_disallowed_chat_id != 0) {
                TLRPC.Chat M02 = ef7.s1(wec.t0).M0(Long.valueOf(tL_payments_giveawayInfo.admin_disallowed_chat_id));
                uv6.t(null, null, z ? 2131753389 : 2131753388, new Object[]{M02 != null ? M02.title : ""}, spannableStringBuilder);
            } else if (tL_payments_giveawayInfo.joined_too_early_date != 0) {
                uv6.t("BoostingGiveawayNotEligible", null, 2131753390, new Object[]{xd6.D0().t0().format(new Date(tL_payments_giveawayInfo.joined_too_early_date * 1000))}, spannableStringBuilder);
            } else if (z2) {
                spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayTakePartMultiPlural", str, str2)));
            } else {
                uv6.t("BoostingGiveawayTakePart", null, 2131753351, new Object[]{str, str2}, spannableStringBuilder);
            }
        } else if (z2) {
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayParticipantMultiPlural", str)));
        } else {
            uv6.t("BoostingGiveawayParticipant", null, 2131753386, new Object[]{str}, spannableStringBuilder);
        }
        idVar.U = spannableStringBuilder;
        alertDialog$Builder.j(xd6.M0(2131747550, "OK"), new bv9((byte) 27));
        a(alertDialog$Builder.o(), false);
    }

    public static void e(boolean z, String str, TLRPC.TL_payments_giveawayInfoResults tL_payments_giveawayInfoResults, TLRPC.TL_messageMediaGiveaway tL_messageMediaGiveaway, Activity activity, trb trbVar) {
        String str2;
        int i;
        int i2;
        String M0;
        if (tL_messageMediaGiveaway.until_date == 0) {
            tL_messageMediaGiveaway.until_date = tL_payments_giveawayInfoResults.finish_date;
        }
        int i3 = tL_messageMediaGiveaway.quantity;
        String G = xd6.G(tL_messageMediaGiveaway.months, "BoldMonths", new Object[0]);
        String format = xd6.D0().s0().format(new Date(tL_messageMediaGiveaway.until_date * 1000));
        String format2 = xd6.D0().o0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        String format3 = xd6.D0().t0().format(new Date(tL_payments_giveawayInfoResults.start_date * 1000));
        boolean z2 = tL_messageMediaGiveaway.channels.size() > 1;
        boolean z3 = (tL_messageMediaGiveaway.flags & 32) != 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        String M02 = xd6.M0(2131753463, "BoostingGiveawayEnd");
        id idVar = alertDialog$Builder.a;
        idVar.S = M02;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (z3) {
            str2 = format;
            i2 = 2;
            i = 1;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.K(z ? "BoostingStarsGiveawayHowItWorksTextEnd" : "BoostingStarsGiveawayHowItWorksTextEndGroup", (int) tL_messageMediaGiveaway.stars, ',', str)));
        } else {
            str2 = format;
            i = 1;
            i2 = 2;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i3, z ? "BoostingGiveawayHowItWorksTextEnd" : "BoostingGiveawayHowItWorksTextEndGroup", str, Integer.valueOf(i3), G)));
        }
        spannableStringBuilder.append((CharSequence) "\n\n");
        String str3 = tL_messageMediaGiveaway.prize_description;
        if (str3 != null && !str3.isEmpty()) {
            String str4 = tL_messageMediaGiveaway.prize_description;
            Object[] objArr = new Object[i2];
            objArr[0] = str;
            objArr[i] = str4;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i3, "BoostingGiveawayHowItWorksIncludeText", objArr)));
            spannableStringBuilder.append((CharSequence) "\n\n");
        }
        if (tL_messageMediaGiveaway.only_new_subscribers) {
            if (z2) {
                int size = tL_messageMediaGiveaway.channels.size() - 1;
                Object[] objArr2 = new Object[2];
                objArr2[0] = format2;
                objArr2[i] = format3;
                String G2 = xd6.G(size, "BoostingGiveawayHowItWorksSubTextDateSeveral2", objArr2);
                Integer valueOf = Integer.valueOf(i3);
                Object[] objArr3 = new Object[4];
                objArr3[0] = str2;
                objArr3[i] = valueOf;
                objArr3[2] = str;
                objArr3[3] = G2;
                spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i3, "BoostingGiveawayHowItWorksSubTextDateSeveralEnd1", objArr3)));
            } else {
                Integer valueOf2 = Integer.valueOf(i3);
                Object[] objArr4 = new Object[5];
                objArr4[0] = str2;
                objArr4[i] = valueOf2;
                objArr4[2] = str;
                objArr4[3] = format2;
                objArr4[4] = format3;
                spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i3, "BoostingGiveawayHowItWorksSubTextDateEnd", objArr4)));
            }
        } else if (z2) {
            String G3 = xd6.G(tL_messageMediaGiveaway.channels.size() - 1, "BoostingGiveawayHowItWorksSubTextSeveral2", new Object[0]);
            Integer valueOf3 = Integer.valueOf(i3);
            Object[] objArr5 = new Object[4];
            objArr5[0] = str2;
            objArr5[i] = valueOf3;
            objArr5[2] = str;
            objArr5[3] = G3;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i3, "BoostingGiveawayHowItWorksSubTextSeveralEnd1", objArr5)));
        } else {
            Integer valueOf4 = Integer.valueOf(i3);
            Object[] objArr6 = new Object[3];
            objArr6[0] = str2;
            objArr6[i] = valueOf4;
            objArr6[2] = str;
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i3, "BoostingGiveawayHowItWorksSubTextEnd", objArr6)));
        }
        spannableStringBuilder.append((CharSequence) " ");
        int i4 = tL_payments_giveawayInfoResults.activated_count;
        if (i4 > 0) {
            spannableStringBuilder.append((CharSequence) hl.T2(xd6.G(i4, "BoostingGiveawayUsedLinksPlural", new Object[0])));
        }
        if (tL_payments_giveawayInfoResults.refunded) {
            String M03 = xd6.M0(2131753468, "BoostingGiveawayCanceledByPayment");
            TextView textView = new TextView(activity);
            textView.setTextSize(i, 14.0f);
            textView.setTypeface(hl.o());
            textView.setGravity(17);
            textView.setText(M03);
            int i5 = xrb.p7;
            vsb.X(textView, i5, trbVar);
            ShapeDrawable c0 = xrb.c0(hl.M(10.0f), hl.M(10.0f), xrb.p1(0.1f, xrb.v0(i5, trbVar)));
            rsb K = vsb.K(0.1f, i5);
            textView.setBackground(c0);
            vsb.j(textView, c0, K, null, trbVar);
            textView.setPadding(hl.M(12.0f), hl.M(12.0f), hl.M(12.0f), hl.M(12.0f));
            idVar.c = textView;
            idVar.U = spannableStringBuilder;
            alertDialog$Builder.j(xd6.M0(2131751998, "Close"), new bv9((byte) 27));
            a(alertDialog$Builder.o(), true);
            return;
        }
        idVar.U = spannableStringBuilder;
        if (tL_payments_giveawayInfoResults.winner) {
            M0 = xd6.M0(2131753342, null);
            if ((tL_payments_giveawayInfoResults.flags & 16) == 0) {
                alertDialog$Builder.j(xd6.M0(2131753344, "BoostingGiveawayViewPrize"), new tg0(tL_payments_giveawayInfoResults, (byte) 6));
            }
            alertDialog$Builder.g(xd6.M0(2131751998, "Close"), new bv9((byte) 27));
        } else {
            M0 = xd6.M0(2131753343, "BoostingGiveawayYouNotWon");
            alertDialog$Builder.j(xd6.M0(2131751998, "Close"), new bv9((byte) 27));
        }
        gv3 gv3Var = new gv3(activity);
        lq7.i(gv3Var);
        vsb.X(gv3Var, xrb.j5, trbVar);
        gv3Var.setTextSize(1, 14.0f);
        gv3Var.setGravity(17);
        gv3Var.setText(M0);
        int M = hl.M(8.0f);
        int M2 = hl.M(8.0f);
        int i6 = xrb.pi;
        ShapeDrawable c02 = xrb.c0(M, M2, xrb.v0(i6, trbVar));
        rsb M3 = vsb.M(i6);
        gv3Var.setBackground(c02);
        vsb.j(gv3Var, c02, M3, null, trbVar);
        gv3Var.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(9.0f));
        idVar.d = gv3Var;
        a(alertDialog$Builder.o(), false);
    }

    public static void f(e eVar, TLRPC.Chat chat, boolean z) {
        if (eVar == null) {
            return;
        }
        hl.e3(new lg(e31.b0(eVar), z, chat, eVar.getResourceProvider()), 300L);
    }

    public static void g(int i) {
        String str;
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        if (i < 60) {
            str = xd6.G(i, "Seconds", new Object[0]);
        } else if (i < 3600) {
            str = xd6.G(i / 60, "Minutes", new Object[0]);
        } else {
            int i2 = (i / 60) / 60;
            if (i2 > 2) {
                str = xd6.G(i2, "Hours", new Object[0]);
            } else {
                str = xd6.G(i2, "Hours", new Object[0]) + " " + xd6.G(i % 60, "Minutes", new Object[0]);
            }
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M0 = xd6.M0(2131752538, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.a0("CantBoostTooOftenDescription", null, 2131752537, str));
        alertDialog$Builder.j(xd6.M0(2131747550, null), new rm0((byte) 2));
        alertDialog$Builder.o();
    }

    public static void h(long j) {
        SpannableStringBuilder T2;
        byte b = 0;
        if (j == wec.h(wec.t0).n) {
            T2 = hl.T2(xd6.M0(2131753483, null));
        } else {
            boolean y = ig3.y(j);
            int i = wec.t0;
            T2 = y ? hl.T2(xd6.a0("BoostingGiftLinkForwardedTo", null, 2131753484, ef7.s1(i).M0(Long.valueOf(-j)).title)) : hl.T2(xd6.a0("BoostingGiftLinkForwardedTo", null, 2131753484, jfc.k(ef7.s1(i).X1(Long.valueOf(j)), true)));
        }
        hl.e3(new om0(T2, b), 450L);
    }

    public static void i(long j, nx0 nx0Var) {
        TLRPC.Chat M0 = ef7.s1(wec.t0).M0(Long.valueOf(-j));
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, Q.getResourceProvider(), Q.getContext());
        String M02 = xd6.M0(2131753323, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M02;
        idVar.U = hl.T2(xd6.G(on0.b(), "BoostingGetMoreBoostByGiftingCount", M0.title));
        alertDialog$Builder.g(xd6.M0(2131749461, "GiftPremium"), new tm0(nx0Var));
        alertDialog$Builder.j(xd6.M0(2131751998, "Close"), new bv9((byte) 27));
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
