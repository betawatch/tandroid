// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vpd extends upd {
    public String data;
    public long hash;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.widgetPublicData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.data = inputSerializedData.readString(z);
        this.period = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(71908351);
        outputSerializedData.writeInt64(this.hash);
        outputSerializedData.writeString(this.data);
        outputSerializedData.writeInt32(this.period);
    }
}
