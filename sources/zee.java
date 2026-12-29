// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zee extends TLMethod {
    private int flags;
    public boolean force;
    public ArrayList<sbc> id = new ArrayList<>();
    public ArrayList<String> addresses = new ArrayList<>();

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        gmd gmdVar;
        if (-1836156075 != i) {
            gmdVar = null;
        } else {
            gmdVar = new gmd();
            gmdVar.addresses = new ArrayList<>();
            gmdVar.users = new ArrayList<>();
        }
        return (gmd) TLObject.TLdeserialize("wallet.userAddresses", gmdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "wallet.getUserAddresses";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1383456733);
        int flag = TLObject.setFlag(this.flags, 1, this.force);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.id);
        Vector.serializeString(outputSerializedData, this.addresses);
    }
}
