// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x3c extends q3c {
    public x7c stickerset;
    public int thumb_version;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputStickerSetThumb";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stickerset = x7c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.thumb_version = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1652231205);
        this.stickerset.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.thumb_version);
    }
}
