// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w0d extends t0d {
    public i0d story;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "storyReactionPublicRepost";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer_id = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        i0d a = i0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story = a;
        if (a != null) {
            a.dialogId = pth.n(this.peer_id);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-808644845);
        this.peer_id.serializeToStream(outputSerializedData);
        this.story.serializeToStream(outputSerializedData);
    }
}
