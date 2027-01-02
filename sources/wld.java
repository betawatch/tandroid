// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class wld extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static wld a(InputSerializedData inputSerializedData, int i, boolean z) {
        xld xldVar;
        if (i == 1146512295) {
            xldVar = new xld();
        } else if (i != 1640638931) {
            xldVar = null;
        } else {
            yld yldVar = new yld();
            yldVar.users = new ArrayList<>();
            xldVar = yldVar;
        }
        return (wld) TLObject.TLdeserialize("messages.ChatInviteJoinResult", xldVar, inputSerializedData, i, z);
    }
}
