// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class vuc extends TLObject {
    public int forwards_count;
    public boolean has_viewers;
    public int reactions_count;
    public int views_count;
    public ArrayList<TLRPC.ReactionCount> reactions = new ArrayList<>();
    public ArrayList<lic> top_reactors = new ArrayList<>();
    public ArrayList<Long> recent_viewers = new ArrayList<>();

    public static vuc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject yucVar;
        switch (i) {
            case -1923523370:
                yucVar = new yuc();
                break;
            case -968094825:
                yucVar = new xuc((byte) 1);
                break;
            case -748199729:
                yucVar = new xuc((byte) 0);
                break;
            case 526971393:
                yucVar = new wuc();
                break;
            default:
                yucVar = null;
                break;
        }
        return (vuc) TLObject.TLdeserialize("StoryViews", yucVar, inputSerializedData, i, z);
    }
}
