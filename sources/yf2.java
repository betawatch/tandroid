// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.text.SpannableString;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class yf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yf2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 3;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                or7 f = or7.f(((dg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(31, (TLRPC.ChatFull) obj, 0, bool, bool);
                break;
            case 1:
                pw2 pw2Var = (pw2) obj2;
                pw2Var.E = false;
                SharedPreferences.Editor edit = fg7.s1(pw2Var.currentAccount).Y3.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                pw2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                break;
            case 2:
                sr3 sr3Var = (sr3) obj2;
                TLObject tLObject = (TLObject) obj;
                rr3 rr3Var = sr3Var.P;
                rr3 rr3Var2 = sr3Var.O;
                rr3 rr3Var3 = sr3Var.N;
                rr3 rr3Var4 = sr3Var.M;
                rr3 rr3Var5 = sr3Var.L;
                rr3 rr3Var6 = sr3Var.K;
                sr3Var.F = false;
                sr3Var.getUserConfig().b0 = System.currentTimeMillis();
                sr3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    rr3Var6.d(autodownloadsettings.low);
                    rr3Var6.e = false;
                    rr3Var5.d(autodownloadsettings.medium);
                    rr3Var4.d(autodownloadsettings.high);
                    int i = 0;
                    while (i < 3) {
                        rr3 rr3Var7 = i == 0 ? rr3Var3 : i == 1 ? rr3Var2 : rr3Var;
                        if (rr3Var7.a(rr3Var6)) {
                            rr3Var7.d(autodownloadsettings.low);
                            rr3Var7.e = false;
                        } else if (rr3Var7.a(rr3Var5)) {
                            rr3Var7.d(autodownloadsettings.medium);
                        } else if (rr3Var7.a(rr3Var4)) {
                            rr3Var7.d(autodownloadsettings.high);
                        }
                        i++;
                    }
                    SharedPreferences.Editor edit2 = fg7.s1(sr3Var.currentAccount).Y3.edit();
                    edit2.putString("mobilePreset", rr3Var3.toString());
                    edit2.putString("wifiPreset", rr3Var2.toString());
                    edit2.putString("roamingPreset", rr3Var.toString());
                    edit2.putString("preset0", rr3Var6.toString());
                    edit2.putString("preset1", rr3Var5.toString());
                    edit2.putString("preset2", rr3Var4.toString());
                    edit2.commit();
                    rr3Var6.toString();
                    rr3Var5.toString();
                    rr3Var4.toString();
                    sr3Var.g();
                    break;
                }
                break;
            case 3:
                sr3 sr3Var2 = (sr3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = sr3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((z77) arrayList.get(i2)).F0().dc_id);
                        executeFast.bindLong(2, ((z77) arrayList.get(i2)).F0().id);
                        executeFast.step();
                        try {
                            ud4.H(sr3Var2.currentAccount);
                            ud4.O(((z77) arrayList.get(i2)).k, false, true).delete();
                        } catch (Exception e) {
                            zd4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    break;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 4:
                fg7.s1(((cy4) obj2).currentAccount).Y3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                break;
            case 5:
                fg7 fg7Var = (fg7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                oca sendMessagesHelper = fg7Var.getSendMessagesHelper();
                sendMessagesHelper.getClass();
                if (message.reply_markup != null) {
                    List list = (List) sendMessagesHelper.s.remove(message.dialog_id + "_" + message.id);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            sendMessagesHelper.r.remove((String) it.next());
                        }
                    }
                }
                if (!message.out && message.dialog_id == 777000) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                        TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                        if (tL_messageActionWalletTonConnectRequest.accepted || tL_messageActionWalletTonConnectRequest.declined) {
                            c.D(fg7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            break;
                        }
                    }
                }
                break;
            case 6:
                ue6 D0 = ue6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i3 = ((fg7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = tL_langPackDifference.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, tL_langPackDifference, i3, false, null);
                        break;
                    }
                }
                break;
            case 7:
                ue6.D0().Z0(((fg7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                break;
            case 8:
                fg7 fg7Var2 = (fg7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                fg7Var2.getDownloadController().s(false);
                fg7Var2.a3(true);
                fg7Var2.K(true);
                fg7Var2.D3 = true;
                fg7Var2.Q2 = tL_config.megagroup_size_max;
                fg7Var2.O2 = tL_config.chat_size_max;
                fg7Var2.R2 = tL_config.edit_time_limit;
                fg7Var2.S2 = tL_config.rating_e_decay;
                fg7Var2.W2 = tL_config.stickers_recent_limit;
                fg7Var2.T2 = tL_config.revoke_time_limit;
                fg7Var2.U2 = tL_config.revoke_pm_time_limit;
                fg7Var2.V2 = tL_config.revoke_pm_inbox;
                fg7Var2.E3 = tL_config.fpnv_allowed;
                String str2 = tL_config.me_url_prefix;
                fg7Var2.N2 = str2;
                boolean z = tL_config.force_try_ipv6;
                if (str2.endsWith("/")) {
                    fg7Var2.N2 = et2.m(1, 0, fg7Var2.N2);
                }
                boolean startsWith = fg7Var2.N2.startsWith("https://");
                String str3 = fg7Var2.N2;
                if (startsWith) {
                    fg7Var2.N2 = str3.substring(8);
                } else if (str3.startsWith("http://")) {
                    fg7Var2.N2 = fg7Var2.N2.substring(7);
                }
                fg7Var2.Z2 = tL_config.call_receive_timeout_ms;
                fg7Var2.a3 = tL_config.call_ring_timeout_ms;
                fg7Var2.b3 = tL_config.call_connect_timeout_ms;
                fg7Var2.c3 = tL_config.call_packet_timeout_ms;
                fg7Var2.j3 = tL_config.message_length_max;
                fg7Var2.k3 = tL_config.caption_length_max;
                fg7Var2.m3 = tL_config.preload_featured_stickers;
                String str4 = tL_config.gif_search_username;
                if (str4 != null) {
                    fg7Var2.p3 = str4;
                }
                if (fg7Var2.q3 != null) {
                    fg7Var2.q3 = tL_config.img_search_username;
                }
                fg7Var2.l3 = tL_config.blocked_mode;
                fg7Var2.r3 = tL_config.dc_txt_domain_name;
                fg7Var2.s3 = tL_config.webfile_dc_id;
                String str5 = tL_config.suggested_lang_code;
                if (str5 != null) {
                    String str6 = fg7Var2.t3;
                    Object[] objArr = str6 == null || !str6.equals(str5);
                    fg7Var2.t3 = tL_config.suggested_lang_code;
                    if (objArr != false) {
                        ue6.D0().V0(fg7Var2.currentAccount, true);
                    }
                }
                etb.k1(fg7Var2.currentAccount, false);
                etb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                fg7Var2.i3 = null;
                fg7Var2.f3 = 2;
                fg7Var2.g3 = 0;
                nm9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i4 = 0; i4 < split.length; i4++) {
                    String[] split2 = split[i4].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i4 == 0) {
                                    if (split2.length > 1) {
                                        fg7Var2.f3 = 3;
                                    } else {
                                        fg7Var2.f3 = 1;
                                    }
                                }
                                fg7Var2.g3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i4 == 0 && split2.length > 1) {
                                    fg7Var2.f3 = 4;
                                }
                                fg7Var2.g3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i4 == 0) {
                                    fg7Var2.f3 = 2;
                                }
                                fg7Var2.g3 |= 2;
                            }
                            if (split3.length > 1) {
                                fg7Var2.i3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = fg7Var2.Y3.edit();
                edit3.putBoolean("remoteConfigLoaded", fg7Var2.D3);
                edit3.putInt("maxGroupCount", fg7Var2.O2);
                edit3.putInt("maxMegagroupCount", fg7Var2.Q2);
                edit3.putInt("maxEditTime", fg7Var2.R2);
                edit3.putInt("ratingDecay", fg7Var2.S2);
                edit3.putInt("maxRecentGifsCount", fg7Var2.Y2);
                edit3.putInt("maxRecentStickersCount", fg7Var2.W2);
                edit3.putInt("maxFaveStickersCount", fg7Var2.X2);
                edit3.putInt("callReceiveTimeout", fg7Var2.Z2);
                edit3.putInt("callRingTimeout", fg7Var2.a3);
                edit3.putInt("callConnectTimeout", fg7Var2.b3);
                edit3.putInt("callPacketTimeout", fg7Var2.c3);
                edit3.putString("linkPrefix", fg7Var2.N2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", fg7Var2.d3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", fg7Var2.e3);
                edit3.putInt("maxMessageLength", fg7Var2.j3);
                edit3.putInt("maxCaptionLength", fg7Var2.k3);
                edit3.putBoolean("preloadFeaturedStickers", fg7Var2.m3);
                edit3.putInt("revokeTimeLimit", fg7Var2.T2);
                edit3.putInt("revokeTimePmLimit", fg7Var2.U2);
                edit3.putInt("mapProvider", fg7Var2.f3);
                String str7 = fg7Var2.i3;
                if (str7 != null) {
                    edit3.putString("pk", str7);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", fg7Var2.V2);
                edit3.putBoolean("fpnvAllowed", fg7Var2.E3);
                edit3.putBoolean("blockedCountry", fg7Var2.l3);
                edit3.putString("gifSearchBot", fg7Var2.p3);
                edit3.putString("imageSearchBot", fg7Var2.q3);
                edit3.putString("dcDomainName2", fg7Var2.r3);
                edit3.putInt("webFileDatacenterId", fg7Var2.s3);
                edit3.putString("suggestedLangCode", fg7Var2.t3);
                edit3.putBoolean("forceTryIpV6", z);
                String str8 = tL_config.autologin_token;
                fg7Var2.A3 = str8;
                edit3.putString("autologinToken", str8);
                edit3.commit();
                fg7Var2.getConnectionsManager().setForceTryIpV6(z);
                ue6 D02 = ue6.D0();
                int i5 = fg7Var2.currentAccount;
                int i6 = tL_config.lang_pack_version;
                int i7 = tL_config.base_lang_pack_version;
                re6 re6Var = D02.B;
                if (re6Var != null && (re6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i8 = D02.B.i;
                        if (i8 < i7) {
                            zd4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i8 + ", remote is " + i7 + ")");
                            D02.P = true;
                            re6 re6Var2 = D02.B;
                            D02.f(re6Var2, re6Var2.e, false, i5, new je6(D02, i5, (byte) 0));
                        } else {
                            zd4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i8 + ", remote is " + i7 + ")");
                        }
                    }
                    int i9 = D02.B.h;
                    if (i9 < i6) {
                        zd4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i9 + ", remote is " + i6 + ")");
                        D02.P = true;
                        re6 re6Var3 = D02.B;
                        D02.f(re6Var3, re6Var3.c, false, i5, new je6(D02, i5, (byte) 1));
                    } else {
                        zd4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i9 + ", remote is " + i6 + ")");
                    }
                }
                fg7Var2.getNotificationCenter().k(or7.I2, new Object[0]);
                break;
            case 9:
                fg7 fg7Var3 = (fg7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                fg7Var3.j4(tL_messages_invitedUsers.updates.users, false);
                fg7Var3.c4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    fg7Var3.getNotificationCenter().k(29, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    ij.f(fg7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    break;
                } else {
                    fg7Var3.getNotificationCenter().k(30, new Object[0]);
                    break;
                }
                break;
            case 10:
                vi7 vi7Var = (vi7) obj2;
                z77 z77Var = (z77) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(z77Var.k.getObjectSize());
                    z77Var.k.serializeToStream(nativeByteBuffer);
                    int i10 = z77Var.a == 2 ? 1 : 0;
                    if (z77Var.f) {
                        i10 |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = vi7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, z77.B0(z77Var.k));
                    executeFast2.bindInteger(2, z77Var.e1());
                    executeFast2.bindLong(3, z77Var.k.random_id);
                    executeFast2.bindInteger(4, z77Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = z77Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str9 = z77Var.b;
                    if (str9 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str9);
                    }
                    String str10 = z77Var.c;
                    if (str10 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str10);
                    }
                    executeFast2.bindInteger(9, i10);
                    executeFast2.bindLong(10, z77.b2(vi7Var.currentAccount, z77Var.k, false, false));
                    executeFast2.bindInteger(11, (z77Var.I ? 1 : 0) + (z77Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    break;
                } catch (Exception e3) {
                    vi7Var.p(e3, true);
                    return;
                }
            case 11:
                j2b.v(((oca) obj2).currentAccount, false).e0((ArrayList) obj);
                break;
            case 12:
                x3c x3cVar = (x3c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (ui7 ui7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(ui7Var)).intValue();
                    TLRPC.TL_forumTopic f2 = x3cVar.f(-ui7Var.a, ui7Var.b);
                    if (f2 != null) {
                        f2.read_outbox_max_id = Math.max(f2.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-ui7Var.a));
                        TLRPC.Message message2 = f2.topMessage;
                        if (message2 != null && f2.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    or7.f(x3cVar.currentAccount).k(or7.t5, (Long) it2.next(), Boolean.TRUE);
                }
                break;
            case 13:
                x3c x3cVar2 = (x3c) obj2;
                List list2 = (List) obj;
                fl6 fl6Var = x3cVar2.e;
                HashSet hashSet2 = new HashSet();
                fl6 fl6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    u3c u3cVar = (u3c) list2.get(i11);
                    if (u3cVar.i) {
                        if (fl6Var2 == null) {
                            fl6Var2 = new fl6();
                        }
                        ArrayList arrayList3 = (ArrayList) fl6Var2.f(u3cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            fl6Var2.k(u3cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (ae2.o0(x3cVar2.currentAccount, u3cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = u3cVar.c;
                        } else {
                            tL_forumTopic.id = (int) u3cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f3 = x3cVar2.f(-u3cVar.b, u3cVar.c);
                        if (f3 != null) {
                            if (u3cVar.j) {
                                int i12 = u3cVar.e;
                                if (i12 >= 0) {
                                    f3.unread_count = i12;
                                }
                                int i13 = u3cVar.d;
                                if (i13 >= 0) {
                                    f3.unread_mentions_count = i13;
                                }
                            } else {
                                fl6Var.l(x3c.p(f3.top_message, -u3cVar.b));
                                f3.topMessage = u3cVar.g;
                                f3.groupedMessages = u3cVar.h;
                                int i14 = u3cVar.f;
                                f3.top_message = i14;
                                f3.unread_count = u3cVar.e;
                                f3.unread_mentions_count = u3cVar.d;
                                fl6Var.k(x3c.p(i14, -u3cVar.b), f3);
                            }
                            int i15 = u3cVar.a;
                            if (i15 > 0) {
                                f3.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-u3cVar.b));
                        }
                        if (f3 != null && u3cVar.k) {
                            f3.totalMessagesCount = 0;
                            x3cVar2.k(u3cVar.b, u3cVar.c);
                        }
                    }
                }
                Iterator it3 = hashSet2.iterator();
                while (it3.hasNext()) {
                    x3cVar2.y(((Long) it3.next()).longValue(), true);
                }
                if (fl6Var2 != null) {
                    for (int i16 = 0; i16 < fl6Var2.m(); i16++) {
                        x3cVar2.v(-fl6Var2.j(i16), (ArrayList) fl6Var2.n(i16), null);
                    }
                    break;
                }
                break;
            case 14:
                x3c x3cVar3 = (x3c) obj2;
                e eVar = (e) obj;
                x3cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = ue6.M0(2131748721, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.a0(null, null, 2131748691, Integer.valueOf(fg7.s1(x3cVar3.currentAccount).l4.y1.f()));
                alertDialog$Builder.j(ue6.M0(2131747545, null), null);
                eVar.showDialog(hdVar);
                break;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                ic icVar = ((b1) obj2).n2;
                icVar.b.remove(tL_aiComposeTone);
                icVar.d();
                icVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(icVar.a).sendRequest(savetone, null);
                break;
            case 16:
                f0 f0Var = (f0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    break;
                }
                break;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                break;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((i3a) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.F1 != z2) {
                    ValueAnimator valueAnimator = aVar.H1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f4 = aVar.G1;
                    aVar.F1 = z2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, canScrollVertically ? 0.0f : 1.0f);
                    aVar.H1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, b2));
                    aVar.H1.addListener(new t5(aVar, z2, b4));
                    aVar.H1.setDuration(320L);
                    aVar.H1.setInterpolator(q53.h);
                    aVar.H1.start();
                    break;
                }
                break;
            case 19:
                a aVar2 = (a) obj2;
                boolean canScrollVertically2 = ((RecyclerView) obj).canScrollVertically(-1);
                boolean z3 = !canScrollVertically2;
                if (aVar2.F1 != z3) {
                    ValueAnimator valueAnimator2 = aVar2.H1;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f5 = aVar2.G1;
                    aVar2.F1 = z3;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f5, canScrollVertically2 ? 0.0f : 1.0f);
                    aVar2.H1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, b3));
                    aVar2.H1.addListener(new t5(aVar2, z3, null == true ? 1 : 0));
                    aVar2.H1.setDuration(320L);
                    aVar2.H1.setInterpolator(q53.h);
                    aVar2.H1.start();
                    break;
                }
                break;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.w1;
                actionBarLayout.d0((e) obj, false);
                actionBarLayout.setVisibility(8);
                View view = actionBarLayout.I0;
                if (view != null) {
                    view.setVisibility(8);
                    break;
                }
                break;
            case 21:
                e eVar2 = (e) obj2;
                e eVar3 = (e) obj;
                Drawable drawable2 = ActionBarLayout.w1;
                if (eVar2 != null) {
                    eVar2.onTransitionAnimationEnd(false, false);
                }
                eVar3.onTransitionAnimationEnd(true, false);
                eVar3.onBecomeFullyVisible();
                break;
            case 22:
                bc bcVar = (bc) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    bcVar.Z = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    bcVar.b0 = starrefprogram;
                    if (starrefprogram == null) {
                        bcVar.Z = true;
                        bcVar.b0 = bcVar.E0();
                        bcVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        bcVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = bcVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                bcVar.K0(true);
                break;
            case 23:
                bj8 bj8Var = (bj8) obj;
                if (((boolean[]) obj2)[0]) {
                    bj8Var.run();
                    break;
                }
                break;
            case 24:
                ((gs) obj2).c0((TLRPC.TL_messages_archivedStickers) obj);
                break;
            case 25:
                o oVar = (o) obj2;
                ut utVar = (ut) obj;
                rw rwVar = oVar.L;
                if (rwVar != null) {
                    rwVar.a(true);
                }
                if (oVar.O0 == utVar) {
                    oVar.O0 = null;
                    break;
                }
                break;
            case 26:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                break;
            case 27:
                ((fv) obj2).b((SpannableString) obj);
                break;
            case 28:
                t00.a = (AudioManager) ((Context) obj2).getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                ((rs2) obj).e();
                break;
            default:
                r30 r30Var = (r30) obj2;
                Throwable th = (Throwable) obj;
                r30Var.getClass();
                r30Var.g(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                break;
        }
    }
}
