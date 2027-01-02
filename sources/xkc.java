// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xkc extends TLObject {
    public boolean checkbox;
    public boolean checked;
    public int flags;
    public String num;
    public int value;

    public static xkc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject ykcVar;
        switch (i) {
            case -1879910928:
                ykcVar = new ykc();
                break;
            case -1730311882:
                ykcVar = new zkc();
                break;
            case 352522633:
                ykcVar = new alc();
                break;
            case 1577484359:
                ykcVar = new blc();
                break;
            default:
                ykcVar = null;
                break;
        }
        return (xkc) TLObject.TLdeserialize("PageListOrderedItem", ykcVar, inputSerializedData, i, z);
    }
}
