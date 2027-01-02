// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ytc extends TLObject {
    public itc data;
    public ArrayList<jtc> files;
    private int flags;
    public jtc front_side;
    public byte[] hash;
    public rtc plain_data;
    public jtc reverse_side;
    public jtc selfie;
    public ArrayList<jtc> translation;
    public kuc type;

    public static ytc a(InputSerializedData inputSerializedData, int i, boolean z) {
        ytc ytcVar;
        if (411017418 != i) {
            ytcVar = null;
        } else {
            ytcVar = new ytc();
            ytcVar.translation = new ArrayList<>();
            ytcVar.files = new ArrayList<>();
        }
        return (ytc) TLObject.TLdeserialize("secureValue", ytcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "secureValue";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.type = kuc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.data = (itc) TLObject.TLdeserialize("secureData", -1964327229 != readInt32 ? null : new itc(), inputSerializedData, readInt32, z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.front_side = jtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reverse_side = jtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.selfie = jtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        byte b = 19;
        if (TLObject.hasFlag(this.flags, 64)) {
            this.translation = Vector.deserialize(inputSerializedData, new tbc(b), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.files = Vector.deserialize(inputSerializedData, new tbc(b), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.plain_data = rtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.hash = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(411017418);
        int flag = TLObject.setFlag(this.flags, 1, this.data != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.front_side != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.reverse_side != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.selfie != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 32, this.plain_data != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt32(this.type.constructor);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.data.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.front_side.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reverse_side.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.selfie.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            Vector.serialize(outputSerializedData, this.translation);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            Vector.serialize(outputSerializedData, this.files);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.plain_data.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeByteArray(this.hash);
    }
}
