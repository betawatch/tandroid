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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z75 implements lhc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ z75(int i, c cVar, fo7 fo7Var, l85 l85Var, String str, byte[] bArr, byte[] bArr2, ysb ysbVar) {
        this.c = i;
        this.d = cVar;
        this.e = l85Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                l85 l85Var = (l85) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!l85Var.e || l85Var.d) {
                    if (sendtransfer != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(sendtransfer, new hc((byte) 0), new al4(i, cVar, this.b, bArr, bArr2, sendtransfer, l85Var));
                        break;
                    } else {
                        if (str == null) {
                            str = ve6.M0(2131742550, null);
                        }
                        p31.c0(str);
                        l85Var.d = false;
                        if (!l85Var.f) {
                            l85Var.f = true;
                            l85Var.b.a();
                        }
                        if (!l85Var.e) {
                            l85Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                pw7 pw7Var = (pw7) obj6;
                Context context = (Context) obj5;
                ysb ysbVar = (ysb) obj4;
                p31 p31Var = (p31) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = cx7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (updates == null) {
                    hashMap.remove(str2);
                    cx7.c();
                    px7.u(context, i2, ysbVar, p31Var, tL_error, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    cx7.c();
                    fg7.s1(i2).Y3(updates, false);
                    if (pw7Var != null) {
                        pw7Var.run();
                    }
                    h31 Q = cx7.h().Q(R.raw.contact_check, 36, ve6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                ysb ysbVar2 = (ysb) obj4;
                hwa hwaVar = (hwa) obj3;
                q55 q55Var = (q55) obj;
                Boolean bool = (Boolean) obj2;
                q55Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                q55Var.i = tL_starGiftUnique;
                int i3 = this.c;
                tw7 tw7Var = new tw7(context2, i3, tL_starGiftUnique, ysbVar2);
                String str3 = this.b;
                tw7Var.b1(ve6.M0(bool.booleanValue() ? 2131749466 : 2131749467, null), ve6.a0(null, null, 2131749824, str3));
                tw7Var.U1.g(ve6.M0(2131749493, null), px7.j(q55Var.b), null, null);
                tw7Var.Y0(ve6.M0(2131750385, null));
                tw7Var.l2 = 2131749568;
                tw7Var.Z0(q55Var);
                tw7Var.X0(new b76((Object) hwaVar, (Object) tL_starGiftUnique, (Object) str3, i3, (byte) 15), new a65(tL_starGiftUnique, str3, (byte) 14), new ex7(context2, i3, ysbVar2, tw7Var, bool, (byte) 1));
                tw7Var.show();
                break;
        }
    }

    public /* synthetic */ z75(String str, int i, pw7 pw7Var, Context context, ysb ysbVar, p31 p31Var) {
        this.b = str;
        this.c = i;
        this.d = pw7Var;
        this.e = context;
        this.f = ysbVar;
        this.g = p31Var;
    }

    public /* synthetic */ z75(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, ysb ysbVar, String str, hwa hwaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = ysbVar;
        this.b = str;
        this.g = hwaVar;
    }
}
