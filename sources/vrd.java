// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vrd extends TLMethod {
    public boolean auto_code_entry;
    public l1c email_verification;
    private int flags;
    public String phone_code;
    public String phone_code_hash;
    public String phone_number;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return c8d.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.signIn";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1923962543);
        int flag = TLObject.setFlag(this.flags, 4, this.auto_code_entry);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 1, this.phone_code != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 2, this.email_verification != null);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.phone_number);
        outputSerializedData.writeString(this.phone_code_hash);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.phone_code);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            this.email_verification.serializeToStream(outputSerializedData);
        }
    }
}
