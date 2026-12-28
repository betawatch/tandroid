// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class vub extends TLObject {
    public String about;
    public int admins_count;
    public boolean antispam;
    public int available_min_id;
    public int banned_count;
    public boolean blocked;
    public int boosts_applied;
    public int boosts_unrestrict;
    public orb bot_verification;
    public h4c call;
    public boolean can_delete_channel;
    public boolean can_set_location;
    public boolean can_set_stickers;
    public boolean can_set_username;
    public boolean can_view_participants;
    public boolean can_view_revenue;
    public boolean can_view_stars_revenue;
    public boolean can_view_stats;
    public TLRPC.Photo chat_photo;
    public cic default_send_as;
    public TLRPC.StickerSet emojiset;
    public xzb exported_invite;
    public int flags;
    public int flags2;
    public int folder_id;
    public cic groupcall_default_join_as;
    public long guard_bot_id;
    public boolean has_scheduled;
    public boolean has_welcome_messages;
    public boolean hidden_prehistory;
    public long id;
    public long inviterId;
    public int invitesCount;
    public int kicked_count;
    public long linked_chat_id;
    public iub location;
    public xkc main_tab;
    public long migrated_from_chat_id;
    public int migrated_from_max_id;
    public hic notify_settings;
    public int online_count;
    public boolean paid_media_allowed;
    public boolean paid_messages_available;
    public boolean paid_reactions_available;
    public lwb participants;
    public int participants_count;
    public boolean participants_hidden;
    public int pinned_msg_id;
    public int pts;
    public int reactions_limit;
    public int read_inbox_max_id;
    public int read_outbox_max_id;
    public int requests_pending;
    public boolean restricted_sponsored;
    public long send_paid_messages_stars;
    public poc share_theme;
    public int slowmode_next_send_date;
    public int slowmode_seconds;
    public boolean stargifts_available;
    public int stargifts_count;
    public int stats_dc;
    public TLRPC.StickerSet stickerset;
    public nic stories;
    public boolean stories_pinned_available;
    public String theme_emoticon;
    public boolean translations_disabled;
    public int ttl_period;
    public int unread_count;
    public boolean view_forum_as_messages;
    public s1d wallpaper;
    public ArrayList<oqb> bot_info = new ArrayList<>();
    public ArrayList<Long> recent_requesters = new ArrayList<>();
    public qwb available_reactions = new swb();
    public ArrayList<String> pending_suggestions = new ArrayList<>();
    public ArrayList<mxb> linked_peers = new ArrayList<>();

    public static vub TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject vvbVar;
        switch (i) {
            case -1977734781:
                vvbVar = new vvb();
                break;
            case TLRPC.TL_channelFull_layer70.constructor /* -1781833897 */:
                vvbVar = new TLRPC.TL_channelFull_layer70();
                break;
            case TLRPC.TL_channelFull_layer52.constructor /* -1749097118 */:
                vvbVar = new TLRPC.TL_channelFull_layer52();
                break;
            case TLRPC.TL_channelFull_layer101.constructor /* -1736252138 */:
                vvbVar = new TLRPC.TL_channelFull_layer101();
                break;
            case TLRPC.TL_channelFull_layer48.constructor /* -1640751649 */:
                vvbVar = new TLRPC.TL_channelFull_layer48();
                break;
            case -1611417512:
                vvbVar = new lvb();
                break;
            case -1605464774:
                vvbVar = new pvb();
                break;
            case -1146407795:
                vvbVar = new kvb();
                break;
            case TLRPC.TL_channelFull_layer67.constructor /* -1009430225 */:
                vvbVar = new TLRPC.TL_channelFull_layer67();
                break;
            case wub.constructor /* -993731264 */:
                vvbVar = new wub();
                break;
            case -908914376:
                vvbVar = new zvb();
                break;
            case TLRPC.TL_channelFull_layer89.constructor /* -877254512 */:
                vvbVar = new TLRPC.TL_channelFull_layer89();
                break;
            case -877157113:
                vvbVar = new cwb();
                break;
            case TLRPC.TL_chatFull_layer144.constructor /* -779165146 */:
                vvbVar = new TLRPC.TL_chatFull_layer144();
                break;
            case -529258018:
                vvbVar = new nvb();
                break;
            case TLRPC.TL_channelFull_layer139.constructor /* -516145888 */:
                vvbVar = new TLRPC.TL_channelFull_layer139();
                break;
            case -455036259:
                vvbVar = new ovb();
                break;
            case -374179305:
                vvbVar = new dvb();
                break;
            case TLRPC.TL_channelFull_layer144.constructor /* -362240487 */:
                vvbVar = new TLRPC.TL_channelFull_layer144();
                break;
            case TLRPC.TL_chatFull_layer92.constructor /* -304961647 */:
                vvbVar = new TLRPC.TL_chatFull_layer92();
                break;
            case -281384243:
                vvbVar = new yub();
                break;
            case -261341160:
                vvbVar = new uvb();
                break;
            case -253335766:
                vvbVar = new xub();
                break;
            case -231385849:
                vvbVar = new gvb();
                break;
            case -213431562:
                vvbVar = new tvb();
                break;
            case TLRPC.TL_channelFull_old.constructor /* -88925533 */:
                vvbVar = new TLRPC.TL_channelFull_old();
                break;
            case TLRPC.TL_channelFull_layer99.constructor /* 56920439 */:
                vvbVar = new TLRPC.TL_channelFull_layer99();
                break;
            case 231260545:
                vvbVar = new svb();
                break;
            case 254528367:
                vvbVar = new ivb();
                break;
            case TLRPC.TL_channelFull_layer103.constructor /* 277964371 */:
                vvbVar = new TLRPC.TL_channelFull_layer103();
                break;
            case TLRPC.TL_channelFull_layer71.constructor /* 401891279 */:
                vvbVar = new TLRPC.TL_channelFull_layer71();
                break;
            case 461151667:
                vvbVar = new rvb();
                break;
            case TLRPC.TL_channelFull_layer98.constructor /* 478652186 */:
                vvbVar = new TLRPC.TL_channelFull_layer98();
                break;
            case 581055962:
                vvbVar = new awb();
                break;
            case 625524791:
                vvbVar = new avb();
                break;
            case qvb.constructor /* 640893467 */:
                vvbVar = new qvb();
                break;
            case TLRPC.TL_channelFull_layer110.constructor /* 763976820 */:
                vvbVar = new TLRPC.TL_channelFull_layer110();
                break;
            case TLRPC.TL_chatFull_layer87.constructor /* 771925524 */:
                vvbVar = new TLRPC.TL_chatFull_layer87();
                break;
            case 793980732:
                vvbVar = new cvb();
                break;
            case 1153455271:
                vvbVar = new jvb();
                break;
            case 1185349556:
                vvbVar = new yvb();
                break;
            case 1235264985:
                vvbVar = new wvb();
                break;
            case 1304281241:
                vvbVar = new xvb();
                break;
            case 1389789291:
                vvbVar = new mvb();
                break;
            case 1418477459:
                vvbVar = new bvb();
                break;
            case 1449537070:
                vvbVar = new fvb();
                break;
            case 1506802019:
                vvbVar = new evb();
                break;
            case TLRPC.TL_channelFull_layer176.constructor /* 1745581884 */:
                vvbVar = new TLRPC.TL_channelFull_layer176();
                break;
            case 1885799163:
                vvbVar = new bwb();
                break;
            case 1915758525:
                vvbVar = new hvb();
                break;
            case TLRPC.TL_channelFull_layer72.constructor /* 1991201921 */:
                vvbVar = new TLRPC.TL_channelFull_layer72();
                break;
            case 2055070967:
                vvbVar = new zub();
                break;
            default:
                vvbVar = null;
                break;
        }
        return (vub) TLObject.TLdeserialize("ChatFull", vvbVar, inputSerializedData, i, z);
    }
}
