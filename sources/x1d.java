// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x1d extends TLObject {
    public static final /* synthetic */ int a = 0;
    public w1d category;
    public int count;
    public ArrayList<v1d> peers;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "topPeerCategoryPeers";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        w1d w1dVar;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1472172887:
                w1dVar = w1d.n;
                break;
            case -1419371685:
                w1dVar = w1d.d;
                break;
            case -1122524854:
                w1dVar = w1d.r;
                break;
            case -68239120:
                w1dVar = w1d.h;
                break;
            case -39945236:
                w1dVar = w1d.a;
                break;
            case 104314861:
                w1dVar = w1d.f;
                break;
            case 344356834:
                w1dVar = w1d.c;
                break;
            case 371037736:
                w1dVar = w1d.e;
                break;
            case 511092620:
                w1dVar = w1d.s;
                break;
            case 1814361053:
                w1dVar = w1d.b;
                break;
            default:
                w1dVar = null;
                break;
        }
        if (w1dVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "TopPeerCategory", readInt32, z);
        }
        this.category = w1dVar;
        this.count = inputSerializedData.readInt32(z);
        this.peers = Vector.deserialize(inputSerializedData, new zgc((byte) 20), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-75283823);
        this.category.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.peers);
    }
}
