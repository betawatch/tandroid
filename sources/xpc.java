// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xpc extends vpc {
    public ylc peer;
    public i0d story;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "publicForwardStory";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = ylc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story = i0d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-302797360);
        this.peer.serializeToStream(outputSerializedData);
        this.story.serializeToStream(outputSerializedData);
    }
}
