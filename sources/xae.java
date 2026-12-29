// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xae extends TLMethod {
    public g8c peer;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        njd njdVar;
        if (-1343921601 != i) {
            njdVar = null;
        } else {
            njdVar = new njd();
            njdVar.peers = new ArrayList<>();
            njdVar.chats = new ArrayList<>();
            njdVar.users = new ArrayList<>();
        }
        return (njd) TLObject.TLdeserialize("phone.joinAsPeers", njdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.getGroupCallJoinAs";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-277077702);
        this.peer.serializeToStream(outputSerializedData);
    }
}
