// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class wrb extends TLObject {
    public long bot_id;
    public int flags;
    public boolean has_settings;
    public boolean inactive;
    public boolean request_write_access;
    public String short_name;
    public boolean show_in_attach_menu;
    public boolean show_in_side_menu;
    public boolean side_menu_disclaimer_needed;
    public ArrayList<gsb> peer_types = new ArrayList<>();
    public ArrayList<yrb> icons = new ArrayList<>();

    public static wrb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wrb) TLObject.TLdeserialize("AttachMenuBot", i != -928371502 ? i != -653423106 ? i != -381896846 ? null : new bsb() : new asb() : new TLRPC.TL_attachMenuBot_layer162(), inputSerializedData, i, z);
    }
}
