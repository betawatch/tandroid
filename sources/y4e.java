// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y4e extends TLMethod {
    public byte[] option;
    public byte[] random_id;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        j9d j9dVar;
        if (i != -2073059774) {
            j9dVar = i != -1384544183 ? i != 1044107055 ? null : new k9d() : new m9d();
        } else {
            l9d l9dVar = new l9d();
            l9dVar.options = new ArrayList<>();
            j9dVar = l9dVar;
        }
        return (j9d) TLObject.TLdeserialize("channels.SponsoredMessageReportResult", j9dVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.reportSponsoredMessage";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(315355332);
        outputSerializedData.writeByteArray(this.random_id);
        outputSerializedData.writeByteArray(this.option);
    }
}
