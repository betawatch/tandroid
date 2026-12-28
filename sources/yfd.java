// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yfd extends TLObject {
    public ArrayList<jqc> next_prices;
    public ArrayList<jqc> prices;
    public ArrayList<fpc> sample_attributes;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.starGiftUpgradePreview";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sample_attributes = Vector.deserialize(inputSerializedData, new vce((byte) 13), z);
        byte b = 19;
        this.prices = Vector.deserialize(inputSerializedData, new ncd(b), z);
        this.next_prices = Vector.deserialize(inputSerializedData, new ncd(b), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1038213101);
        Vector.serialize(outputSerializedData, this.sample_attributes);
        Vector.serialize(outputSerializedData, this.prices);
        Vector.serialize(outputSerializedData, this.next_prices);
    }
}
