// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class xvb extends TLObject {
    public boolean closed;
    public int date;
    public ysb draft;
    public int flags;
    public ylc from_id;
    public ArrayList<n57> groupedMessages;
    public boolean hidden;
    public int icon_color;
    public long icon_emoji_id;
    public int id;
    public boolean isShort;
    public boolean my;
    public boolean nopaid_messages_exception;
    public hmc notify_settings;
    public ylc peer;
    public boolean pinned;
    public int pinnedOrder;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public String searchQuery;
    public String title;
    public a9c topMessage;
    public int top_message;
    public a9c topicStartMessage;
    public int totalMessagesCount;
    public int unread_count;
    public int unread_mentions_count;
    public int unread_poll_votes_count;
    public int unread_reactions_count;

    public static xvb a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject awbVar;
        switch (i) {
            case -838922550:
                awbVar = new awb((byte) 1);
                break;
            case -52766699:
                awbVar = new yvb();
                break;
            case 37687451:
                awbVar = new zvb();
                break;
            case 1903173033:
                awbVar = new awb((byte) 0);
                break;
            default:
                awbVar = null;
                break;
        }
        return (xvb) TLObject.TLdeserialize("ForumTopic", awbVar, inputSerializedData, i, z);
    }
}
