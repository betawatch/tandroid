// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xrc extends TLObject {
    public int album_id;
    private int flags;
    public TLRPC.Photo icon_photo;
    public TLRPC.Document icon_video;
    public String title;

    public static xrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xrc) TLObject.TLdeserialize("storyAlbum", -1826262950 != i ? null : new xrc(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "storyAlbum";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.album_id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.icon_video = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1826262950);
        int flag = TLObject.setFlag(this.flags, 1, this.icon_photo != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.icon_video != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeInt32(this.album_id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.icon_video.serializeToStream(outputSerializedData);
        }
    }
}
