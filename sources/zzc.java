// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ yjc c;

    public /* synthetic */ zzc(WalletEngine2 walletEngine2, yjc yjcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = yjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(yjcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(yjcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(yjcVar);
                break;
        }
    }
}
