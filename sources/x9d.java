// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class x9d extends TLObject {
    public boolean by_me;
    public int expires;

    public static x9d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject gadVar;
        switch (i) {
            case -496024847:
                gadVar = new gad();
                break;
            case -306628279:
                gadVar = new ead();
                break;
            case 9203775:
                gadVar = new dad();
                break;
            case 129960444:
                gadVar = new cad();
                break;
            case 164646985:
                gadVar = new y9d();
                break;
            case 1410997530:
                gadVar = new bad();
                break;
            case 1703516023:
                gadVar = new z9d();
                break;
            case 2011940674:
                gadVar = new aad();
                break;
            case 2065268168:
                gadVar = new fad();
                break;
            default:
                gadVar = null;
                break;
        }
        return (x9d) TLObject.TLdeserialize("UserStatus", gadVar, inputSerializedData, i, z);
    }
}
