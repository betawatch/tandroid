// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class znc extends qnc {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photoStrippedSize";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.type = inputSerializedData.readString(z);
        this.bytes = inputSerializedData.readByteArray(z);
        this.h = 50;
        this.w = 50;
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-525288402);
        outputSerializedData.writeString(this.type);
        outputSerializedData.writeByteArray(this.bytes);
    }
}
