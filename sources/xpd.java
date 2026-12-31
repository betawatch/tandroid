// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xpd extends TLObject {
    public ArrayList<clb> open_urls;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "payments.bankCardData";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.title = inputSerializedData.readString(z);
        this.open_urls = Vector.deserialize(inputSerializedData, new ppd((byte) 2), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1042605427);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.open_urls);
    }
}
