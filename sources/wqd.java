// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class wqd extends TLObject {
    public long attributes_hash;
    public int count;
    public int flags;
    public String next_offset;
    public int unlisted_count;
    public ArrayList<cwc> gifts = new ArrayList<>();
    public ArrayList<ewc> attributes = new ArrayList<>();
    public ArrayList<jlb> chats = new ArrayList<>();
    public ArrayList<fwc> counters = new ArrayList<>();
    public ArrayList<w8d> users = new ArrayList<>();

    public static wqd a(InputSerializedData inputSerializedData, int i, boolean z) {
        return (wqd) TLObject.TLdeserialize("payments.ResaleStarGifts", i != -1803939105 ? i != 1330206437 ? null : new xqd() : new yqd(), inputSerializedData, i, z);
    }
}
