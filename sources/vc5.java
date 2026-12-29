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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc5 implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ vc5(int i, c cVar, ts7 ts7Var, hd5 hd5Var, String str, byte[] bArr, byte[] bArr2, ule uleVar) {
        this.c = i;
        this.d = cVar;
        this.e = hd5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                hd5 hd5Var = (hd5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                bfe bfeVar = (bfe) obj;
                String str = (String) obj2;
                if (!hd5Var.e || hd5Var.d) {
                    if (bfeVar != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(bfeVar, new lc((byte) 0), new wn4(i, cVar, this.b, bArr, bArr2, bfeVar, hd5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = fj6.M0(2131742311, null);
                        }
                        v41.c0(str);
                        hd5Var.d = false;
                        if (!hd5Var.f) {
                            hd5Var.f = true;
                            hd5Var.b.a();
                        }
                        if (!hd5Var.e) {
                            hd5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                p28 p28Var = (p28) obj6;
                Context context = (Context) obj5;
                ule uleVar = (ule) obj4;
                v41 v41Var = (v41) obj3;
                y1d y1dVar = (y1d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = d38.c;
                String str2 = this.b;
                int i2 = this.c;
                if (y1dVar == null) {
                    hashMap.remove(str2);
                    d38.c();
                    v38.w(context, i2, uleVar, v41Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    d38.c();
                    mk7.w1(i2).d4(y1dVar, false);
                    if (p28Var != null) {
                        p28Var.run();
                    }
                    o41 Q = d38.h().Q(R.raw.contact_check, 36, fj6.M0(2131749463, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                ule uleVar2 = (ule) obj4;
                f1b f1bVar = (f1b) obj3;
                na5 na5Var = (na5) obj;
                Boolean bool = (Boolean) obj2;
                na5Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                na5Var.i = tL_starGiftUnique;
                int i3 = this.c;
                u28 u28Var = new u28(context2, i3, tL_starGiftUnique, uleVar2);
                String str3 = this.b;
                u28Var.c1(fj6.M0(bool.booleanValue() ? 2131749374 : 2131749375, null), fj6.a0(null, null, 2131749752, str3));
                u28Var.X1.g(fj6.M0(2131749401, null), v38.l(na5Var.b), null, null);
                u28Var.Z0(fj6.M0(2131750312, null));
                u28Var.o2 = 2131749476;
                u28Var.a1(na5Var);
                u28Var.Y0(new ya6(f1bVar, tL_starGiftUnique, str3, i3, (byte) 16), new ca5(tL_starGiftUnique, str3, (byte) 17), new i38(context2, i3, uleVar2, u28Var, bool, (byte) 1));
                u28Var.show();
                break;
        }
    }

    public /* synthetic */ vc5(String str, int i, p28 p28Var, Context context, ule uleVar, v41 v41Var) {
        this.b = str;
        this.c = i;
        this.d = p28Var;
        this.e = context;
        this.f = uleVar;
        this.g = v41Var;
    }

    public /* synthetic */ vc5(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ule uleVar, String str, f1b f1bVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = uleVar;
        this.b = str;
        this.g = f1bVar;
    }
}
