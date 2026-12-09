// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ylc extends ImageReceiver {
    public final /* synthetic */ zlc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylc(zlc zlcVar) {
        super(null);
        this.K1 = zlcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, ym
    public final void invalidate() {
        this.K1.invalidate();
    }
}
