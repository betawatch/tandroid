// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class vjc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static vjc a(InputSerializedData inputSerializedData, int i, boolean z) {
        wjc wjcVar;
        if (i == 1146512295) {
            wjcVar = new wjc();
        } else if (i != 1640638931) {
            wjcVar = null;
        } else {
            xjc xjcVar = new xjc();
            xjcVar.users = new ArrayList<>();
            wjcVar = xjcVar;
        }
        return (vjc) TLObject.TLdeserialize("messages.ChatInviteJoinResult", wjcVar, inputSerializedData, i, z);
    }
}
