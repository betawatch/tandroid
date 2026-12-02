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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y75 implements ohc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ y75(int i, c cVar, fo7 fo7Var, k85 k85Var, String str, byte[] bArr, byte[] bArr2, atb atbVar) {
        this.c = i;
        this.d = cVar;
        this.e = k85Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                k85 k85Var = (k85) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!k85Var.e || k85Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new hc((byte) 0), new al4(i, cVar, this.b, bArr, bArr2, sendtransfer, k85Var));
                        break;
                    } else {
                        if (str == null) {
                            str = ue6.M0(2131742545, null);
                        }
                        p31.c0(str);
                        k85Var.d = false;
                        if (!k85Var.f) {
                            k85Var.f = true;
                            k85Var.b.a();
                        }
                        if (!k85Var.e) {
                            k85Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                qw7 qw7Var = (qw7) obj6;
                Context context = (Context) obj5;
                atb atbVar = (atb) obj4;
                p31 p31Var = (p31) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = dx7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    dx7.c();
                    qx7.u(context, i2, atbVar, p31Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    dx7.c();
                    fg7.s1(i2).Y3(updates, false);
                    if (qw7Var != null) {
                        qw7Var.run();
                    }
                    h31 Q = dx7.h().Q(R.raw.contact_check, 36, ue6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                atb atbVar2 = (atb) obj4;
                iwa iwaVar = (iwa) obj3;
                p55 p55Var = (p55) obj;
                Boolean bool = (Boolean) obj2;
                p55Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                p55Var.i = tL_starGiftUnique;
                int i3 = this.c;
                uw7 uw7Var = new uw7(context2, i3, tL_starGiftUnique, atbVar2);
                String str3 = this.b;
                uw7Var.b1(ue6.M0(bool.booleanValue() ? 2131749466 : 2131749467, null), ue6.a0(null, null, 2131749824, str3));
                uw7Var.U1.g(ue6.M0(2131749493, null), qx7.j(p55Var.b), null, null);
                uw7Var.Y0(ue6.M0(2131750385, null));
                uw7Var.l2 = 2131749568;
                uw7Var.Z0(p55Var);
                uw7Var.X0(new a76((Object) iwaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 16), new z55(tL_starGiftUnique, str3, (byte) 14), new fx7(context2, i3, atbVar2, uw7Var, bool, (byte) 1));
                uw7Var.show();
                break;
        }
    }

    public /* synthetic */ y75(String str, int i, qw7 qw7Var, Context context, atb atbVar, p31 p31Var) {
        this.b = str;
        this.c = i;
        this.d = qw7Var;
        this.e = context;
        this.f = atbVar;
        this.g = p31Var;
    }

    public /* synthetic */ y75(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, atb atbVar, String str, iwa iwaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = atbVar;
        this.b = str;
        this.g = iwaVar;
    }
}
