// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class y8d extends x8d {
    public static final int constructor = 315061421;

    @Override // org.telegram.tgnet.TLObject
    public String getName() {
        return "userFull";
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.blocked = TLObject.hasFlag(readInt32, 1);
        this.phone_calls_available = TLObject.hasFlag(this.flags, 16);
        this.phone_calls_private = TLObject.hasFlag(this.flags, 32);
        this.can_pin_message = TLObject.hasFlag(this.flags, 128);
        this.has_scheduled = TLObject.hasFlag(this.flags, TLObject.FLAG_12);
        this.video_calls_available = TLObject.hasFlag(this.flags, TLObject.FLAG_13);
        this.voice_messages_forbidden = TLObject.hasFlag(this.flags, TLObject.FLAG_20);
        this.translations_disabled = TLObject.hasFlag(this.flags, TLObject.FLAG_23);
        this.stories_pinned_available = TLObject.hasFlag(this.flags, 67108864);
        this.blocked_my_stories_from = TLObject.hasFlag(this.flags, TLObject.FLAG_27);
        this.wallpaper_overridden = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.contact_require_premium = TLObject.hasFlag(this.flags, TLObject.FLAG_29);
        this.read_dates_private = TLObject.hasFlag(this.flags, TLObject.FLAG_30);
        int readInt322 = inputSerializedData.readInt32(z);
        this.flags2 = readInt322;
        this.sponsored_enabled = TLObject.hasFlag(readInt322, 128);
        this.can_view_revenue = TLObject.hasFlag(this.flags2, 512);
        this.bot_can_manage_emoji_status = TLObject.hasFlag(this.flags2, 1024);
        this.display_gifts_button = TLObject.hasFlag(this.flags2, 65536);
        this.noforwards_my_enabled = TLObject.hasFlag(this.flags2, TLObject.FLAG_23);
        this.noforwards_peer_enabled = TLObject.hasFlag(this.flags2, 16777216);
        this.unofficial_security_risk = TLObject.hasFlag(this.flags2, 67108864);
        this.id = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.about = inputSerializedData.readString(z);
        }
        this.settings = kmc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.personal_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.profile_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.fallback_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.notify_settings = hmc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info = igb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.pinned_msg_id = inputSerializedData.readInt32(z);
        }
        this.common_chats_count = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.folder_id = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            this.ttl_period = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.theme = job.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            this.private_forward_name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.bot_group_admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.bot_broadcast_admin_rights = klb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            this.wallpaper = mbd.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.stories = nmc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.business_work_hours = iib.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 2)) {
            this.business_location = fib.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            this.business_greeting_message = dib.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.business_away_message = vhb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.business_intro = eib.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.birthday = wfb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            this.personal_channel_id = inputSerializedData.readInt64(z);
            this.personal_channel_message = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            this.stargifts_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.starref_program = zxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
            this.bot_verification = phb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_14)) {
            this.send_paid_messages_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.disallowed_stargifts = csb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.stars_rating = gyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.stars_my_pending_rating = gyc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.stars_my_pending_rating_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_20)) {
            this.main_tab = upc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_21)) {
            this.saved_music = dsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_22)) {
            this.note = h1d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, 33554432)) {
            this.bot_manager_id = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_19)) {
            this.wallet_card = tud.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_27)) {
            this.share_theme = nvc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_28)) {
            int readInt323 = inputSerializedData.readInt32(z);
            this.bot_profile_widget = (ohb) TLObject.TLdeserialize("botProfileWidget", 2082111522 != readInt323 ? null : new ohb(), inputSerializedData, readInt323, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        int flag = TLObject.setFlag(this.flags, 1, this.blocked);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.phone_calls_available);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.phone_calls_private);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 128, this.can_pin_message);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, TLObject.FLAG_12, this.has_scheduled);
        this.flags = flag5;
        int flag6 = TLObject.setFlag(flag5, TLObject.FLAG_13, this.video_calls_available);
        this.flags = flag6;
        int flag7 = TLObject.setFlag(flag6, TLObject.FLAG_20, this.voice_messages_forbidden);
        this.flags = flag7;
        int flag8 = TLObject.setFlag(flag7, TLObject.FLAG_23, this.translations_disabled);
        this.flags = flag8;
        int flag9 = TLObject.setFlag(flag8, 67108864, this.stories_pinned_available);
        this.flags = flag9;
        int flag10 = TLObject.setFlag(flag9, TLObject.FLAG_27, this.blocked_my_stories_from);
        this.flags = flag10;
        int flag11 = TLObject.setFlag(flag10, TLObject.FLAG_28, this.wallpaper_overridden);
        this.flags = flag11;
        int flag12 = TLObject.setFlag(flag11, TLObject.FLAG_29, this.contact_require_premium);
        this.flags = flag12;
        int flag13 = TLObject.setFlag(flag12, TLObject.FLAG_30, this.read_dates_private);
        this.flags = flag13;
        int flag14 = TLObject.setFlag(flag13, 2, this.about != null);
        this.flags = flag14;
        int flag15 = TLObject.setFlag(flag14, TLObject.FLAG_21, this.personal_photo != null);
        this.flags = flag15;
        int flag16 = TLObject.setFlag(flag15, 4, this.profile_photo != null);
        this.flags = flag16;
        int flag17 = TLObject.setFlag(flag16, TLObject.FLAG_22, this.fallback_photo != null);
        this.flags = flag17;
        int flag18 = TLObject.setFlag(flag17, 8, this.bot_info != null);
        this.flags = flag18;
        int flag19 = TLObject.setFlag(flag18, 32768, this.theme != null);
        this.flags = flag19;
        int flag20 = TLObject.setFlag(flag19, 65536, this.private_forward_name != null);
        this.flags = flag20;
        int flag21 = TLObject.setFlag(flag20, 131072, this.bot_group_admin_rights != null);
        this.flags = flag21;
        int flag22 = TLObject.setFlag(flag21, 262144, this.bot_broadcast_admin_rights != null);
        this.flags = flag22;
        int flag23 = TLObject.setFlag(flag22, 33554432, this.stories != null);
        this.flags = flag23;
        outputSerializedData.writeInt32(flag23);
        int flag24 = TLObject.setFlag(this.flags2, 128, this.sponsored_enabled);
        this.flags2 = flag24;
        int flag25 = TLObject.setFlag(flag24, 512, this.can_view_revenue);
        this.flags2 = flag25;
        int flag26 = TLObject.setFlag(flag25, 1024, this.bot_can_manage_emoji_status);
        this.flags2 = flag26;
        int flag27 = TLObject.setFlag(flag26, 65536, this.display_gifts_button);
        this.flags2 = flag27;
        int flag28 = TLObject.setFlag(flag27, TLObject.FLAG_23, this.noforwards_my_enabled);
        this.flags2 = flag28;
        int flag29 = TLObject.setFlag(flag28, 16777216, this.noforwards_peer_enabled);
        this.flags2 = flag29;
        int flag30 = TLObject.setFlag(flag29, 67108864, this.unofficial_security_risk);
        this.flags2 = flag30;
        int flag31 = TLObject.setFlag(flag30, 1, this.business_work_hours != null);
        this.flags2 = flag31;
        int flag32 = TLObject.setFlag(flag31, 2, this.business_location != null);
        this.flags2 = flag32;
        int flag33 = TLObject.setFlag(flag32, 4, this.business_greeting_message != null);
        this.flags2 = flag33;
        int flag34 = TLObject.setFlag(flag33, 8, this.business_away_message != null);
        this.flags2 = flag34;
        int flag35 = TLObject.setFlag(flag34, 16, this.business_intro != null);
        this.flags2 = flag35;
        int flag36 = TLObject.setFlag(flag35, 32, this.birthday != null);
        this.flags2 = flag36;
        int flag37 = TLObject.setFlag(flag36, 2048, this.starref_program != null);
        this.flags2 = flag37;
        int flag38 = TLObject.setFlag(flag37, TLObject.FLAG_12, this.bot_verification != null);
        this.flags2 = flag38;
        int flag39 = TLObject.setFlag(flag38, 32768, this.disallowed_stargifts != null);
        this.flags2 = flag39;
        int flag40 = TLObject.setFlag(flag39, 131072, this.stars_rating != null);
        this.flags2 = flag40;
        int flag41 = TLObject.setFlag(flag40, 262144, this.stars_my_pending_rating != null);
        this.flags2 = flag41;
        int flag42 = TLObject.setFlag(flag41, TLObject.FLAG_20, this.main_tab != null);
        this.flags2 = flag42;
        int flag43 = TLObject.setFlag(flag42, TLObject.FLAG_21, this.saved_music != null);
        this.flags2 = flag43;
        int flag44 = TLObject.setFlag(flag43, TLObject.FLAG_22, this.note != null);
        this.flags2 = flag44;
        int flag45 = TLObject.setFlag(flag44, TLObject.FLAG_19, this.wallet_card != null);
        this.flags2 = flag45;
        int flag46 = TLObject.setFlag(flag45, TLObject.FLAG_27, this.share_theme != null);
        this.flags2 = flag46;
        int flag47 = TLObject.setFlag(flag46, TLObject.FLAG_28, this.bot_profile_widget != null);
        this.flags2 = flag47;
        outputSerializedData.writeInt32(flag47);
        outputSerializedData.writeInt64(this.id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.about);
        }
        this.settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_21)) {
            this.personal_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.profile_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_22)) {
            this.fallback_photo.serializeToStream(outputSerializedData);
        }
        this.notify_settings.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.bot_info.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.pinned_msg_id);
        }
        outputSerializedData.writeInt32(this.common_chats_count);
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeInt32(this.folder_id);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_14)) {
            outputSerializedData.writeInt32(this.ttl_period);
        }
        if (TLObject.hasFlag(this.flags, 32768)) {
            this.theme.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 65536)) {
            outputSerializedData.writeString(this.private_forward_name);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.bot_group_admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 262144)) {
            this.bot_broadcast_admin_rights.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16777216)) {
            this.wallpaper.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 33554432)) {
            this.stories.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 1)) {
            this.business_work_hours.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 2)) {
            this.business_location.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 4)) {
            this.business_greeting_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 8)) {
            this.business_away_message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 16)) {
            this.business_intro.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 32)) {
            this.birthday.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 64)) {
            outputSerializedData.writeInt64(this.personal_channel_id);
            outputSerializedData.writeInt32(this.personal_channel_message);
        }
        if (TLObject.hasFlag(this.flags2, 256)) {
            outputSerializedData.writeInt32(this.stargifts_count);
        }
        if (TLObject.hasFlag(this.flags2, 2048)) {
            this.starref_program.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_12)) {
            this.bot_verification.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_14)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars);
        }
        if (TLObject.hasFlag(this.flags2, 32768)) {
            this.disallowed_stargifts.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 131072)) {
            this.stars_rating.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 262144)) {
            this.stars_my_pending_rating.serializeToStream(outputSerializedData);
            outputSerializedData.writeInt32(this.stars_my_pending_rating_date);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_20)) {
            outputSerializedData.writeInt32(this.main_tab.constructor);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_21)) {
            this.saved_music.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_22)) {
            this.note.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, 33554432)) {
            outputSerializedData.writeInt64(this.bot_manager_id);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_19)) {
            this.wallet_card.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_27)) {
            this.share_theme.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags2, TLObject.FLAG_28)) {
            this.bot_profile_widget.serializeToStream(outputSerializedData);
        }
    }
}
