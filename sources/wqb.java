// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wqb extends nqb {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "decryptedMessageMediaGeoPoint";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.lat = inputSerializedData.readDouble(z);
        this._long = inputSerializedData.readDouble(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(893913689);
        outputSerializedData.writeDouble(this.lat);
        outputSerializedData.writeDouble(this._long);
    }
}
