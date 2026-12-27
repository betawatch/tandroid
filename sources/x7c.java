// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x7c extends TLObject {
    public int center_color;
    public int edge_color;
    public int text_color;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftBackground";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1342872680);
        outputSerializedData.writeInt32(this.center_color);
        outputSerializedData.writeInt32(this.edge_color);
        outputSerializedData.writeInt32(this.text_color);
    }
}
