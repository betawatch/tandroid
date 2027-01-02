// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class zld extends TLObject {
    public ArrayList<jlb> chats = new ArrayList<>();

    public static zld a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (zld) TLObject.TLdeserialize("messages.Chats", i != -1663561404 ? i != 1694474197 ? null : new amd() : new bmd(), inputSerializedData, i, z);
    }
}
