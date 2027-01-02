// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class vzc extends TLObject {
    public dsb cover;
    public ArrayList<dsb> covers = new ArrayList<>();
    public uzc set;

    public static vzc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case 451763941:
                yzc yzcVar = new yzc();
                yzcVar.keywords = new ArrayList<>();
                tLObject = yzcVar;
                break;
            case 872932635:
                tLObject = new zzc();
                break;
            case 1087454222:
                tLObject = new xzc();
                break;
            case 1678812626:
                tLObject = new wzc();
                break;
            case 2008112412:
                tLObject = new a0d();
                break;
            default:
                tLObject = null;
                break;
        }
        return (vzc) TLObject.TLdeserialize("StickerSetCovered", tLObject, inputSerializedData, i, z);
    }
}
