// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wvc extends TLObject {
    public static final /* synthetic */ int a = 0;
    public String id;
    public ArrayList<d8c> prices = new ArrayList<>();
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "shippingOption";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.title = inputSerializedData.readString(z);
        this.prices = Vector.deserialize(inputSerializedData, new ffb((byte) 23), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1239335713);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.title);
        Vector.serialize(outputSerializedData, this.prices);
    }
}
