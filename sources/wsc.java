// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wsc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public usc category;
    public int count;
    public ArrayList<tsc> peers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        usc uscVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                uscVar = usc.n;
                break;
            case -1419371685:
                uscVar = usc.d;
                break;
            case -1122524854:
                uscVar = usc.r;
                break;
            case -68239120:
                uscVar = usc.h;
                break;
            case -39945236:
                uscVar = usc.a;
                break;
            case 104314861:
                uscVar = usc.f;
                break;
            case 344356834:
                uscVar = usc.c;
                break;
            case 371037736:
                uscVar = usc.e;
                break;
            case 511092620:
                uscVar = usc.s;
                break;
            case 1814361053:
                uscVar = usc.b;
                break;
            default:
                uscVar = null;
                break;
        }
        if (uscVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = uscVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new vsc((byte) 0), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
