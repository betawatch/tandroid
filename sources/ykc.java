// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ykc extends xkc {
    public ArrayList<oic> blocks = new ArrayList<>();
    public String type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageListOrderedItemBlocks";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.checkbox = TLObject.hasFlag(readInt32, 1);
        this.checked = TLObject.hasFlag(this.flags, 2);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.num = inputSerializedData.readString(z);
        }
        this.blocks = Vector.deserialize(inputSerializedData, new ffb((byte) 18), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.value = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.type = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1879910928);
        int flag = TLObject.setFlag(this.flags, 1, this.checkbox);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.checked);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.num != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.type != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.num);
        }
        Vector.serialize(outputSerializedData, this.blocks);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt32(this.value);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeString(this.type);
        }
    }
}
