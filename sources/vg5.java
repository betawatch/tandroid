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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg5 implements xfe {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vg5(int i, c cVar, gy7 gy7Var, hh5 hh5Var, String str, byte[] bArr, byte[] bArr2, bqd bqdVar) {
        this.c = i;
        this.d = cVar;
        this.e = hh5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                hh5 hh5Var = (hh5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                bjd bjdVar = (bjd) obj;
                String str = (String) obj2;
                if (!hh5Var.e || hh5Var.d) {
                    if (bjdVar != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(bjdVar, new oc((byte) 0), new pr4(i, cVar, this.b, bArr, bArr2, bjdVar, hh5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = oo6.M0(2131742346, null);
                        }
                        w51.c0(str);
                        hh5Var.d = false;
                        if (!hh5Var.f) {
                            hh5Var.f = true;
                            hh5Var.b.a();
                        }
                        if (!hh5Var.e) {
                            hh5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                r78 r78Var = (r78) obj6;
                Context context = (Context) obj5;
                bqd bqdVar = (bqd) obj4;
                w51 w51Var = (w51) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = e88.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    e88.c();
                    w88.w(context, i2, bqdVar, w51Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    e88.c();
                    wp7.w1(i2).f4(updates, false);
                    if (r78Var != null) {
                        r78Var.run();
                    }
                    p51 Q = e88.h().Q(R.raw.contact_check, 36, oo6.M0(2131749463, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                bqd bqdVar2 = (bqd) obj4;
                n9b n9bVar = (n9b) obj3;
                oe5 oe5Var = (oe5) obj;
                Boolean bool = (Boolean) obj2;
                oe5Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                oe5Var.i = tL_starGiftUnique;
                int i3 = this.c;
                v78 v78Var = new v78(context2, i3, tL_starGiftUnique, bqdVar2);
                String str3 = this.b;
                v78Var.c1(oo6.M0(bool.booleanValue() ? 2131749374 : 2131749375, null), oo6.a0(null, null, 2131749752, str3));
                v78Var.X1.g(oo6.M0(2131749401, null), w88.l(oe5Var.b), null, null);
                v78Var.Z0(oo6.M0(2131750312, null));
                v78Var.o2 = 2131749476;
                v78Var.a1(oe5Var);
                v78Var.Y0(new ug6(n9bVar, tL_starGiftUnique, str3, i3, (byte) 16), new de5(tL_starGiftUnique, str3, (byte) 18), new j88(context2, i3, bqdVar2, v78Var, bool, (byte) 1));
                v78Var.show();
                break;
        }
    }

    public /* synthetic */ vg5(String str, int i, r78 r78Var, Context context, bqd bqdVar, w51 w51Var) {
        this.b = str;
        this.c = i;
        this.d = r78Var;
        this.e = context;
        this.f = bqdVar;
        this.g = w51Var;
    }

    public /* synthetic */ vg5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, bqd bqdVar, String str, n9b n9bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = bqdVar;
        this.b = str;
        this.g = n9bVar;
    }
}
