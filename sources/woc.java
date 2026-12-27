// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class woc extends TLObject {
    public int date;
    public TLRPC.TL_updates_state intermediate_state;
    public int pts;
    public int seq;
    public TLRPC.TL_updates_state state;
    public ArrayList<TLRPC.ForumTopic> topics;
    public ArrayList<TLRPC.Message> new_messages = new ArrayList<>();
    public ArrayList<TLRPC.EncryptedMessage> new_encrypted_messages = new ArrayList<>();
    public ArrayList<p8c> other_updates = new ArrayList<>();
    public ArrayList<TLRPC.Chat> chats = new ArrayList<>();
    public ArrayList<TLRPC.User> users = new ArrayList<>();
}
