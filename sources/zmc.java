// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class zmc extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static zmc a(InputSerializedData inputSerializedData, int i, boolean z) {
        bnc bncVar;
        if (i == -1071681560) {
            bncVar = new bnc();
        } else if (i == -130358751) {
            anc ancVar = new anc();
            ancVar.dialogs = new ArrayList<>();
            ancVar.messages = new ArrayList<>();
            ancVar.chats = new ArrayList<>();
            ancVar.users = new ArrayList<>();
            bncVar = ancVar;
        } else if (i != 1153080793) {
            bncVar = null;
        } else {
            cnc cncVar = new cnc();
            cncVar.dialogs = new ArrayList<>();
            cncVar.messages = new ArrayList<>();
            cncVar.chats = new ArrayList<>();
            cncVar.users = new ArrayList<>();
            bncVar = cncVar;
        }
        return (zmc) TLObject.TLdeserialize("messages.SavedDialogs", bncVar, inputSerializedData, i, z);
    }
}
