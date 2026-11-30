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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y55 implements zec {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ y55(int i, c cVar, dm7 dm7Var, k65 k65Var, String str, byte[] bArr, byte[] bArr2, kqb kqbVar) {
        this.c = i;
        this.d = cVar;
        this.e = k65Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                k65 k65Var = (k65) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!k65Var.e || k65Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new hc((byte) 0), new yj4(i, cVar, this.b, bArr, bArr2, sendtransfer, k65Var));
                        break;
                    } else {
                        if (str == null) {
                            str = sc6.M0(2131742609, null);
                        }
                        e31.c0(str);
                        k65Var.d = false;
                        if (!k65Var.f) {
                            k65Var.f = true;
                            k65Var.b.a();
                        }
                        if (!k65Var.e) {
                            k65Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                du7 du7Var = (du7) obj6;
                Context context = (Context) obj5;
                kqb kqbVar = (kqb) obj4;
                e31 e31Var = (e31) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = qu7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    qu7.c();
                    ev7.u(context, i2, kqbVar, e31Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    qu7.c();
                    ce7.s1(i2).Y3(updates, false);
                    if (du7Var != null) {
                        du7Var.run();
                    }
                    w21 Q = qu7.h().Q(R.raw.contact_check, 36, sc6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                kqb kqbVar2 = (kqb) obj4;
                vta vtaVar = (vta) obj3;
                x35 x35Var = (x35) obj;
                Boolean bool = (Boolean) obj2;
                x35Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                x35Var.i = tL_starGiftUnique;
                int i3 = this.c;
                hu7 hu7Var = new hu7(context2, i3, tL_starGiftUnique, kqbVar2);
                String str3 = this.b;
                hu7Var.h1(sc6.M0(bool.booleanValue() ? 2131749466 : 2131749467, null), sc6.a0(null, null, 2131749824, str3));
                hu7Var.Y1.g(sc6.M0(2131749493, null), ev7.j(x35Var.b), null, null);
                hu7Var.e1(sc6.M0(2131750385, null));
                hu7Var.p2 = 2131749568;
                hu7Var.f1(x35Var);
                hu7Var.d1(new a56((Object) vtaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 15), new s45(tL_starGiftUnique, str3, (byte) 13), new su7(context2, i3, kqbVar2, hu7Var, bool, (byte) 1));
                hu7Var.show();
                break;
        }
    }

    public /* synthetic */ y55(String str, int i, du7 du7Var, Context context, kqb kqbVar, e31 e31Var) {
        this.b = str;
        this.c = i;
        this.d = du7Var;
        this.e = context;
        this.f = kqbVar;
        this.g = e31Var;
    }

    public /* synthetic */ y55(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, kqb kqbVar, String str, vta vtaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = kqbVar;
        this.b = str;
        this.g = vtaVar;
    }
}
