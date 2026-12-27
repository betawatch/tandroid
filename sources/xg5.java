// default package

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg5 implements jhe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xg5(int i, c cVar, uy7 uy7Var, jh5 jh5Var, String str, byte[] bArr, byte[] bArr2, krd krdVar) {
        this.c = i;
        this.d = cVar;
        this.e = jh5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                jh5 jh5Var = (jh5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                lkd lkdVar = (lkd) obj;
                String str = (String) obj2;
                if (!jh5Var.e || jh5Var.d) {
                    if (lkdVar != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(lkdVar, new oc((byte) 0), new qr4(i, cVar, this.b, bArr, bArr2, lkdVar, jh5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = qo6.M0(2131742346, null);
                        }
                        x51.c0(str);
                        jh5Var.d = false;
                        if (!jh5Var.f) {
                            jh5Var.f = true;
                            jh5Var.b.a();
                        }
                        if (!jh5Var.e) {
                            jh5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                o88 o88Var = (o88) obj6;
                Context context = (Context) obj5;
                krd krdVar = (krd) obj4;
                x51 x51Var = (x51) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = b98.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    b98.c();
                    u98.w(context, i2, krdVar, x51Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    b98.c();
                    kq7.w1(i2).f4(updates, false);
                    if (o88Var != null) {
                        o88Var.run();
                    }
                    q51 Q = b98.h().Q(R.raw.contact_check, 36, qo6.M0(2131749463, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                krd krdVar2 = (krd) obj4;
                mab mabVar = (mab) obj3;
                pe5 pe5Var = (pe5) obj;
                Boolean bool = (Boolean) obj2;
                pe5Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                pe5Var.i = tL_starGiftUnique;
                int i3 = this.c;
                s88 s88Var = new s88(context2, i3, tL_starGiftUnique, krdVar2);
                String str3 = this.b;
                s88Var.c1(qo6.M0(bool.booleanValue() ? 2131749374 : 2131749375, null), qo6.a0(null, null, 2131749752, str3));
                s88Var.X1.g(qo6.M0(2131749401, null), u98.l(pe5Var.b), null, null);
                s88Var.Z0(qo6.M0(2131750312, null));
                s88Var.o2 = 2131749476;
                s88Var.a1(pe5Var);
                s88Var.Y0(new wg6(mabVar, tL_starGiftUnique, str3, i3, (byte) 16), new ee5(tL_starGiftUnique, str3, (byte) 18), new g98(context2, i3, krdVar2, s88Var, bool, (byte) 1));
                s88Var.show();
                break;
        }
    }

    public /* synthetic */ xg5(String str, int i, o88 o88Var, Context context, krd krdVar, x51 x51Var) {
        this.b = str;
        this.c = i;
        this.d = o88Var;
        this.e = context;
        this.f = krdVar;
        this.g = x51Var;
    }

    public /* synthetic */ xg5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, krd krdVar, String str, mab mabVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = krdVar;
        this.b = str;
        this.g = mabVar;
    }
}
