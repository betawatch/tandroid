// default package

import android.text.SpannableStringBuilder;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class v75 {
    public static final boolean[] a = new boolean[4];
    public static final u75[] b = new u75[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, kr2 kr2Var) {
        c D = c.D(i);
        if (D.A() >= j) {
            kr2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                kr2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                D.M();
            }
            bm.g3(new t75(i, j, j2, i2, kr2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, zt0 zt0Var, g00 g00Var) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
        gettmppassword.period = 60;
        connectionsManager.sendRequest(gettmppassword, new m75(connectionsManager, twoStepVerificationActivity, eVar, j, zt0Var, g00Var, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return mj7.s1(i).n4.w0.f;
    }

    public static void d(u75 u75Var) {
        int i = u75Var.a;
        u75[] u75VarArr = b;
        if (u75VarArr[i] != u75Var || u75Var.h) {
            return;
        }
        byte b2 = 0;
        if (System.currentTimeMillis() - u75Var.e > 600000) {
            u75VarArr[i] = null;
            sv7.f(i).k(sv7.C3, new Object[0]);
            return;
        }
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tL_payments_getStarsTransactions.offset = "";
        tL_payments_getStarsTransactions.limit = 10;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new s75(u75Var, b2));
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(mj7.s1(i).a4.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            ip2 ip2Var = new ip2(i, 0);
            ip2Var.c(bm.M(16.0f));
            if (i2 >= 0) {
                ip2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(ip2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, zt0 zt0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = ii6.a0(null, null, 2131749235, c.w(j, false));
        de deVar = alertDialog$Builder.a;
        deVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131749236, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, eyb.p6);
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.j(ii6.M0(2131749243, null), new yt0((Object) eVar, j, (Object) zt0Var, (byte) 3));
        alertDialog$Builder.o();
    }

    public static boolean h(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null || !(str.startsWith("PASSWORD_TOO_FRESH_") || tL_error.text.startsWith("SESSION_TOO_FRESH_"))) {
            return false;
        }
        if (twoStepVerificationActivity.getParentActivity() == null) {
            return true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ii6.M0(2131742321, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) bm.V2(ii6.M0(2131751259, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) bm.V2(ii6.M0(2131751258, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) ii6.M0(2131751257, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = ii6.M0(2131751256, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = spannableStringBuilder;
        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
        twoStepVerificationActivity.showDialog(deVar);
        return true;
    }
}
