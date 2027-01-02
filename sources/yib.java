// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yib extends sib {
    public a5c new_stickerset;
    public a5c prev_stickerset;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelAdminLogEventActionChangeEmojiStickerSet";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_stickerset = a5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_stickerset = a5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1188577451);
        this.prev_stickerset.serializeToStream(outputSerializedData);
        this.new_stickerset.serializeToStream(outputSerializedData);
    }
}
