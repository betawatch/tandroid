// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class x0d extends TLObject {
    public int forwards_count;
    public boolean has_viewers;
    public int paid_unlocks_count;
    public int reactions_count;
    public int views_count;
    public ArrayList<rqc> reactions = new ArrayList<>();
    public ArrayList<dhc> top_reactors = new ArrayList<>();
    public ArrayList<Long> recent_viewers = new ArrayList<>();

    public static x0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject a1dVar;
        switch (i) {
            case -1923523370:
                a1dVar = new a1d();
                break;
            case -968094825:
                a1dVar = new z0d((byte) 1);
                break;
            case -748199729:
                a1dVar = new z0d((byte) 0);
                break;
            case 1348157045:
                a1dVar = new y0d();
                break;
            default:
                a1dVar = null;
                break;
        }
        return (x0d) TLObject.TLdeserialize("StoryViews", a1dVar, inputSerializedData, i, z);
    }
}
