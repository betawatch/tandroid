// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class zk7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;

    public /* synthetic */ zk7(pq7 pq7Var, byte b) {
        this.a = b;
        this.b = pq7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 4;
        byte b4 = 2;
        byte b5 = 7;
        byte b6 = 5;
        byte b7 = 12;
        byte b8 = 3;
        final byte b9 = 1;
        final byte b10 = 0;
        final pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.C2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    pq7Var.D2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    pq7Var.D2 = tL_help_termsOfServiceUpdate.expires;
                    cn.g3(new fe7(pq7Var, tL_help_termsOfServiceUpdate, b7));
                } else {
                    pq7Var.D2 = pq7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                pq7Var.c4.edit().putInt("nextTosCheckTime", pq7Var.D2).commit();
                break;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq7Var.b4(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    TLRPC.User a2 = pq7Var.a2(Long.valueOf(pq7Var.getUserConfig().e()));
                    if (a2 == null) {
                        a2 = pq7Var.getUserConfig().f();
                        pq7Var.n4(a2, true, false);
                    } else {
                        pq7Var.getUserConfig().v(a2);
                    }
                    if (a2 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize y = ok4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = ok4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        a2.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        pq7Var.V0(a2.id).f();
                        pq7Var.V0(a2.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(a2);
                        pq7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                        cn.g3(new cm7(pq7Var, (byte) 18));
                        break;
                    }
                }
                break;
            case 3:
                pq7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i));
                        }
                    }
                    pq7Var.getMessagesController().o4(arrayList4, false);
                    break;
                }
                break;
            case 4:
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    cn.g3(new bl7(pq7Var, tLObject, b6));
                    break;
                }
                break;
            case 6:
                cn.g3(new bl7(pq7Var, tLObject, b3));
                break;
            case 7:
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 8:
                if (tL_error == null) {
                    pq7Var.H2 = System.currentTimeMillis();
                    pq7Var.K2 = false;
                    pq7Var.J2 = (byte) 0;
                } else {
                    long j = pq7Var.H2;
                    if (j != 0) {
                        pq7Var.H2 = j + 5000;
                    }
                }
                pq7Var.I2 = 0;
                break;
            case 9:
                if (tL_error == null) {
                    pq7Var.K2 = true;
                } else {
                    long j2 = pq7Var.H2;
                    if (j2 != 0) {
                        pq7Var.H2 = j2 + 5000;
                    }
                }
                pq7Var.I2 = 0;
                break;
            case 10:
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new co7(pq7Var, (byte) 8));
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new co7(pq7Var, b6));
                    break;
                }
                break;
            case 12:
                cn.g3(new bl7(pq7Var, tLObject, b9));
                break;
            case 13:
                cn.g3(new bl7(pq7Var, tLObject, b2));
                break;
            case 14:
                pq7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq7Var.b4(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    break;
                }
                break;
            case 15:
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new co7(pq7Var, b5));
                    break;
                }
                break;
            case 16:
                cn.g3(new bl7(pq7Var, tLObject, b10));
                break;
            case 17:
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b10 < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(b10));
                        b10++;
                    }
                    et7 messagesStorage = pq7Var.getMessagesStorage();
                    messagesStorage.a.b(new vn7(messagesStorage, arrayList5, new cm7(pq7Var, b8), b7));
                    break;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = pq7Var.s4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = pq7Var.d4.edit();
                        pq7Var.s4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        cn.g3(new cm7(pq7Var, b3));
                    }
                    et7 messagesStorage2 = pq7Var.getMessagesStorage();
                    messagesStorage2.a.b(new vn7(messagesStorage2, tL_messages_dialogFilters.filters, new cm7(pq7Var, b6), b7));
                    break;
                } else {
                    cn.g3(new cm7(pq7Var, b2));
                    break;
                }
            case 18:
                pq7Var.getClass();
                if (tL_error == null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 19:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    cn.g3(new Runnable() { // from class: fm7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b11 = b10;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            pq7 pq7Var2 = pq7Var;
                            switch (b11) {
                                case 0:
                                    pq7Var2.Z4 = false;
                                    pq7Var2.K3 = gq7.c(0, tL_help_peerColors2);
                                    pq7Var2.d4.edit().putString("peerColors", pq7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    pq7Var2.a5 = false;
                                    pq7Var2.L3 = gq7.c(1, tL_help_peerColors2);
                                    pq7Var2.d4.edit().putString("profilePeerColors", pq7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 20:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors2 = (TLRPC.TL_help_peerColors) tLObject;
                    cn.g3(new Runnable() { // from class: fm7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b11 = b9;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            pq7 pq7Var2 = pq7Var;
                            switch (b11) {
                                case 0:
                                    pq7Var2.Z4 = false;
                                    pq7Var2.K3 = gq7.c(0, tL_help_peerColors22);
                                    pq7Var2.d4.edit().putString("peerColors", pq7Var2.K3.toString()).apply();
                                    break;
                                default:
                                    pq7Var2.a5 = false;
                                    pq7Var2.L3 = gq7.c(1, tL_help_peerColors22);
                                    pq7Var2.d4.edit().putString("profilePeerColors", pq7Var2.L3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 21:
                pq7Var.f2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    pq7Var.getMessagesStorage().M1(tL_updates_state.date);
                    pq7Var.getMessagesStorage().N1(tL_updates_state.pts);
                    pq7Var.getMessagesStorage().P1(tL_updates_state.seq);
                    pq7Var.getMessagesStorage().O1(tL_updates_state.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        pq7Var.e4(i2, 2);
                    }
                    et7 messagesStorage3 = pq7Var.getMessagesStorage();
                    et7 messagesStorage4 = pq7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    et7 messagesStorage5 = pq7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    et7 messagesStorage6 = pq7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    et7 messagesStorage7 = pq7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.E1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (tL_error.code != 401) {
                    pq7Var.g3();
                    break;
                }
                break;
            case 22:
                cn.g3(new bl7(pq7Var, tLObject, b4));
                break;
            case 23:
                pq7 pq7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = pq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = pq7Var2.U;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < tL_messages_peerDialogs.dialogs.size(); i6++) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i6);
                        km3.w(dialog);
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                        if (num == null) {
                            num = 0;
                        }
                        concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_inbox_max_id, num.intValue())));
                        if (num.intValue() == 0) {
                            if (dialog.peer.channel_id != 0) {
                                TL_update.TL_updateReadChannelInbox tL_updateReadChannelInbox = new TL_update.TL_updateReadChannelInbox();
                                tL_updateReadChannelInbox.channel_id = dialog.peer.channel_id;
                                tL_updateReadChannelInbox.max_id = dialog.read_inbox_max_id;
                                tL_updateReadChannelInbox.still_unread_count = dialog.unread_count;
                                arrayList6.add(tL_updateReadChannelInbox);
                            } else {
                                TL_update.TL_updateReadHistoryInbox tL_updateReadHistoryInbox = new TL_update.TL_updateReadHistoryInbox();
                                tL_updateReadHistoryInbox.peer = dialog.peer;
                                tL_updateReadHistoryInbox.max_id = dialog.read_inbox_max_id;
                                arrayList6.add(tL_updateReadHistoryInbox);
                            }
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                        if (num2 == null) {
                            num2 = 0;
                        }
                        concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(dialog.read_outbox_max_id, num2.intValue())));
                        if (dialog.read_outbox_max_id > num2.intValue()) {
                            if (dialog.peer.channel_id != 0) {
                                TL_update.TL_updateReadChannelOutbox tL_updateReadChannelOutbox = new TL_update.TL_updateReadChannelOutbox();
                                tL_updateReadChannelOutbox.channel_id = dialog.peer.channel_id;
                                tL_updateReadChannelOutbox.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tL_updateReadChannelOutbox);
                            } else {
                                TL_update.TL_updateReadHistoryOutbox tL_updateReadHistoryOutbox = new TL_update.TL_updateReadHistoryOutbox();
                                tL_updateReadHistoryOutbox.peer = dialog.peer;
                                tL_updateReadHistoryOutbox.max_id = dialog.read_outbox_max_id;
                                arrayList6.add(tL_updateReadHistoryOutbox);
                            }
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        pq7Var2.c4(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            case 24:
                pq7Var.getClass();
                cn.g3(new bl7(pq7Var, tLObject, b8));
                break;
            case 25:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pq7Var.b4(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    break;
                }
                break;
            case 26:
                pq7Var.getClass();
                cn.g3(new bl7(pq7Var, tLObject, b5));
                break;
            default:
                cn.g3(new co7(pq7Var, (byte) 20));
                break;
        }
    }
}
