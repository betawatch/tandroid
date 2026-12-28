// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vqc extends TLObject {
    public cic peer;

    public static vqc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject drcVar;
        switch (i) {
            case -1779253276:
                drcVar = new drc();
                break;
            case -1269320843:
                drcVar = new zqc();
                break;
            case -670195363:
                drcVar = new wqc();
                break;
            case -382740222:
                drcVar = new arc();
                break;
            case -110658899:
                drcVar = new xqc();
                break;
            case 621656824:
                drcVar = new crc();
                break;
            case 1617438738:
                drcVar = new yqc();
                break;
            case 2069236235:
                drcVar = new brc();
                break;
            default:
                drcVar = null;
                break;
        }
        return (vqc) TLObject.TLdeserialize("StarsTransactionPeer", drcVar, inputSerializedData, i, z);
    }
}
