// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zyc extends TLMethod {
    public t2c chatlist;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        phc phcVar;
        if (279670215 != i) {
            phcVar = null;
        } else {
            phcVar = new phc();
            phcVar.invites = new ArrayList<>();
            phcVar.chats = new ArrayList<>();
            phcVar.users = new ArrayList<>();
        }
        return (phc) TLObject.TLdeserialize("chatlists.exportedInvites", phcVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "chatlists.getExportedInvites";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-838608253);
        this.chatlist.serializeToStream(outputSerializedData);
    }
}
