// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class wcd extends ucd {
    public static final int constructor = 29770178;
    public int center_color;
    public int edge_color;
    public int end_date;
    public fwc gift;
    public int text_color;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "webPageAttributeStarGiftAuction";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        jxc jxcVar;
        this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.end_date = inputSerializedData.readInt32(z);
        fwc fwcVar = this.gift;
        if (fwcVar == null || (jxcVar = fwcVar.background) == null) {
            return;
        }
        this.center_color = jxcVar.center_color;
        this.edge_color = jxcVar.edge_color;
        this.text_color = jxcVar.text_color;
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        this.gift.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.end_date);
    }
}
