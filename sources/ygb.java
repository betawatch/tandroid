// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ygb extends xgb {
    public final /* synthetic */ byte a;

    public /* synthetic */ ygb(byte b) {
        this.a = b;
    }

    @Override // xgb, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                this.flags = (inputSerializedData.readInt32(z) & (-10)) | 2;
                this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.period = inputSerializedData.readInt32(z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                    break;
                }
                break;
            default:
                this.flags = inputSerializedData.readInt32(z) & (-12);
                this.geo = dwb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                if (TLObject.hasFlag(this.flags, 4)) {
                    this.reply_markup = rqc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                    break;
                }
                break;
        }
    }
}
