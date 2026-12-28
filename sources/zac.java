// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zac extends uac {
    public long query_id;
    public String result_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaAreaVenue";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = vac.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.query_id = inputSerializedData.readInt64(z);
        this.result_id = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1300094593);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.query_id);
        outputSerializedData.writeString(this.result_id);
    }
}
