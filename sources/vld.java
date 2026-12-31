// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class vld extends TLObject {
    public ArrayList<iqb> chats = new ArrayList<>();
    public int count;

    public static vld a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (vld) TLObject.TLdeserialize("messages.Chats", i != -1663561404 ? i != 1694474197 ? null : new wld() : new xld(), inputSerializedData, i, z);
    }
}
