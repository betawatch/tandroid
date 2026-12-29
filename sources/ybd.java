// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ybd extends xbd {
    public ArrayList<Integer> bg_colors;
    public ArrayList<Integer> palette_colors;
    public ArrayList<Integer> story_colors;

    @Override // org.telegram.tgnet.TLObject
    public final String getName() {
        return "help.peerColorProfileSet";
    }

    @Override // org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.palette_colors = Vector.deserializeInt(inputSerializedData, z);
        this.bg_colors = Vector.deserializeInt(inputSerializedData, z);
        this.story_colors = Vector.deserializeInt(inputSerializedData, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1987928555);
        Vector.serializeInt(outputSerializedData, this.palette_colors);
        Vector.serializeInt(outputSerializedData, this.bg_colors);
        Vector.serializeInt(outputSerializedData, this.story_colors);
    }
}
