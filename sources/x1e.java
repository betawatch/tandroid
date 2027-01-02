// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x1e extends TLMethod {
    public String about;
    public g6c bot;
    public String description;
    public hzb description_document;
    public g3c description_photo;
    private int flags;
    public String lang_code;
    public String name;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new isd((byte) 25));
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "bots.setBotInfo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1193502914);
        int flag = TLObject.setFlag(this.flags, 4, this.bot != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.name != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.about != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.description != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.description_photo != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.description_document != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.lang_code);
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeString(this.name);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.about);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.description_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.description_document.serializeToStream(outputSerializedData);
        }
    }
}
