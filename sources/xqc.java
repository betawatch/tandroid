// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class xqc extends rqc {
    int flags;
    public boolean is_persistent;
    public boolean resize;
    public ArrayList<r7c> rows = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "replyKeyboardMarkup";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.resize = TLObject.hasFlag(readInt32, 1);
        this.single_use = TLObject.hasFlag(this.flags, 2);
        this.selective = TLObject.hasFlag(this.flags, 4);
        this.is_persistent = TLObject.hasFlag(this.flags, 16);
        this.force_reply = TLObject.hasFlag(this.flags, 32);
        this.rows = Vector.deserialize(inputSerializedData, new tbc((byte) 16), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.placeholder = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2049074735);
        int flag = TLObject.setFlag(this.flags, 1, this.resize);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.single_use);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.selective);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 16, this.is_persistent);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.force_reply);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 8, this.placeholder != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        Vector.serialize(outputSerializedData, this.rows);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.placeholder);
        }
    }
}
