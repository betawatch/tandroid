// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wzc extends TLMethod {
    public String q;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        dic dicVar;
        if (i == -365775695) {
            dicVar = new dic();
        } else if (i != -352114556) {
            dicVar = null;
        } else {
            cic cicVar = new cic();
            cicVar.peers = new ArrayList<>();
            cicVar.chats = new ArrayList<>();
            cicVar.users = new ArrayList<>();
            dicVar = cicVar;
        }
        return (bic) TLObject.TLdeserialize("contacts.SponsoredPeers", dicVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "contacts.getSponsoredPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1228356717);
        outputSerializedData.writeString(this.q);
    }
}
