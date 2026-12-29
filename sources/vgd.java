// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vgd extends ugd {
    public ArrayList<juc> sets;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "messages.stickerSetInstallResultArchive";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sets = Vector.deserialize(inputSerializedData, new u9d((byte) 17), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(904138920);
        Vector.serialize(outputSerializedData, this.sets);
    }
}
