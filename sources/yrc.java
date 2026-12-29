// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yrc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public zrc attribute;
    public int count;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "starGiftAttributeCounter";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.attribute = (zrc) TLObject.TLdeserialize("StarGiftAttributeId", readInt32 != 520210263 ? readInt32 != 1219145276 ? readInt32 != 1242965043 ? null : new csc() : new bsc() : new asc(), inputSerializedData, readInt32, z);
        this.count = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(783398488);
        this.attribute.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
    }
}
