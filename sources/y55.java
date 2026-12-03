// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y55 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ y55(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                m65 m65Var = (m65) this.d;
                jic jicVar = (jic) this.e;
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
                    Utilities.d.c(new a65(cVar, z, m65Var, proofchallenge, currentTime, jicVar));
                    break;
                } else {
                    m65Var.close();
                    jicVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                s85 s85Var = (s85) this.c;
                st stVar = (st) this.d;
                o85 o85Var = (o85) this.e;
                boolean z2 = this.b;
                m65 m65Var2 = (m65) obj;
                String str = (String) obj2;
                if (m65Var2 != null && str == null) {
                    m65 b = m65Var2.b();
                    u65 u65Var = new u65(b, stVar, (byte) 5);
                    String str2 = o85Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = o85Var.a;
                    if (!"sendTransaction".equals(str2) || !zg7.s1(s85Var.a).Y3.contains(s85.k(tonconnectsession.id, o85Var.b).concat(".transfer"))) {
                        k85 k85Var = new k85(s85Var, o85Var, u65Var, z2, b);
                        if (!tonconnectsession.closed) {
                            TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                            tonconnectregisterkey.session_id = tonconnectsession.id;
                            tonconnectregisterkey.client_id = tonconnectsession.client_id;
                            s85Var.f.sendRequestTyped(tonconnectregisterkey, new pc((byte) 0), new lv0((Object) u65Var, (Object) b, (Object) o85Var, (Object) k85Var, (byte) 10));
                            break;
                        } else {
                            k85Var.a(null);
                            break;
                        }
                    } else {
                        s85Var.B(o85Var, b, u65Var);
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
