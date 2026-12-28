// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v8f extends ImageReceiver {
    public final /* synthetic */ w8f Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8f(w8f w8fVar) {
        super(null);
        this.Q1 = w8fVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, kn
    public final void invalidate() {
        this.Q1.invalidate();
    }
}
