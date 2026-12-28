// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vgd extends TLObject {
    public TLRPC.Photo photo;
    public ArrayList<qzc> users;

    public static vgd a(InputSerializedData inputSerializedData, int i, boolean z) {
        vgd vgdVar;
        if (539045032 != i) {
            vgdVar = null;
        } else {
            vgdVar = new vgd();
            vgdVar.users = new ArrayList<>();
        }
        return (vgd) TLObject.TLdeserialize("photos.photo", vgdVar, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "photos.photo";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new wbe((byte) 6), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(539045032);
        this.photo.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
