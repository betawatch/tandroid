// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class y0g implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ qjf c;
    public final /* synthetic */ joe d;
    public final /* synthetic */ String e;

    public /* synthetic */ y0g(WalletEngine2 walletEngine2, qjf qjfVar, joe joeVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = qjfVar;
        this.d = joeVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        joe joeVar = this.d;
        qjf qjfVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(qjfVar, joeVar, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(qjfVar, joeVar, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(qjfVar, joeVar, str);
                break;
        }
    }
}
