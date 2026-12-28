// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xnc extends tnc {
    public String emoticon;
    public vxb interaction;
    public int msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "sendMessageEmojiInteraction";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.interaction = vxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(630664139);
        outputSerializedData.writeString(this.emoticon);
        outputSerializedData.writeInt32(this.msg_id);
        this.interaction.serializeToStream(outputSerializedData);
    }
}
