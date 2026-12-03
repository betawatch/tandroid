// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x55 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x55(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                l65 l65Var = (l65) this.d;
                iic iicVar = (iic) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    wt2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(proofchallenge.expires - currentTime);
                    sb.append("s");
                    c.S(sb.toString());
                    Utilities.d.c(new z55(cVar, z, l65Var, proofchallenge, currentTime, iicVar));
                    break;
                } else {
                    l65Var.close();
                    iicVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                r85 r85Var = (r85) this.c;
                st stVar = (st) this.d;
                n85 n85Var = (n85) this.e;
                boolean z2 = this.b;
                l65 l65Var2 = (l65) obj;
                String str = (String) obj2;
                if (l65Var2 != null && str == null) {
                    l65 b = l65Var2.b();
                    t65 t65Var = new t65(b, stVar, (byte) 5);
                    String str2 = n85Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = n85Var.a;
                    if (!"sendTransaction".equals(str2) || !yg7.s1(r85Var.a).Y3.contains(r85.k(tonconnectsession.id, n85Var.b).concat(".transfer"))) {
                        j85 j85Var = new j85(r85Var, n85Var, t65Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            r85Var.f.sendRequestTyped(tonconnectregisterkey, new pc((byte) 0), new lv0((Object) t65Var, (Object) b, (Object) n85Var, (Object) j85Var, (byte) 10));
                            break;
                        } else {
                            j85Var.a(null);
                            break;
                        }
                    } else {
                        r85Var.B(n85Var, b, t65Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    stVar.a(str);
                    break;
                }
                break;
        }
    }
}
