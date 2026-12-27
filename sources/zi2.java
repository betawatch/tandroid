// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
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
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class zi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zi2(Object obj, Object obj2, byte b) {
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
                q28 f = q28.f(((ej2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(33, (TLRPC.ChatFull) obj, 0, bool, bool);
                break;
            case 1:
                a03 a03Var = (a03) obj2;
                a03Var.H = false;
                SharedPreferences.Editor edit = wp7.w1(a03Var.currentAccount).d4.edit();
                String str = ((wic) obj).message;
                a03Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                break;
            case 2:
                bx3 bx3Var = (bx3) obj2;
                TLObject tLObject = (TLObject) obj;
                ax3 ax3Var = bx3Var.S;
                ax3 ax3Var2 = bx3Var.R;
                ax3 ax3Var3 = bx3Var.Q;
                ax3 ax3Var4 = bx3Var.P;
                ax3 ax3Var5 = bx3Var.O;
                ax3 ax3Var6 = bx3Var.N;
                bx3Var.I = false;
                bx3Var.getUserConfig().e0 = System.currentTimeMillis();
                bx3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    mfc mfcVar = (mfc) tLObject;
                    ax3Var6.d(mfcVar.low);
                    ax3Var6.e = false;
                    ax3Var5.d(mfcVar.medium);
                    ax3Var4.d(mfcVar.high);
                    int i = 0;
                    while (i < 3) {
                        ax3 ax3Var7 = i == 0 ? ax3Var3 : i == 1 ? ax3Var2 : ax3Var;
                        if (ax3Var7.a(ax3Var6)) {
                            ax3Var7.d(mfcVar.low);
                            ax3Var7.e = false;
                        } else if (ax3Var7.a(ax3Var5)) {
                            ax3Var7.d(mfcVar.medium);
                        } else if (ax3Var7.a(ax3Var4)) {
                            ax3Var7.d(mfcVar.high);
                        }
                        i++;
                    }
                    SharedPreferences.Editor edit2 = wp7.w1(bx3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", ax3Var3.toString());
                    edit2.putString("wifiPreset", ax3Var2.toString());
                    edit2.putString("roamingPreset", ax3Var.toString());
                    edit2.putString("preset0", ax3Var6.toString());
                    edit2.putString("preset1", ax3Var5.toString());
                    edit2.putString("preset2", ax3Var4.toString());
                    edit2.commit();
                    ax3Var6.toString();
                    ax3Var5.toString();
                    ax3Var4.toString();
                    bx3Var.g();
                    break;
                }
                break;
            case 3:
                bx3 bx3Var2 = (bx3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = bx3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((hh7) arrayList.get(i2)).I0().dc_id);
                        executeFast.bindLong(2, ((hh7) arrayList.get(i2)).I0().id);
                        executeFast.step();
                        try {
                            gk4.I(bx3Var2.currentAccount);
                            gk4.P(((hh7) arrayList.get(i2)).k, false, true).delete();
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 4:
                wp7.w1(((g55) obj2).currentAccount).f4(((zmc) obj).updates, false);
                break;
            case 5:
                wp7 wp7Var = (wp7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                xoa sendMessagesHelper = wp7Var.getSendMessagesHelper();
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
                            c.F(wp7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            break;
                        }
                    }
                }
                break;
            case 6:
                oo6 D0 = oo6.D0();
                o4c o4cVar = ((fbc) obj).difference;
                int i3 = ((wp7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = o4cVar.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, o4cVar, i3, false, null);
                        break;
                    }
                }
                break;
            case 7:
                oo6.D0().Z0(((wp7) obj2).currentAccount, ((gbc) obj).lang_code, false, null);
                break;
            case 8:
                wp7 wp7Var2 = (wp7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                wp7Var2.getDownloadController().s(false);
                wp7Var2.e3(true);
                wp7Var2.K(true);
                wp7Var2.I3 = true;
                wp7Var2.V2 = tL_config.megagroup_size_max;
                wp7Var2.T2 = tL_config.chat_size_max;
                wp7Var2.W2 = tL_config.edit_time_limit;
                wp7Var2.X2 = tL_config.rating_e_decay;
                wp7Var2.b3 = tL_config.stickers_recent_limit;
                wp7Var2.Y2 = tL_config.revoke_time_limit;
                wp7Var2.Z2 = tL_config.revoke_pm_time_limit;
                wp7Var2.a3 = tL_config.revoke_pm_inbox;
                wp7Var2.J3 = tL_config.fpnv_allowed;
                String str2 = tL_config.me_url_prefix;
                wp7Var2.S2 = str2;
                boolean z = tL_config.force_try_ipv6;
                if (str2.endsWith("/")) {
                    wp7Var2.S2 = rw2.n(1, 0, wp7Var2.S2);
                }
                boolean startsWith = wp7Var2.S2.startsWith("https://");
                String str3 = wp7Var2.S2;
                if (startsWith) {
                    wp7Var2.S2 = str3.substring(8);
                } else if (str3.startsWith("http://")) {
                    wp7Var2.S2 = wp7Var2.S2.substring(7);
                }
                wp7Var2.e3 = tL_config.call_receive_timeout_ms;
                wp7Var2.f3 = tL_config.call_ring_timeout_ms;
                wp7Var2.g3 = tL_config.call_connect_timeout_ms;
                wp7Var2.h3 = tL_config.call_packet_timeout_ms;
                wp7Var2.o3 = tL_config.message_length_max;
                wp7Var2.p3 = tL_config.caption_length_max;
                wp7Var2.r3 = tL_config.preload_featured_stickers;
                String str4 = tL_config.gif_search_username;
                if (str4 != null) {
                    wp7Var2.u3 = str4;
                }
                if (wp7Var2.v3 != null) {
                    wp7Var2.v3 = tL_config.img_search_username;
                }
                wp7Var2.q3 = tL_config.blocked_mode;
                wp7Var2.w3 = tL_config.dc_txt_domain_name;
                wp7Var2.x3 = tL_config.webfile_dc_id;
                String str5 = tL_config.suggested_lang_code;
                if (str5 != null) {
                    String str6 = wp7Var2.y3;
                    Object[] objArr = str6 == null || !str6.equals(str5);
                    wp7Var2.y3 = tL_config.suggested_lang_code;
                    if (objArr != false) {
                        oo6.D0().V0(wp7Var2.currentAccount, true);
                    }
                }
                fqd.l1(wp7Var2.currentAccount, false);
                fqd.C(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                wp7Var2.n3 = null;
                wp7Var2.k3 = 2;
                wp7Var2.l3 = 0;
                dd9.r(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i4 = 0; i4 < split.length; i4++) {
                    String[] split2 = split[i4].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i4 == 0) {
                                    if (split2.length > 1) {
                                        wp7Var2.k3 = 3;
                                    } else {
                                        wp7Var2.k3 = 1;
                                    }
                                }
                                wp7Var2.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i4 == 0 && split2.length > 1) {
                                    wp7Var2.k3 = 4;
                                }
                                wp7Var2.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i4 == 0) {
                                    wp7Var2.k3 = 2;
                                }
                                wp7Var2.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                wp7Var2.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = wp7Var2.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", wp7Var2.I3);
                edit3.putInt("maxGroupCount", wp7Var2.T2);
                edit3.putInt("maxMegagroupCount", wp7Var2.V2);
                edit3.putInt("maxEditTime", wp7Var2.W2);
                edit3.putInt("ratingDecay", wp7Var2.X2);
                edit3.putInt("maxRecentGifsCount", wp7Var2.d3);
                edit3.putInt("maxRecentStickersCount", wp7Var2.b3);
                edit3.putInt("maxFaveStickersCount", wp7Var2.c3);
                edit3.putInt("callReceiveTimeout", wp7Var2.e3);
                edit3.putInt("callRingTimeout", wp7Var2.f3);
                edit3.putInt("callConnectTimeout", wp7Var2.g3);
                edit3.putInt("callPacketTimeout", wp7Var2.h3);
                edit3.putString("linkPrefix", wp7Var2.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", wp7Var2.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", wp7Var2.j3);
                edit3.putInt("maxMessageLength", wp7Var2.o3);
                edit3.putInt("maxCaptionLength", wp7Var2.p3);
                edit3.putBoolean("preloadFeaturedStickers", wp7Var2.r3);
                edit3.putInt("revokeTimeLimit", wp7Var2.Y2);
                edit3.putInt("revokeTimePmLimit", wp7Var2.Z2);
                edit3.putInt("mapProvider", wp7Var2.k3);
                String str7 = wp7Var2.n3;
                if (str7 != null) {
                    edit3.putString("pk", str7);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", wp7Var2.a3);
                edit3.putBoolean("fpnvAllowed", wp7Var2.J3);
                edit3.putBoolean("blockedCountry", wp7Var2.q3);
                edit3.putString("gifSearchBot", wp7Var2.u3);
                edit3.putString("imageSearchBot", wp7Var2.v3);
                edit3.putString("dcDomainName2", wp7Var2.w3);
                edit3.putInt("webFileDatacenterId", wp7Var2.x3);
                edit3.putString("suggestedLangCode", wp7Var2.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str8 = tL_config.autologin_token;
                wp7Var2.F3 = str8;
                edit3.putString("autologinToken", str8);
                edit3.commit();
                wp7Var2.getConnectionsManager().setForceTryIpV6(z);
                oo6 D02 = oo6.D0();
                int i5 = wp7Var2.currentAccount;
                int i6 = tL_config.lang_pack_version;
                int i7 = tL_config.base_lang_pack_version;
                lo6 lo6Var = D02.B;
                if (lo6Var != null && (lo6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i8 = D02.B.i;
                        if (i8 < i7) {
                            lk4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i8 + ", remote is " + i7 + ")");
                            D02.P = true;
                            lo6 lo6Var2 = D02.B;
                            D02.f(lo6Var2, lo6Var2.e, false, i5, new do6(D02, i5, (byte) 0));
                        } else {
                            lk4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i8 + ", remote is " + i7 + ")");
                        }
                    }
                    int i9 = D02.B.h;
                    if (i9 < i6) {
                        lk4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i9 + ", remote is " + i6 + ")");
                        D02.P = true;
                        lo6 lo6Var3 = D02.B;
                        D02.f(lo6Var3, lo6Var3.c, false, i5, new do6(D02, i5, (byte) 1));
                    } else {
                        lk4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i9 + ", remote is " + i6 + ")");
                    }
                }
                wp7Var2.getNotificationCenter().k(q28.K2, new Object[0]);
                break;
            case 9:
                wp7 wp7Var3 = (wp7) obj2;
                clc clcVar = (clc) obj;
                wp7Var3.q4(clcVar.updates.users, false);
                wp7Var3.j4(clcVar.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = clcVar.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    wp7Var3.getNotificationCenter().k(31, Long.valueOf(clcVar.updates.chats.get(0).id));
                    dl.f(wp7Var3.currentAccount, clcVar.updates.chats.get(0), clcVar);
                    break;
                } else {
                    wp7Var3.getNotificationCenter().k(32, new Object[0]);
                    break;
                }
                break;
            case 10:
                ms7 ms7Var = (ms7) obj2;
                hh7 hh7Var = (hh7) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(hh7Var.k.getObjectSize());
                    hh7Var.k.serializeToStream(nativeByteBuffer);
                    int i10 = hh7Var.a == 2 ? 1 : 0;
                    if (hh7Var.f) {
                        i10 |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = ms7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, hh7.E0(hh7Var.k));
                    executeFast2.bindInteger(2, hh7Var.i1());
                    executeFast2.bindLong(3, hh7Var.k.random_id);
                    executeFast2.bindInteger(4, hh7Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = hh7Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str9 = hh7Var.b;
                    if (str9 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str9);
                    }
                    String str10 = hh7Var.c;
                    if (str10 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str10);
                    }
                    executeFast2.bindInteger(9, i10);
                    executeFast2.bindLong(10, hh7.i2(ms7Var.currentAccount, hh7Var.k, false, false));
                    executeFast2.bindInteger(11, (hh7Var.I ? 1 : 0) + (hh7Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    break;
                } catch (Exception e3) {
                    ms7Var.p(e3, true);
                    return;
                }
            case 11:
                tfb.v(((xoa) obj2).currentAccount, false).e0((ArrayList) obj);
                break;
            case 12:
                h1e h1eVar = (h1e) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (ls7 ls7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(ls7Var)).intValue();
                    TLRPC.TL_forumTopic g = h1eVar.g(-ls7Var.a, ls7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-ls7Var.a));
                        TLRPC.Message message2 = g.topMessage;
                        if (message2 != null && g.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    q28.f(h1eVar.currentAccount).k(q28.z5, (Long) it2.next(), Boolean.TRUE);
                }
                break;
            case 13:
                h1e h1eVar2 = (h1e) obj2;
                List list2 = (List) obj;
                dv6 dv6Var = h1eVar2.e;
                HashSet hashSet2 = new HashSet();
                dv6 dv6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    e1e e1eVar = (e1e) list2.get(i11);
                    if (e1eVar.i) {
                        if (dv6Var2 == null) {
                            dv6Var2 = new dv6();
                        }
                        ArrayList arrayList3 = (ArrayList) dv6Var2.f(e1eVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            dv6Var2.k(e1eVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (xg2.o0(h1eVar2.currentAccount, e1eVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = e1eVar.c;
                        } else {
                            tL_forumTopic.id = (int) e1eVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic g2 = h1eVar2.g(-e1eVar.b, e1eVar.c);
                        if (g2 != null) {
                            if (e1eVar.j) {
                                int i12 = e1eVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = e1eVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                dv6Var.l(h1e.q(g2.top_message, -e1eVar.b));
                                g2.topMessage = e1eVar.g;
                                g2.groupedMessages = e1eVar.h;
                                int i14 = e1eVar.f;
                                g2.top_message = i14;
                                g2.unread_count = e1eVar.e;
                                g2.unread_mentions_count = e1eVar.d;
                                dv6Var.k(h1e.q(i14, -e1eVar.b), g2);
                            }
                            int i15 = e1eVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-e1eVar.b));
                        }
                        if (g2 != null && e1eVar.k) {
                            g2.totalMessagesCount = 0;
                            h1eVar2.l(e1eVar.b, e1eVar.c);
                        }
                    }
                }
                Iterator it3 = hashSet2.iterator();
                while (it3.hasNext()) {
                    h1eVar2.z(((Long) it3.next()).longValue(), true);
                }
                if (dv6Var2 != null) {
                    for (int i16 = 0; i16 < dv6Var2.m(); i16++) {
                        h1eVar2.w(-dv6Var2.j(i16), (ArrayList) dv6Var2.n(i16), null);
                    }
                    break;
                }
                break;
            case 14:
                h1e h1eVar3 = (h1e) obj2;
                e eVar = (e) obj;
                h1eVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = oo6.M0(2131748617, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.a0(null, null, 2131748587, Integer.valueOf(wp7.w1(h1eVar3.currentAccount).r4.F1.f()));
                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                eVar.showDialog(dfVar);
                break;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                vd vdVar = ((a1) obj2).q2;
                vdVar.b.remove(tL_aiComposeTone);
                vdVar.d();
                vdVar.c();
                uuc uucVar = new uuc();
                uucVar.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                uucVar.unsave = true;
                ConnectionsManager.getInstance(vdVar.a).sendRequest(uucVar, null);
                break;
            case 16:
                e0 e0Var = (e0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(tL_aiComposeTone2.author_id));
                    e0Var.dismiss();
                    break;
                }
                break;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                break;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((mfa) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.I1 != z2) {
                    ValueAnimator valueAnimator = aVar.K1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f2 = aVar.J1;
                    aVar.I1 = z2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, canScrollVertically ? 0.0f : 1.0f);
                    aVar.K1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, b2));
                    aVar.K1.addListener(new t5(aVar, z2, b4));
                    aVar.K1.setDuration(320L);
                    aVar.K1.setInterpolator(c93.h);
                    aVar.K1.start();
                    break;
                }
                break;
            case 19:
                a aVar2 = (a) obj2;
                boolean canScrollVertically2 = ((RecyclerView) obj).canScrollVertically(-1);
                boolean z3 = !canScrollVertically2;
                if (aVar2.I1 != z3) {
                    ValueAnimator valueAnimator2 = aVar2.K1;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f3 = aVar2.J1;
                    aVar2.I1 = z3;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f3, canScrollVertically2 ? 0.0f : 1.0f);
                    aVar2.K1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, b3));
                    aVar2.K1.addListener(new t5(aVar2, z3, null == true ? 1 : 0));
                    aVar2.K1.setDuration(320L);
                    aVar2.K1.setInterpolator(c93.h);
                    aVar2.K1.start();
                    break;
                }
                break;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.z1;
                actionBarLayout.d0((e) obj, false);
                actionBarLayout.setVisibility(8);
                View view = actionBarLayout.L0;
                if (view != null) {
                    view.setVisibility(8);
                    break;
                }
                break;
            case 21:
                e eVar2 = (e) obj2;
                e eVar3 = (e) obj;
                Drawable drawable2 = ActionBarLayout.z1;
                if (eVar2 != null) {
                    eVar2.onTransitionAnimationEnd(false, false);
                }
                eVar3.onTransitionAnimationEnd(true, false);
                eVar3.onBecomeFullyVisible();
                break;
            case 22:
                fc fcVar = (fc) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    fcVar.c0 = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    fcVar.e0 = starrefprogram;
                    if (starrefprogram == null) {
                        fcVar.c0 = true;
                        fcVar.e0 = fcVar.M0();
                        fcVar.d0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        fcVar.d0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = fcVar.e0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                fcVar.S0(true);
                break;
            case 23:
                f31.u(((nc) obj2).getContext(), (String) obj);
                break;
            case 24:
                ((View) obj2).postOnAnimation((bf) obj);
                break;
            case 25:
                vo8 vo8Var = (vo8) obj;
                if (((boolean[]) obj2)[0]) {
                    vo8Var.run();
                    break;
                }
                break;
            case 26:
                ((gu) obj2).k0((njc) obj);
                break;
            case 27:
                o oVar = (o) obj2;
                sv svVar = (sv) obj;
                qy qyVar = oVar.O;
                if (qyVar != null) {
                    qyVar.a(true);
                }
                if (oVar.R0 == svVar) {
                    oVar.R0 = null;
                    break;
                }
                break;
            case 28:
                ((o) obj2).W0.d();
                ((AnimatorSet) obj).start();
                break;
            default:
                ((dx) obj2).b((SpannableString) obj);
                break;
        }
    }
}
