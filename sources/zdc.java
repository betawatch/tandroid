// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zdc extends x9c {
    public d7c key;
    public ArrayList<TLRPC.PrivacyRule> rules;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updatePrivacy";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        d7c d7cVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1777000467:
                d7cVar = d7c.s;
                break;
            case -1534675103:
                d7cVar = d7c.a;
                break;
            case -1137792208:
                d7cVar = d7c.y;
                break;
            case -778378131:
                d7cVar = d7c.n;
                break;
            case -8759525:
                d7cVar = d7c.w;
                break;
            case 110621716:
                d7cVar = d7c.H;
                break;
            case 399722706:
                d7cVar = d7c.f;
                break;
            case 536913176:
                d7cVar = d7c.c;
                break;
            case 749010424:
                d7cVar = d7c.x;
                break;
            case 961092808:
                d7cVar = d7c.r;
                break;
            case 1030105979:
                d7cVar = d7c.h;
                break;
            case 1124062251:
                d7cVar = d7c.b;
                break;
            case 1343122938:
                d7cVar = d7c.d;
                break;
            case 1777096355:
                d7cVar = d7c.e;
                break;
            default:
                d7cVar = null;
                break;
        }
        if (d7cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "PrivacyKey", readInt32, z);
        }
        this.key = d7cVar;
        this.rules = Vector.deserialize(inputSerializedData, new cld((byte) 18), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-298113238);
        this.key.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.rules);
    }
}
