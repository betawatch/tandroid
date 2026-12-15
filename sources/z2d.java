// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ smc c;

    public /* synthetic */ z2d(AtomicBoolean atomicBoolean, smc smcVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = smcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        smc smcVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, smcVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, smcVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, smcVar);
                break;
        }
    }
}
