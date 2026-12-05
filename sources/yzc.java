// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ a95 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ yjc f;

    public /* synthetic */ yzc(WalletEngine2 walletEngine2, byte[] bArr, a95 a95Var, String str, yjc yjcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = a95Var;
        this.e = str;
        this.f = yjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.f;
        String str = this.e;
        a95 a95Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, a95Var, str, yjcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, a95Var, str, yjcVar);
                break;
        }
    }
}
