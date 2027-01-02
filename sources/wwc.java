// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wwc extends ewc {
    public dsb document;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAttributePattern";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
        this.document = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.rarity = kwc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1315997162);
        outputSerializedData.writeString(this.name);
        this.document.serializeToStream(outputSerializedData);
        this.rarity.serializeToStream(outputSerializedData);
    }
}
