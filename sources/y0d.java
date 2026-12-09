// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ la5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ zkc f;

    public /* synthetic */ y0d(WalletEngine2 walletEngine2, byte[] bArr, la5 la5Var, String str, zkc zkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = la5Var;
        this.e = str;
        this.f = zkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zkc zkcVar = this.f;
        String str = this.e;
        la5 la5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, la5Var, str, zkcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, la5Var, str, zkcVar);
                break;
        }
    }
}
