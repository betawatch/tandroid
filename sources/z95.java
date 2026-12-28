// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z95 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z95(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                oa5 oa5Var = (oa5) this.d;
                w7f w7fVar = (w7f) this.e;
                boolean z = this.b;
                fjd fjdVar = (fjd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (fjdVar != null) {
                    int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                    StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                    du2.w(sb, fjdVar.expires, ", now = ", currentTime, ", expires in ");
                    sb.append(fjdVar.expires - currentTime);
                    sb.append("s");
                    c.V(sb.toString());
                    Utilities.d.b(new ca5(cVar, z, oa5Var, fjdVar, currentTime, w7fVar));
                    break;
                } else {
                    oa5Var.close();
                    w7fVar.a(null, tL_error == null ? "NULL_ERROR" : tL_error.text);
                    break;
                }
            default:
                sc5 sc5Var = (sc5) this.c;
                sh7 sh7Var = (sh7) this.d;
                pc5 pc5Var = (pc5) this.e;
                boolean z2 = this.b;
                oa5 oa5Var2 = (oa5) obj;
                String str = (String) obj2;
                if (oa5Var2 != null && str == null) {
                    oa5 b = oa5Var2.b();
                    aa5 aa5Var = new aa5(b, sh7Var, (byte) 8);
                    String str2 = pc5Var.e;
                    ssc sscVar = pc5Var.a;
                    if (!"sendTransaction".equals(str2) || !gj7.w1(sc5Var.a).d4.contains(sc5.k(sscVar.id, pc5Var.b).concat(".transfer"))) {
                        kc5 kc5Var = new kc5(sc5Var, pc5Var, aa5Var, z2, b);
                        if (!sscVar.closed) {
                            nce nceVar = new nce();
                            nceVar.session_id = sscVar.id;
                            nceVar.client_id = sscVar.client_id;
                            sc5Var.f.sendRequestTyped(nceVar, new lc((byte) 0), new ew0((Object) aa5Var, (Object) b, (Object) pc5Var, (Object) kc5Var, (byte) 10));
                            break;
                        } else {
                            kc5Var.a(null);
                            break;
                        }
                    } else {
                        sc5Var.B(pc5Var, b, aa5Var);
                        break;
                    }
                } else {
                    if (str == null) {
                        str = "Recovery phrase is unavailable";
                    }
                    sh7Var.a(str);
                    break;
                }
        }
    }
}
