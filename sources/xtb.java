// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xtb extends TLObject {
    public static xtb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject bubVar;
        switch (i) {
            case -1835310691:
                bubVar = new bub((byte) 1);
                break;
            case -402717046:
                bubVar = new ytb();
                break;
            case -97474361:
                bubVar = new bub((byte) 0);
                break;
            case 118758847:
                bubVar = new cub();
                break;
            case 769727150:
                bubVar = new aub();
                break;
            case 1904500795:
                bubVar = new ztb();
                break;
            default:
                bubVar = null;
                break;
        }
        return (xtb) TLObject.TLdeserialize("EmojiStatus", bubVar, inputSerializedData, i, z);
    }
}
