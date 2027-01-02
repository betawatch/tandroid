// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zqd extends TLObject {
    public boolean chat_notifications_enabled;
    public ArrayList<jlb> chats;
    public int count;
    public int flags;
    public ArrayList<btc> gifts;
    public boolean inexact;
    public String next_offset;
    public ArrayList<w8d> users;

    public static zqd a(InputSerializedData inputSerializedData, int i, boolean z) {
        zqd zqdVar;
        if (-1779201615 != i) {
            zqdVar = null;
        } else {
            zqdVar = new zqd();
            zqdVar.gifts = new ArrayList<>();
            zqdVar.chats = new ArrayList<>();
            zqdVar.users = new ArrayList<>();
        }
        return (zqd) TLObject.TLdeserialize("payments.savedStarGifts", zqdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.savedStarGifts";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.inexact = TLObject.hasFlag(readInt32, 4);
        this.count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.chat_notifications_enabled = inputSerializedData.readBool(z);
        }
        byte b = 20;
        this.gifts = Vector.deserialize(inputSerializedData, new kmd(b), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.next_offset = inputSerializedData.readString(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new j0d((byte) 8), z);
        this.users = Vector.deserialize(inputSerializedData, new fce(b), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1779201615);
        int flag = TLObject.setFlag(this.flags, 4, this.inexact);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.next_offset != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.count);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeBool(this.chat_notifications_enabled);
        }
        Vector.serialize(outputSerializedData, this.gifts);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.next_offset);
        }
        Vector.serialize(outputSerializedData, this.chats);
        Vector.serialize(outputSerializedData, this.users);
    }
}
