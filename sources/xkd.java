// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xkd extends wkd {
    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.timezonesList";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.timezones = Vector.deserialize(inputSerializedData, new lhd((byte) 20), z);
        this.hash = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2071260529);
        Vector.serialize(outputSerializedData, this.timezones);
        outputSerializedData.writeInt32(this.hash);
    }
}
