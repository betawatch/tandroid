// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class zrc extends TLObject {
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public int date;
    public TLRPC.Message message;
    public cic peer_id;
    public TLRPC.Reaction reaction;
    public TL_stories.StoryItem story;
    public long user_id;

    public static zrc a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zrc) TLObject.TLdeserialize("StoryView", i != -1870436597 ? i != -1329730875 ? i != -1116418231 ? null : new csc() : new asc() : new bsc(), inputSerializedData, i, z);
    }
}
