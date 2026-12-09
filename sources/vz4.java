// default package

import android.content.Intent;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vz4 extends wz0 {
    public final TLRPC.TL_payments_checkedGiftCode O1;
    public final boolean P1;
    public uz4 Q1;
    public final String R1;

    public vz4(e eVar, TLRPC.TL_payments_checkedGiftCode tL_payments_checkedGiftCode, String str) {
        super(eVar, true);
        this.P1 = tL_payments_checkedGiftCode.used_date == 0;
        this.O1 = tL_payments_checkedGiftCode;
        this.R1 = str;
        this.t0 = false;
        this.u0 = false;
        G();
        R0();
        uz4 uz4Var = this.Q1;
        my0 my0Var = this.c;
        uz4Var.getClass();
        uz4Var.d = tL_payments_checkedGiftCode.used_date == 0;
        uz4Var.e = eVar;
        uz4Var.f = tL_payments_checkedGiftCode;
        uz4Var.h = str;
        uz4Var.n = my0Var;
    }

    public static boolean T0(Intent intent, u11 u11Var) {
        String scheme;
        String path;
        Uri data = intent.getData();
        if (data == null || (scheme = data.getScheme()) == null) {
            return false;
        }
        if (!scheme.equals("http") && !scheme.equals("https")) {
            if (!scheme.equals("tg")) {
                return false;
            }
            String uri = data.toString();
            String lastPathSegment = data.getLastPathSegment();
            if ((!uri.startsWith("tg:giftcode") && !uri.startsWith("tg://giftcode")) || lastPathSegment == null) {
                return false;
            }
            U0(LaunchActivity.Q(), lastPathSegment, u11Var);
            return true;
        }
        String lowerCase = data.getHost().toLowerCase();
        if ((!lowerCase.equals("telegram.me") && !lowerCase.equals("t.me") && !lowerCase.equals("telegram.dog")) || (path = data.getPath()) == null) {
            return false;
        }
        String lastPathSegment2 = data.getLastPathSegment();
        if (!path.startsWith("/giftcode") || lastPathSegment2 == null) {
            return false;
        }
        U0(LaunchActivity.Q(), lastPathSegment2, u11Var);
        return true;
    }

    public static void U0(e eVar, String str, u11 u11Var) {
        if (eVar == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        byte b = 1;
        if (u11Var != null) {
            u11Var.d();
            u11Var.b = new co0(atomicBoolean, (byte) 1);
        }
        tv0 tv0Var = new tv0((Object) atomicBoolean, (Object) eVar, (Object) str, (Object) u11Var, (byte) 10);
        vn0 vn0Var = new vn0(atomicBoolean, u11Var, b);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(njc.t0);
        xi7 s1 = xi7.s1(njc.t0);
        TLRPC.TL_payments_checkGiftCode tL_payments_checkGiftCode = new TLRPC.TL_payments_checkGiftCode();
        tL_payments_checkGiftCode.slug = str;
        connectionsManager.sendRequest(tL_payments_checkGiftCode, new no0(s1, tv0Var, vn0Var));
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        uz4 uz4Var = new uz4(this, this.H0);
        this.Q1 = uz4Var;
        return uz4Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        return this.P1 ? kh6.M0(2131753486, null) : kh6.M0(2131753159, null);
    }

    @Override // wz0
    public final void K0(hva hvaVar) {
        e41.a(this.c, new zz((byte) 8));
    }
}
