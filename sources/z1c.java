// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z1c extends c1c {
    public boolean force_large_media;
    public boolean force_small_media;
    public boolean optional;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaWebPage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.force_large_media = TLObject.hasFlag(readInt32, 1);
        this.force_small_media = TLObject.hasFlag(this.flags, 2);
        this.optional = TLObject.hasFlag(this.flags, 4);
        this.url = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1038383031);
        int flag = TLObject.setFlag(this.flags, 1, this.force_large_media);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.force_small_media);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.optional);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.url);
    }
}
