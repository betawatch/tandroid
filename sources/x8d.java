// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class x8d extends TLObject {
    public String about;
    public wfb birthday;
    public boolean blocked;
    public boolean blocked_my_stories_from;
    public klb bot_broadcast_admin_rights;
    public boolean bot_can_manage_emoji_status;
    public klb bot_group_admin_rights;
    public igb bot_info;
    public long bot_manager_id;
    public ohb bot_profile_widget;
    public phb bot_verification;
    public vhb business_away_message;
    public dib business_greeting_message;
    public eib business_intro;
    public fib business_location;
    public iib business_work_hours;
    public boolean can_pin_message;
    public boolean can_view_revenue;
    public int common_chats_count;
    public boolean contact_require_premium;
    public csb disallowed_stargifts;
    public boolean display_gifts_button;
    public TLRPC.Photo fallback_photo;
    public int flags;
    public int flags2;
    public int folder_id;
    public boolean has_scheduled;
    public long id;
    public upc main_tab;
    public boolean noforwards_my_enabled;
    public boolean noforwards_peer_enabled;
    public h1d note;
    public hmc notify_settings;
    public long personal_channel_id;
    public int personal_channel_message;
    public TLRPC.Photo personal_photo;
    public boolean phone_calls_available;
    public boolean phone_calls_private;
    public int pinned_msg_id;
    public String private_forward_name;
    public TLRPC.Photo profile_photo;
    public boolean read_dates_private;
    public dsb saved_music;
    public long send_paid_messages_stars;
    public kmc settings;
    public nvc share_theme;
    public boolean sponsored_enabled;
    public int stargifts_count;
    public zxc starref_program;
    public gyc stars_my_pending_rating;
    public int stars_my_pending_rating_date;
    public gyc stars_rating;
    public nmc stories;
    public boolean stories_pinned_available;
    public job theme;
    public boolean translations_disabled;
    public int ttl_period;
    public boolean unofficial_security_risk;
    public w8d user;
    public boolean video_calls_available;
    public boolean voice_messages_forbidden;
    public tud wallet_card;
    public mbd wallpaper;
    public boolean wallpaper_overridden;

    public static x8d TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject a9dVar;
        switch (i) {
            case -1938625919:
                a9dVar = new a9d();
                break;
            case TLRPC.TL_userFull_layer98.constructor /* -1901811583 */:
                a9dVar = new TLRPC.TL_userFull_layer98();
                break;
            case -1813324973:
                a9dVar = new d9d();
                break;
            case -1751309450:
                a9dVar = new j9d();
                break;
            case -1712881595:
                a9dVar = new m9d();
                break;
            case -1607745218:
                a9dVar = new r9d();
                break;
            case -1190384899:
                a9dVar = new t9d();
                break;
            case -1179571092:
                a9dVar = new f9d();
                break;
            case -994968513:
                a9dVar = new b9d();
                break;
            case -982010451:
                a9dVar = new q9d();
                break;
            case -862357728:
                a9dVar = new h9d();
                break;
            case -818518751:
                a9dVar = new z8d();
                break;
            case -769438048:
                a9dVar = new l9d();
                break;
            case TLRPC.TL_userFull_layer134.constructor /* -694681851 */:
                a9dVar = new TLRPC.TL_userFull_layer134();
                break;
            case TLRPC.TL_userFull_layer123.constructor /* -302941166 */:
                a9dVar = new TLRPC.TL_userFull_layer123();
                break;
            case -120378643:
                a9dVar = new c9d();
                break;
            case 114026053:
                a9dVar = new s9d();
                break;
            case y8d.constructor /* 315061421 */:
                a9dVar = new y8d();
                break;
            case TLRPC.TL_userFull_layer131.constructor /* 328899191 */:
                a9dVar = new TLRPC.TL_userFull_layer131();
                break;
            case 525919081:
                a9dVar = new i9d();
                break;
            case 587153029:
                a9dVar = new g9d();
                break;
            case 702447806:
                a9dVar = new n9d();
                break;
            case 1071128104:
                a9dVar = new p9d();
                break;
            case 1301765052:
                a9dVar = new k9d();
                break;
            case 1340198022:
                a9dVar = new e9d();
                break;
            case TLRPC.TL_userFull_layer101.constructor /* 1951750604 */:
                a9dVar = new TLRPC.TL_userFull_layer101();
                break;
            case 2120470047:
                a9dVar = new o9d();
                break;
            default:
                a9dVar = null;
                break;
        }
        return (x8d) TLObject.TLdeserialize("UserFull", a9dVar, inputSerializedData, i, z);
    }
}
