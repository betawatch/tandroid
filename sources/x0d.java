// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class x0d extends TLObject {
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public int date;
    public a9c message;
    public zpc reaction;
    public long user_id;

    public static x0d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject z0dVar;
        switch (i) {
            case -1870436597:
                z0dVar = new z0d();
                break;
            case -1329730875:
                z0dVar = new b1d();
                break;
            case -1116418231:
                z0dVar = new a1d();
                break;
            case 253083585:
                z0dVar = new y0d();
                break;
            default:
                z0dVar = null;
                break;
        }
        return (x0d) TLObject.TLdeserialize("StoryView", z0dVar, inputSerializedData, i, z);
    }
}
