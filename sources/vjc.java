// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vjc extends TLObject {
    public int expires_date;
    public String provider;
    public String session_id;
    public String url;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "onrampSession";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.provider = inputSerializedData.readString(z);
        this.session_id = inputSerializedData.readString(z);
        this.url = inputSerializedData.readString(z);
        this.expires_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-773575132);
        outputSerializedData.writeString(this.provider);
        outputSerializedData.writeString(this.session_id);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.expires_date);
    }
}
