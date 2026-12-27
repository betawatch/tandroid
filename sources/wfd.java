// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wfd extends TLMethod {
    public TLRPC.InputUser bot;
    public boolean fallback;
    public TLRPC.InputFile file;
    public int flags;
    public TLRPC.InputFile video;
    public TLRPC.VideoSize video_emoji_markup;
    public double video_start_ts;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return doc.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "photos.uploadProfilePhoto";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(59286453);
        int flag = TLObject.setFlag(this.flags, 8, this.fallback);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 32, this.bot != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1, this.file != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2, this.video != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.video_emoji_markup != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.bot.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 1)) {
            this.file.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.video.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeDouble(this.video_start_ts);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.video_emoji_markup.serializeToStream(outputSerializedData);
        }
    }
}
