// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w1c extends c1c {
    public boolean force_file;
    public boolean nosound_video;
    public ArrayList<hzb> stickers = new ArrayList<>();
    public int video_timestamp;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "inputMediaUploadedDocument";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.live_photo = TLObject.hasFlag(readInt32, 256);
        this.nosound_video = TLObject.hasFlag(this.flags, 8);
        this.force_file = TLObject.hasFlag(this.flags, 16);
        this.spoiler = TLObject.hasFlag(this.flags, 32);
        this.file = qzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.thumb = qzb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.mime_type = inputSerializedData.readString(z);
        this.attributes = Vector.deserialize(inputSerializedData, new fce((byte) 18), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.stickers = Vector.deserialize(inputSerializedData, new ffb((byte) 17), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.video_cover = g3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.video_timestamp = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.ttl_seconds = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(58495792);
        int flag = TLObject.setFlag(this.flags, 256, this.live_photo);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 8, this.nosound_video);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 16, this.force_file);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 32, this.spoiler);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 4, this.thumb != null);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 64, this.video_cover != null);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        this.file.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.thumb.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeString(this.mime_type);
        Vector.serialize(outputSerializedData, this.attributes);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serialize(outputSerializedData, this.stickers);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.video_cover.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            outputSerializedData.writeInt32(this.video_timestamp);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt32(this.ttl_seconds);
        }
    }
}
