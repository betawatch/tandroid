// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ w55 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ zec f;

    public /* synthetic */ xuc(WalletEngine2 walletEngine2, byte[] bArr, w55 w55Var, String str, zec zecVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = w55Var;
        this.e = str;
        this.f = zecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zec zecVar = this.f;
        String str = this.e;
        w55 w55Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, w55Var, str, zecVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, w55Var, str, zecVar);
                break;
        }
    }
}
