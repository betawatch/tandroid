// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zic extends oic {
    public boolean align_center;
    public boolean align_left;
    public boolean align_right;
    public ArrayList<qkc> buttons = new ArrayList<>();
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "pageBlockButtonRow";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.align_left = TLObject.hasFlag(readInt32, 1);
        this.align_center = TLObject.hasFlag(this.flags, 2);
        this.align_right = TLObject.hasFlag(this.flags, 4);
        this.buttons = Vector.deserialize(inputSerializedData, new tbc((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1835270936);
        int flag = TLObject.setFlag(this.flags, 1, this.align_left);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.align_center);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.align_right);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        Vector.serialize(outputSerializedData, this.buttons);
    }
}
