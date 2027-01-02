// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class yad extends TLObject {
    public qqc rect;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "videoMessageMappedTrack";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.rect = (qqc) TLObject.TLdeserialize("rect", 767576119 != readInt32 ? null : new qqc(), inputSerializedData, readInt32, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-973837270);
        this.rect.serializeToStream(outputSerializedData);
    }
}
