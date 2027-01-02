// default package

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class w8d extends TLObject {
    public long access_hash;
    public boolean apply_min_photo;
    public boolean bot;
    public int bot_active_users;
    public boolean bot_attach_menu;
    public boolean bot_business;
    public boolean bot_can_edit;
    public boolean bot_can_manage_bots;
    public boolean bot_chat_history;
    public boolean bot_forum_can_manage_topics;
    public boolean bot_forum_sidebar;
    public boolean bot_forum_view;
    public boolean bot_guard;
    public boolean bot_has_main_app;
    public int bot_info_version;
    public boolean bot_inline_geo;
    public String bot_inline_placeholder;
    public boolean bot_menu_webview;
    public boolean bot_nochats;
    public long bot_verification_icon;
    public boolean close_friend;
    public amc color;
    public boolean contact;
    public boolean contact_require_premium;
    public boolean deleted;
    public xtb emoji_status;
    public boolean fake;
    public String first_name;
    public int flags;
    public int flags2;
    public long fromMessageDialogId;
    public int fromMessageId;
    public long id;
    public String last_name;
    public long linked_community_id;
    public boolean min;
    public boolean mutual_contact;
    public String phone;
    public u9d photo;
    public boolean premium;
    public amc profile_color;
    public boolean scam;
    public boolean self;
    public long send_paid_messages_stars;
    public x9d status;
    public boolean stories_hidden;
    public pqc stories_max_id;
    public boolean stories_unavailable;
    public boolean support;
    public String username;
    public boolean verified;
    public ArrayList<nrc> restriction_reason = new ArrayList<>();
    public ArrayList<wad> usernames = new ArrayList<>();

    public static w8d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject sadVar;
        switch (i) {
            case -2093920310:
                sadVar = new sad();
                break;
            case -1885878744:
                sadVar = new pad();
                break;
            case -1820043071:
                sadVar = new mad();
                break;
            case -1414139616:
                sadVar = new qad();
                break;
            case iad.constructor /* -1313289085 */:
                sadVar = new iad();
                break;
            case TLRPC.TL_userDeleted_old.constructor /* -1298475060 */:
                sadVar = new TLRPC.TL_userDeleted_old();
                break;
            case TLRPC.TL_userContact_old2.constructor /* -894214632 */:
                sadVar = new TLRPC.TL_userContact_old2();
                break;
            case -787638374:
                sadVar = new lad((byte) 2);
                break;
            case -742634630:
                sadVar = new jad();
                break;
            case TLRPC.TL_userDeleted_old2.constructor /* -704549510 */:
                sadVar = new TLRPC.TL_userDeleted_old2();
                break;
            case TLRPC.TL_userRequest_old2.constructor /* -640891665 */:
                sadVar = new TLRPC.TL_userRequest_old2();
                break;
            case TLRPC.TL_user_layer166.constructor /* -346018011 */:
                sadVar = new TLRPC.TL_user_layer166();
                break;
            case TLRPC.TL_userContact_old.constructor /* -218397927 */:
                sadVar = new TLRPC.TL_userContact_old();
                break;
            case 34280482:
                sadVar = new uad();
                break;
            case TLRPC.TL_userForeign_old2.constructor /* 123533224 */:
                sadVar = new TLRPC.TL_userForeign_old2();
                break;
            case TLRPC.TL_userSelf_old3.constructor /* 476112392 */:
                sadVar = new TLRPC.TL_userSelf_old3();
                break;
            case 537022650:
                sadVar = new kad();
                break;
            case 559694904:
                sadVar = new rad();
                break;
            case 585404530:
                sadVar = new lad((byte) 1);
                break;
            case TLRPC.TL_userRequest_old.constructor /* 585682608 */:
                sadVar = new TLRPC.TL_userRequest_old();
                break;
            case 773059779:
                sadVar = new lad((byte) 0);
                break;
            case 829899656:
                sadVar = new vad();
                break;
            case 1073147056:
                sadVar = new nad();
                break;
            case 1262928766:
                sadVar = new tad();
                break;
            case TLRPC.TL_userForeign_old.constructor /* 1377093789 */:
                sadVar = new TLRPC.TL_userForeign_old();
                break;
            case 1570352622:
                sadVar = new oad();
                break;
            case TLRPC.TL_userSelf_old2.constructor /* 1879553105 */:
                sadVar = new TLRPC.TL_userSelf_old2();
                break;
            case TLRPC.TL_userSelf_old.constructor /* 1912944108 */:
                sadVar = new TLRPC.TL_userSelf_old();
                break;
            default:
                sadVar = null;
                break;
        }
        return (w8d) TLObject.TLdeserialize("User", sadVar, inputSerializedData, i, z);
    }
}
