// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yuc extends uuc {
    public String emoticon;
    public nub interaction;
    public int msg_id;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "sendMessageEmojiInteraction";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.interaction = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(630664139);
        outputSerializedData.writeString(this.emoticon);
        outputSerializedData.writeInt32(this.msg_id);
        this.interaction.serializeToStream(outputSerializedData);
    }
}
