// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class wje extends TLMethod {
    public byte[] block;
    public j0c call;
    private int flags;
    public ArrayList<Long> ids = new ArrayList<>();
    public boolean kick;
    public boolean only_left;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return k8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "phone.deleteConferenceCallParticipants";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1935276763);
        int flag = TLObject.setFlag(this.flags, 1, this.only_left);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.kick);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeLong(outputSerializedData, this.ids);
        outputSerializedData.writeByteArray(this.block);
    }
}
