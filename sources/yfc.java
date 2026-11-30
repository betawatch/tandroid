// default package

import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yfc extends ImageReceiver {
    public final /* synthetic */ zfc K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yfc(zfc zfcVar) {
        super(null);
        this.K1 = zfcVar;
    }

    @Override // org.telegram.messenger.ImageReceiver, dm
    public final void invalidate() {
        this.K1.invalidate();
    }
}
