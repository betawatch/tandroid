// default package

import android.text.TextUtils;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ylf extends fdc {
    public String b;
    public zlf c;
    public byte d;

    @Override // fdc, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        super.readParams(inputSerializedData, z);
        this.d = inputSerializedData.readByte(z);
        if (inputSerializedData.readBool(z)) {
            this.b = inputSerializedData.readString(z);
        }
        if (TextUtils.isEmpty(this.b)) {
            this.b = null;
        }
    }

    @Override // fdc, org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        super.serializeToStream(outputSerializedData);
        outputSerializedData.writeByte(this.d);
        outputSerializedData.writeBool(!TextUtils.isEmpty(this.b));
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        outputSerializedData.writeString(this.b);
    }
}
