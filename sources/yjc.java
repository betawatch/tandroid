// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class yjc extends oic {
    public int flags;
    public ArrayList<xkc> items = new ArrayList<>();
    public boolean reversed;
    public int start;
    public String type;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockOrderedList";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.reversed = TLObject.hasFlag(readInt32, 4);
        this.items = Vector.deserialize(inputSerializedData, new tbc((byte) 8), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.start = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.type = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(534181569);
        int flag = TLObject.setFlag(this.flags, 4, this.reversed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.type != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serialize(outputSerializedData, this.items);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.start);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.type);
        }
    }
}
