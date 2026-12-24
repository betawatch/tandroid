// default package

import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ vpc c;
    public final /* synthetic */ TLMethod_wallet_sendTransfer d;
    public final /* synthetic */ String e;

    public /* synthetic */ z5d(WalletEngine2 walletEngine2, vpc vpcVar, TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vpcVar;
        this.d = tLMethod_wallet_sendTransfer;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = this.d;
        vpc vpcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(vpcVar, tLMethod_wallet_sendTransfer, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(vpcVar, tLMethod_wallet_sendTransfer, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(vpcVar, tLMethod_wallet_sendTransfer, str);
                break;
        }
    }
}
