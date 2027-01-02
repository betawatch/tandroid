// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yhb extends whb {
    public int end_date;
    public int start_date;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "businessAwayMessageScheduleCustom";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.start_date = inputSerializedData.readInt32(z);
        this.end_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-867328308);
        outputSerializedData.writeInt32(this.start_date);
        outputSerializedData.writeInt32(this.end_date);
    }
}
