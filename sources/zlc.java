// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class zlc extends TLObject {
    public cic peer;
    public boolean pinned;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int top_message;
    public int unread_count;
    public int unread_reactions_count;

    public static zlc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zlc) TLObject.TLdeserialize("SavedDialog", i != -1115174036 ? i != 1681948327 ? null : new amc() : new bmc(), inputSerializedData, i, z);
    }
}
