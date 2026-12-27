// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wec extends TLObject {
    public d6c rect;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageMappedTrack";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.rect = (d6c) TLObject.TLdeserialize("rect", 767576119 != readInt32 ? null : new d6c(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-973837270);
        this.rect.serializeToStream(outputSerializedData);
    }
}
