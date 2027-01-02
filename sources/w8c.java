// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w8c extends m8c {
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "mediaAreaSuggestedReaction";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.dark = TLObject.hasFlag(readInt32, 1);
        this.flipped = TLObject.hasFlag(this.flags, 2);
        this.coordinates = n8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reaction = zpc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(340088945);
        int flag = TLObject.setFlag(this.flags, 1, this.dark);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.flipped);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.coordinates.serializeToStream(outputSerializedData);
        this.reaction.serializeToStream(outputSerializedData);
    }
}
