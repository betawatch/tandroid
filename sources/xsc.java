// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xsc extends TLObject {
    public ylc peer;
    public int top_message;
    public int unread_reactions_count;

    public static xsc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xsc) TLObject.TLdeserialize("SavedDialog", i != -1115174036 ? i != 1681948327 ? null : new ysc() : new zsc(), inputSerializedData, i, z);
    }
}
