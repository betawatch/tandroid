// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x1c extends v1c {
    public ArrayList<String> emoticons;
    public String keyword;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "emojiKeywordDeleted";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.keyword = inputSerializedData.readString(z);
        this.emoticons = Vector.deserializeString(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(594408994);
        outputSerializedData.writeString(this.keyword);
        Vector.serializeString(outputSerializedData, this.emoticons);
    }
}
