// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w8c extends p8c {
    public long bot_id;
    public String chat_data;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateBotProfileWidgetData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.chat_data = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-389670232);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeString(this.chat_data);
    }
}
