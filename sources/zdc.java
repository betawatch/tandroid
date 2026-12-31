// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zdc extends gac {
    public int icon_color;
    public long icon_emoji_id;
    public boolean title_missing;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionTopicCreate";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.title_missing = TLObject.hasFlag(readInt32, 2);
        this.title = inputSerializedData.readString(z);
        this.icon_color = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.icon_emoji_id = inputSerializedData.readInt64(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(228168278);
        int flag = TLObject.setFlag(this.flags, 2, this.title_missing);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeInt32(this.icon_color);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.icon_emoji_id);
        }
    }
}
