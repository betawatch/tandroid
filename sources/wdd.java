// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wdd extends TLObject {
    private int flags;
    public String privacy_policy_url;
    public ArrayList<utc> required_types = new ArrayList<>();
    public ArrayList<ytc> values = new ArrayList<>();
    public ArrayList<ztc> errors = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "account.authorizationForm";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.required_types = Vector.deserialize(inputSerializedData, new tbc((byte) 18), z);
        this.values = Vector.deserialize(inputSerializedData, new j0d((byte) 12), z);
        this.errors = Vector.deserialize(inputSerializedData, new j0d((byte) 13), z);
        this.users = Vector.deserialize(inputSerializedData, new fce((byte) 20), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.privacy_policy_url = inputSerializedData.readString(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1389486888);
        int flag = TLObject.setFlag(this.flags, 1, this.privacy_policy_url != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.required_types);
        Vector.serialize(outputSerializedData, this.values);
        Vector.serialize(outputSerializedData, this.errors);
        Vector.serialize(outputSerializedData, this.users);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.privacy_policy_url);
        }
    }
}
