// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class y0d extends x0d {
    int flags;
    public long paid_reaction_count;
    public boolean paid_unlocked;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "storyView";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.blocked = TLObject.hasFlag(readInt32, 1);
        this.blocked_my_stories_from = TLObject.hasFlag(this.flags, 2);
        this.paid_unlocked = TLObject.hasFlag(this.flags, 16);
        this.user_id = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reaction = zpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.paid_reaction_count = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(253083585);
        int flag = TLObject.setFlag(this.flags, 1, this.blocked);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.blocked_my_stories_from);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.paid_unlocked);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 4, this.reaction != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.date);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.reaction.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.paid_reaction_count);
        }
    }
}
