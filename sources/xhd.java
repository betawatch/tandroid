// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class xhd extends TLObject {
    public int count;
    public int flags;
    public int forwards_count;
    public int reactions_count;
    public int views_count;
    public ArrayList<zrc> views = new ArrayList<>();
    public ArrayList<tub> chats = new ArrayList<>();
    public ArrayList<qzc> users = new ArrayList<>();
    public String next_offset = "";

    public static xhd TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (xhd) TLObject.TLdeserialize("stories.StoryViewsList", i != 1189722604 ? i != 1507299269 ? null : new yhd() : new TL_stories.TL_storyViewsList_layer167(), inputSerializedData, i, z);
    }
}
