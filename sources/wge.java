// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wge extends ImageReceiver {
    public final /* synthetic */ xge Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wge(xge xgeVar) {
        super(null);
        this.Q1 = xgeVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, xn
    public final void invalidate() {
        this.Q1.invalidate();
    }
}
