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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class w25 {
    public static final boolean[] a = new boolean[4];
    public static final v25[] b = new v25[4];
    public static final HashSet[] c = new HashSet[4];

    public static void a(int i, long j, long j2, int i2, ip2 ip2Var) {
        c C = c.C(i);
        if (C.z() >= j) {
            ip2Var.a(Boolean.TRUE);
        } else {
            if (System.currentTimeMillis() > j2) {
                ip2Var.a(Boolean.FALSE);
                return;
            }
            if (i2 % 5 == 0) {
                C.J();
            }
            gl.e3(new u25(i, j, j2, i2, ip2Var), 2000L);
        }
    }

    public static void b(e eVar, long j, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, qs0 qs0Var, vy vyVar) {
        int currentAccount = eVar.getCurrentAccount();
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(currentAccount);
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
        gettmppassword.period = 60;
        connectionsManager.sendRequest(gettmppassword, new n25(connectionsManager, twoStepVerificationActivity, eVar, j, qs0Var, vyVar, currentAccount, tL_inputCheckPasswordSRP));
    }

    public static boolean c(int i) {
        return ce7.s1(i).l4.v0.f;
    }

    public static void d(v25 v25Var) {
        int i = v25Var.a;
        v25[] v25VarArr = b;
        if (v25VarArr[i] != v25Var || v25Var.h) {
            return;
        }
        byte b2 = 0;
        if (System.currentTimeMillis() - v25Var.e > 600000) {
            v25VarArr[i] = null;
            ep7.f(i).k(ep7.B3, new Object[0]);
            return;
        }
        TL_stars.TL_payments_getStarsTransactions tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        tL_payments_getStarsTransactions.ton = true;
        tL_payments_getStarsTransactions.peer = new TLRPC.TL_inputPeerSelf();
        tL_payments_getStarsTransactions.offset = "";
        tL_payments_getStarsTransactions.limit = 10;
        ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsTransactions, new t25(v25Var, b2));
    }

    public static HashSet e(int i) {
        HashSet[] hashSetArr = c;
        if (hashSetArr[i] == null) {
            hashSetArr[i] = new HashSet(ce7.s1(i).Y3.getStringSet("gram_earnings_wallet_withdraws", Collections.EMPTY_SET));
        }
        return hashSetArr[i];
    }

    public static void f(SpannableStringBuilder spannableStringBuilder, String str, int i, int i2) {
        while (true) {
            int indexOf = spannableStringBuilder.toString().indexOf(str);
            if (indexOf < 0) {
                return;
            }
            fn2 fn2Var = new fn2(i, 0);
            fn2Var.c(gl.M(16.0f));
            if (i2 >= 0) {
                fn2Var.a(i2);
            }
            spannableStringBuilder.replace(indexOf, str.length() + indexOf, "x");
            spannableStringBuilder.setSpan(fn2Var, indexOf, indexOf + 1, 33);
        }
    }

    public static void g(e eVar, long j, qs0 qs0Var) {
        if (eVar.getContext() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eVar.getResourceProvider(), eVar.getContext());
        String a0 = sc6.a0(null, null, 2131749260, c.w(j, false));
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = a0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131749261, null));
        f(spannableStringBuilder, "⚙", R.drawable.msg_settings, -1);
        f(spannableStringBuilder, "💎", R.drawable.mini_gram_16, pqb.v6);
        hdVar.U = spannableStringBuilder;
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.j(sc6.M0(2131749268, null), new ps0((Object) eVar, j, (Object) qs0Var, (byte) 3));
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
        spannableStringBuilder.append((CharSequence) sc6.M0(2131742487, null));
        spannableStringBuilder.append((CharSequence) "\n\n• ").append((CharSequence) gl.T2(sc6.M0(2131751257, null)));
        spannableStringBuilder.append((CharSequence) "\n• ").append((CharSequence) gl.T2(sc6.M0(2131751256, null)));
        spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) sc6.M0(2131751255, null));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity.getResourceProvider(), twoStepVerificationActivity.getParentActivity());
        String M0 = sc6.M0(2131751254, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = spannableStringBuilder;
        alertDialog$Builder.j(sc6.M0(2131747550, null), null);
        twoStepVerificationActivity.showDialog(hdVar);
        return true;
    }
}
