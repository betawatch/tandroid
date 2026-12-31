// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wmb extends TLObject {
    public int date;
    public mfc media;

    public static wmb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wmb) TLObject.TLdeserialize("botPreviewMedia", 602479523 != i ? null : new wmb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "botPreviewMedia";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.media = mfc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(602479523);
        outputSerializedData.writeInt32(this.date);
        this.media.serializeToStream(outputSerializedData);
    }
}
