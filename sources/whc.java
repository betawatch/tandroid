// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class whc extends TLObject {
    public String country;
    public int nearest_dc;
    public int this_dc;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "nearestDc";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.country = inputSerializedData.readString(z);
        this.this_dc = inputSerializedData.readInt32(z);
        this.nearest_dc = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1910892683);
        outputSerializedData.writeString(this.country);
        outputSerializedData.writeInt32(this.this_dc);
        outputSerializedData.writeInt32(this.nearest_dc);
    }
}
