// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y7d extends e2d {
    public String first_name;
    public String last_name;
    public long user_id;
    public ArrayList<wad> usernames;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "updateUserName";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.first_name = inputSerializedData.readString(z);
        this.last_name = inputSerializedData.readString(z);
        this.usernames = Vector.deserialize(inputSerializedData, new fce((byte) 16), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1484486364);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeString(this.first_name);
        outputSerializedData.writeString(this.last_name);
        Vector.serialize(outputSerializedData, this.usernames);
    }
}
