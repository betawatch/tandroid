// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class ypc extends TLObject {
    public static ypc a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -1955338397:
                tLObject = new gqc();
                break;
            case -1198497870:
                tLObject = new fqc();
                break;
            case -463335103:
                tLObject = new kqc();
                break;
            case -320241333:
                tLObject = new eqc();
                break;
            case -156895185:
                tLObject = new hqc();
                break;
            case -135735141:
                tLObject = new cqc();
                break;
            case -125240806:
                tLObject = new jqc();
                break;
            case -123988:
                tLObject = new dqc();
                break;
            case 558242653:
                tLObject = new aqc();
                break;
            case 1103656293:
                iqc iqcVar = new iqc();
                iqcVar.chats = new ArrayList<>();
                tLObject = iqcVar;
                break;
            case 1698855810:
                tLObject = new zpc();
                break;
            case 1796427406:
                bqc bqcVar = new bqc();
                bqcVar.chats = new ArrayList<>();
                tLObject = bqcVar;
                break;
            default:
                tLObject = null;
                break;
        }
        return (ypc) TLObject.TLdeserialize("PrivacyRule", tLObject, inputSerializedData, i, z);
    }
}
