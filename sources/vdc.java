// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vdc extends ibc {
    public ArrayList<rnc> types;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messageActionSecureValuesSent";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.types = Vector.deserializeEnum(inputSerializedData, new dpb((byte) 18), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-648257196);
        Vector.serializeEnum(outputSerializedData, this.types);
    }
}
