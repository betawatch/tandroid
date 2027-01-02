// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xfc extends TLObject {
    public long channel_id;
    public boolean comments;
    public int flags;
    public int max_id;
    public int read_max_id;
    public ArrayList<ylc> recent_repliers = new ArrayList<>();
    public int replies;
    public int replies_pts;

    public static xfc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xfc) TLObject.TLdeserialize("MessageReplies", i != -2083123262 ? i != 1093204652 ? null : new zfc() : new yfc(), inputSerializedData, i, z);
    }
}
