// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.a;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class v55 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a b;

    public /* synthetic */ v55(a aVar, byte b) {
        this.a = b;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [bvb] */
    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        a aVar = this.b;
        switch (b) {
            case 0:
                WalletEngine2.ImportedWalletProof importedWalletProof = (WalletEngine2.ImportedWalletProof) obj;
                String str = (String) obj2;
                c cVar = aVar.d;
                if (importedWalletProof != null) {
                    yne yneVar = new yne();
                    yneVar.new_public_key = aVar.c;
                    ccd ccdVar = new ccd();
                    yneVar.proof = ccdVar;
                    ccdVar.signature = importedWalletProof.signature;
                    ccdVar.timestamp = importedWalletProof.timestamp;
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(yneVar, new mc((byte) 0), new v55(aVar, (byte) 1));
                    break;
                } else {
                    c.o("disable backup: failed to prove challenge: ".concat(str != null ? str : "NULL_ERROR"));
                    break;
                }
            default:
                ecd ecdVar = (ecd) obj;
                ?? r5 = (bvb) obj2;
                c cVar2 = aVar.d;
                if (ecdVar != null) {
                    cVar2.G0(ecdVar);
                    cVar2.f0();
                    pm.i3(new yn3((byte) 8), 1000L);
                    break;
                } else {
                    StringBuilder sb = new StringBuilder("disable backup: failed to disable backup on server: ");
                    sb.append((Object) (r5 != 0 ? r5 : "NULL_ERROR"));
                    c.o(sb.toString());
                    break;
                }
        }
    }
}
