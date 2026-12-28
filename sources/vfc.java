// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class vfc extends TLObject {
    public long channel_id;
    public boolean comments;
    public int flags;
    public int max_id;
    public int read_max_id;
    public ArrayList<cic> recent_repliers = new ArrayList<>();
    public int replies;
    public int replies_pts;

    public static vfc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (vfc) TLObject.TLdeserialize("MessageReplies", i != -2083123262 ? i != 1093204652 ? null : new xfc() : new wfc(), inputSerializedData, i, z);
    }
}
