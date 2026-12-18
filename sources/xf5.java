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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xf5 implements rvc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xf5(int i, c cVar, mx7 mx7Var, lg5 lg5Var, String str, byte[] bArr, byte[] bArr2, f6c f6cVar) {
        this.c = i;
        this.d = cVar;
        this.e = lg5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                lg5 lg5Var = (lg5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!lg5Var.e || lg5Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new tc((byte) 0), new sq4(i, cVar, this.b, bArr, bArr2, sendtransfer, lg5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = on6.M0(2131742419, null);
                        }
                        d51.c0(str);
                        lg5Var.d = false;
                        if (!lg5Var.f) {
                            lg5Var.f = true;
                            lg5Var.b.a();
                        }
                        if (!lg5Var.e) {
                            lg5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                e78 e78Var = (e78) obj6;
                Context context = (Context) obj5;
                f6c f6cVar = (f6c) obj4;
                d51 d51Var = (d51) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = r78.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    r78.c();
                    j88.w(context, i2, f6cVar, d51Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    r78.c();
                    ep7.s1(i2).Z3(updates, false);
                    if (e78Var != null) {
                        e78Var.run();
                    }
                    w41 Q = r78.h().Q(R.raw.contact_check, 36, on6.M0(2131749506, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                f6c f6cVar2 = (f6c) obj4;
                u8b u8bVar = (u8b) obj3;
                nd5 nd5Var = (nd5) obj;
                Boolean bool = (Boolean) obj2;
                nd5Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                nd5Var.i = tL_starGiftUnique;
                int i3 = this.c;
                i78 i78Var = new i78(context2, i3, tL_starGiftUnique, f6cVar2);
                String str3 = this.b;
                i78Var.b1(on6.M0(bool.booleanValue() ? 2131749417 : 2131749418, null), on6.a0(null, null, 2131749799, str3));
                i78Var.X1.g(on6.M0(2131749444, null), j88.l(nd5Var.b), null, null);
                i78Var.Y0(on6.M0(2131750359, null));
                i78Var.o2 = 2131749519;
                i78Var.Z0(nd5Var);
                i78Var.X0(new uf6((Object) u8bVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 18), new cd5(tL_starGiftUnique, str3, (byte) 16), new w78(context2, i3, f6cVar2, i78Var, bool, (byte) 1));
                i78Var.show();
                break;
        }
    }

    public /* synthetic */ xf5(String str, int i, e78 e78Var, Context context, f6c f6cVar, d51 d51Var) {
        this.b = str;
        this.c = i;
        this.d = e78Var;
        this.e = context;
        this.f = f6cVar;
        this.g = d51Var;
    }

    public /* synthetic */ xf5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, f6c f6cVar, String str, u8b u8bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = f6cVar;
        this.b = str;
        this.g = u8bVar;
    }
}
