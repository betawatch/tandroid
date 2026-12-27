// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class yjc extends TLObject {
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
    public int count;

    public static yjc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (yjc) TLObject.TLdeserialize("messages.Chats", i != -1663561404 ? i != 1694474197 ? null : new zjc() : new akc(), inputSerializedData, i, z);
    }
}
