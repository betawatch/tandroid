// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class zxb extends TLObject {
    public boolean bots;
    public boolean broadcasts;
    public int color;
    public boolean contacts;
    public boolean exclude_archived;
    public boolean exclude_muted;
    public boolean exclude_read;
    public int flags;
    public boolean groups;
    public boolean has_my_invites;
    public int id;
    public boolean non_contacts;
    public boolean title_noanimate;
    public TLRPC.TL_textWithEntities title = new TLRPC.TL_textWithEntities();
    public ArrayList<p5c> pinned_peers = new ArrayList<>();
    public ArrayList<p5c> include_peers = new ArrayList<>();
    public ArrayList<p5c> exclude_peers = new ArrayList<>();

    public static zxb TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject cybVar;
        switch (i) {
            case cyb.constructor /* -1772913705 */:
                cybVar = new cyb();
                break;
            case TLRPC.TL_dialogFilterChatlist_layer195.constructor /* -1612542300 */:
                cybVar = new TLRPC.TL_dialogFilterChatlist_layer195();
                break;
            case byb.constructor /* -1438177711 */:
                cybVar = new byb();
                break;
            case TLRPC.TL_dialogFilterChatlist_layer175.constructor /* -699792216 */:
                cybVar = new TLRPC.TL_dialogFilterChatlist_layer175();
                break;
            case 909284270:
                cybVar = new dyb();
                break;
            case TLRPC.TL_dialogFilter_layer195.constructor /* 1605718587 */:
                cybVar = new TLRPC.TL_dialogFilter_layer195();
                break;
            case TLRPC.TL_dialogFilter_layer175.constructor /* 1949890536 */:
                cybVar = new TLRPC.TL_dialogFilter_layer175();
                break;
            default:
                cybVar = null;
                break;
        }
        return (zxb) TLObject.TLdeserialize("DialogFilter", cybVar, inputSerializedData, i, z);
    }
}
