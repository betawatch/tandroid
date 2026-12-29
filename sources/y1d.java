// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class y1d extends TLObject {
    public long chat_id;
    public int date;
    public int flags;
    public long from_id;
    public zhc fwd_from;
    public int id;
    public boolean media_unread;
    public boolean mentioned;
    public String message;
    public boolean out;
    public int pts;
    public int pts_count;
    public TLRPC.MessageReplyHeader reply_to;
    public int seq;
    public int seq_start;
    public boolean silent;
    public int ttl_period;
    public rvc update;
    public long user_id;
    public long via_bot_id;
    public ArrayList<rvc> updates = new ArrayList<>();
    public ArrayList<k2d> users = new ArrayList<>();
    public ArrayList<bxb> chats = new ArrayList<>();
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();

    public static y1d a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject c2dVar;
        switch (i) {
            case -1877614335:
                c2dVar = new c2d();
                break;
            case -484987010:
                c2dVar = new f2d();
                break;
            case 826001400:
                c2dVar = new b2d();
                break;
            case 1299050149:
                c2dVar = new a2d();
                break;
            case 1918567619:
                c2dVar = new e2d();
                break;
            case 1957577280:
                c2dVar = new d2d();
                break;
            case 2027216577:
                c2dVar = new z1d();
                break;
            default:
                c2dVar = null;
                break;
        }
        return (y1d) TLObject.TLdeserialize("Updates", c2dVar, inputSerializedData, i, z);
    }
}
