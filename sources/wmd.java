// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class wmd extends TLObject {
    /* JADX WARN: Multi-variable type inference failed */
    public static wmd a(InputSerializedData inputSerializedData, int i, boolean z) {
        xmd xmdVar;
        if (i == 410107472) {
            xmd xmdVar2 = new xmd();
            xmdVar2.users = new ArrayList<>();
            xmdVar = xmdVar2;
        } else if (i != 572915951) {
            xmdVar = null;
        } else {
            ymd ymdVar = new ymd();
            ymdVar.users = new ArrayList<>();
            xmdVar = ymdVar;
        }
        return (wmd) TLObject.TLdeserialize("messages.ExportedChatInvite", xmdVar, inputSerializedData, i, z);
    }
}
