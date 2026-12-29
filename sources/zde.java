// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zde extends TLMethod {
    public ArrayList<Integer> add_stories;
    public int album_id;
    public ArrayList<Integer> delete_stories;
    private int flags;
    public ArrayList<Integer> order;
    public g8c peer;
    public String title;

    @Override // org.telegram.tgnet.TLMethod
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return puc.a(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLMethod, org.telegram.tgnet.TLObject
    public final String getName() {
        return "stories.updateAlbum";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1582455222);
        int flag = TLObject.setFlag(this.flags, 1, this.title != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.delete_stories != null);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.add_stories != null);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.order != null);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.album_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serializeInt(outputSerializedData, this.delete_stories);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            Vector.serializeInt(outputSerializedData, this.add_stories);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            Vector.serializeInt(outputSerializedData, this.order);
        }
    }
}
