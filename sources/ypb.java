// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ypb extends TLObject {
    public long exchange_id;
    public long key_fingerprint;
    public ArrayList<Long> random_ids = new ArrayList<>();

    public static ypb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject jqbVar;
        switch (i) {
            case -1967000459:
                jqbVar = new jqb();
                break;
            case -1586283796:
                jqbVar = new kqb();
                break;
            case -1473258141:
                jqbVar = new eqb();
                break;
            case -860719551:
                jqbVar = new lqb();
                break;
            case -586814357:
                jqbVar = new zpb();
                break;
            case -332526693:
                jqbVar = new bqb();
                break;
            case -217806717:
                jqbVar = new fqb();
                break;
            case -204906213:
                jqbVar = new hqb();
                break;
            case 206520510:
                jqbVar = new gqb();
                break;
            case 1360072880:
                jqbVar = new iqb();
                break;
            case 1700872964:
                jqbVar = new cqb();
                break;
            case 1729750108:
                jqbVar = new dqb();
                break;
            case 1877046107:
                jqbVar = new aqb();
                break;
            default:
                jqbVar = null;
                break;
        }
        return (ypb) TLObject.TLdeserialize("DecryptedMessageAction", jqbVar, inputSerializedData, i, z);
    }
}
