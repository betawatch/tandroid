// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x8c extends TLObject {
    public static final /* synthetic */ int a = 0;
    public byte[] option;
    public String text;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "sponsoredMessageReportOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = inputSerializedData.readString(z);
        this.option = inputSerializedData.readByteArray(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1124938064);
        outputSerializedData.writeString(this.text);
        outputSerializedData.writeByteArray(this.option);
    }
}
