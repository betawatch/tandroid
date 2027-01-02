// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xlc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String id;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "paymentSavedCredentialsCard";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-842892769);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.title);
    }
}
