// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xhd implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cid b;

    public /* synthetic */ xhd(cid cidVar, byte b) {
        this.a = b;
        this.b = cidVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        cid cidVar = this.b;
        switch (b) {
            case 0:
                cidVar.m0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!cidVar.isFinished && (n7Var = cidVar.R) != null) {
                    if (user != null) {
                        cn.x1(n7Var);
                        cidVar.t0(null, user);
                        break;
                    } else {
                        cn.g3(new yhd(cidVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
