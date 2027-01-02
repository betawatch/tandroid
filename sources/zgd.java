// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zgd extends rgd {
    public boolean apple_signin_allowed;
    private int flags;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "auth.sentCodeTypeSetUpEmailRequired";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.apple_signin_allowed = TLObject.hasFlag(readInt32, 1);
        this.google_signin_allowed = TLObject.hasFlag(this.flags, 2);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1521934870);
        int flag = TLObject.setFlag(this.flags, 1, this.apple_signin_allowed);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.google_signin_allowed);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
    }
}
