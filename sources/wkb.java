// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wkb extends TLObject {
    public boolean add_admins;
    public boolean ban_users;
    public boolean change_info;
    public boolean delete_messages;
    public boolean edit_messages;
    private int flags;
    public boolean invite_link;
    public boolean invite_users;
    public boolean manage_call;
    public boolean pin_messages;
    public boolean post_messages;

    public static wkb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wkb) TLObject.TLdeserialize("channelAdminRights", 1568467877 != i ? null : new wkb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.manage_call = TLObject.hasFlag(readInt32, 1024);
        this.change_info = TLObject.hasFlag(this.flags, 1);
        this.post_messages = TLObject.hasFlag(this.flags, 2);
        this.edit_messages = TLObject.hasFlag(this.flags, 4);
        this.delete_messages = TLObject.hasFlag(this.flags, 8);
        this.ban_users = TLObject.hasFlag(this.flags, 16);
        this.invite_users = TLObject.hasFlag(this.flags, 32);
        this.invite_link = TLObject.hasFlag(this.flags, 64);
        this.pin_messages = TLObject.hasFlag(this.flags, 128);
        this.add_admins = TLObject.hasFlag(this.flags, 512);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1568467877);
        int flag = TLObject.setFlag(this.flags, 1024, this.manage_call);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.change_info);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.post_messages);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.edit_messages);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8, this.delete_messages);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 16, this.ban_users);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 32, this.invite_users);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 64, this.invite_link);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 128, this.pin_messages);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, 512, this.add_admins);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
    }
}
