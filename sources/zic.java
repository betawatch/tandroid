// default package

import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class zic extends xic {
    public final /* synthetic */ byte a;

    public /* synthetic */ zic(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        switch (this.a) {
            case 0:
                return "phoneCallDiscardReasonDisconnect";
            default:
                return "phoneCallDiscardReasonHangup";
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(-527056480);
                break;
            default:
                outputSerializedData.writeInt32(1471006352);
                break;
        }
    }
}
