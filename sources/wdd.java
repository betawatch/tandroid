// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class wdd extends TLObject {
    public int first_after_posts;
    public int flags;
    public int posts_between;
    public ArrayList<bpc> messages = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();

    public static wdd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wdd) TLObject.TLdeserialize("messages.SponsoredMessages", i != -1700475233 ? i != -2464403 ? i != 406407439 ? null : new ydd() : new zdd() : new xdd(), inputSerializedData, i, z);
    }
}
