// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vvb extends TLObject {
    public boolean autofill_new_broadcasts;
    public boolean autofill_new_correspondents;
    public boolean autofill_public_groups;
    private int flags;
    public int id;
    public cob photo;
    public String title;

    public static vvb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (vvb) TLObject.TLdeserialize("folder", -11252123 != i ? null : new vvb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "folder";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.autofill_new_broadcasts = TLObject.hasFlag(readInt32, 1);
        this.autofill_public_groups = TLObject.hasFlag(this.flags, 2);
        this.autofill_new_correspondents = TLObject.hasFlag(this.flags, 4);
        this.id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.photo = cob.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-11252123);
        int flag = TLObject.setFlag(this.flags, 1, this.autofill_new_broadcasts);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.autofill_public_groups);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.autofill_new_correspondents);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.photo != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.photo.serializeToStream(outputSerializedData);
        }
    }
}
