// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xkb extends TLObject {
    public boolean embed_links;
    private int flags;
    public boolean send_games;
    public boolean send_gifs;
    public boolean send_inline;
    public boolean send_media;
    public boolean send_messages;
    public boolean send_stickers;
    public int until_date;
    public boolean view_messages;

    public static xkb a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xkb) TLObject.TLdeserialize("channelBannedRights", 1489977929 != i ? null : new xkb(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "channelBannedRights";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.view_messages = TLObject.hasFlag(readInt32, 1);
        this.send_messages = TLObject.hasFlag(this.flags, 2);
        this.send_media = TLObject.hasFlag(this.flags, 4);
        this.send_stickers = TLObject.hasFlag(this.flags, 8);
        this.send_gifs = TLObject.hasFlag(this.flags, 16);
        this.send_games = TLObject.hasFlag(this.flags, 32);
        this.send_inline = TLObject.hasFlag(this.flags, 64);
        this.embed_links = TLObject.hasFlag(this.flags, 128);
        this.until_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1489977929);
        int flag = TLObject.setFlag(this.flags, 1, this.view_messages);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.send_messages);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.send_media);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.send_stickers);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 16, this.send_gifs);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, 32, this.send_games);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, 64, this.send_inline);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, 128, this.embed_links);
        this.flags = flag8;
        outputSerializedData.writeInt32(flag8);
        outputSerializedData.writeInt32(this.until_date);
    }
}
