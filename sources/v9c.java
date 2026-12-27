// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v9c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public u9c category;
    public int count;
    public ArrayList<t9c> peers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        u9c u9cVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                u9cVar = u9c.n;
                break;
            case -1419371685:
                u9cVar = u9c.d;
                break;
            case -1122524854:
                u9cVar = u9c.r;
                break;
            case -68239120:
                u9cVar = u9c.h;
                break;
            case -39945236:
                u9cVar = u9c.a;
                break;
            case 104314861:
                u9cVar = u9c.f;
                break;
            case 344356834:
                u9cVar = u9c.c;
                break;
            case 371037736:
                u9cVar = u9c.e;
                break;
            case 511092620:
                u9cVar = u9c.s;
                break;
            case 1814361053:
                u9cVar = u9c.b;
                break;
            default:
                u9cVar = null;
                break;
        }
        if (u9cVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = u9cVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new b1c((byte) 7), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
