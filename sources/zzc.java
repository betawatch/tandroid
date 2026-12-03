// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzc implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j0d b;

    public /* synthetic */ zzc(j0d j0dVar, byte b) {
        this.a = b;
        this.b = j0dVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        j0d j0dVar = this.b;
        switch (b) {
            case 0:
                j0dVar.r0((String) obj);
                break;
            case 1:
                j0dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                j0dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                j0dVar.r0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
