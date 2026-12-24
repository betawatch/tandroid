// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;

    public /* synthetic */ ye7(pk7 pk7Var, byte b) {
        this.a = b;
        this.b = pk7Var;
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
        byte b7 = 3;
        final byte b8 = 1;
        final byte b9 = 0;
        final pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                pk7Var.z2 = false;
                if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdateEmpty) {
                    pk7Var.A2 = ((TLRPC.TL_help_termsOfServiceUpdateEmpty) tLObject).expires;
                } else if (tLObject instanceof TLRPC.TL_help_termsOfServiceUpdate) {
                    TLRPC.TL_help_termsOfServiceUpdate tL_help_termsOfServiceUpdate = (TLRPC.TL_help_termsOfServiceUpdate) tLObject;
                    pk7Var.A2 = tL_help_termsOfServiceUpdate.expires;
                    bm.g3(new uf7(pk7Var, tL_help_termsOfServiceUpdate, b7));
                } else {
                    pk7Var.A2 = pk7Var.getConnectionsManager().getCurrentTime() + 3600;
                }
                pk7Var.Z3.edit().putInt("nextTosCheckTime", pk7Var.A2).commit();
                break;
            case 1:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pk7Var.Z3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                    break;
                }
                break;
            case 2:
                if (tL_error == null) {
                    TLRPC.User Z1 = pk7Var.Z1(Long.valueOf(pk7Var.getUserConfig().e()));
                    if (Z1 == null) {
                        Z1 = pk7Var.getUserConfig().f();
                        pk7Var.l4(Z1, true, false);
                    } else {
                        pk7Var.getUserConfig().v(Z1);
                    }
                    if (Z1 != null) {
                        TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                        ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                        TLRPC.PhotoSize y = uf4.y(arrayList, 100, false, null, false);
                        TLRPC.PhotoSize y2 = uf4.y(arrayList, 1000, false, null, false);
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        Z1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                        if (y != null) {
                            tL_userProfilePhoto.photo_small = y.location;
                        }
                        if (y2 != null) {
                            tL_userProfilePhoto.photo_big = y2.location;
                        }
                        pk7Var.U0(Z1.id).f();
                        pk7Var.U0(Z1.id).a(0, 80);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(Z1);
                        pk7Var.getMessagesStorage().q1(arrayList2, null, false, true);
                        bm.g3(new cg7(pk7Var, (byte) 18));
                        break;
                    }
                }
                break;
            case 3:
                pk7Var.getClass();
                if (tLObject instanceof Vector) {
                    ArrayList<T> arrayList3 = ((Vector) tLObject).objects;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i = 0; i < arrayList3.size(); i++) {
                        if (arrayList3.get(i) instanceof TLRPC.User) {
                            arrayList4.add((TLRPC.User) arrayList3.get(i));
                        }
                    }
                    pk7Var.getMessagesController().m4(arrayList4, false);
                    break;
                }
                break;
            case 4:
                pk7Var.getClass();
                if (tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 5:
                if (tL_error == null) {
                    bm.g3(new af7(pk7Var, tLObject, b6));
                    break;
                }
                break;
            case 6:
                bm.g3(new af7(pk7Var, tLObject, b3));
                break;
            case 7:
                pk7Var.getClass();
                if (tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 8:
                if (tL_error == null) {
                    pk7Var.E2 = System.currentTimeMillis();
                    pk7Var.H2 = false;
                    pk7Var.G2 = (byte) 0;
                } else {
                    long j = pk7Var.E2;
                    if (j != 0) {
                        pk7Var.E2 = j + 5000;
                    }
                }
                pk7Var.F2 = 0;
                break;
            case 9:
                if (tL_error == null) {
                    pk7Var.H2 = true;
                } else {
                    long j2 = pk7Var.E2;
                    if (j2 != 0) {
                        pk7Var.E2 = j2 + 5000;
                    }
                }
                pk7Var.F2 = 0;
                break;
            case 10:
                pk7Var.getClass();
                if (tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new ai7(pk7Var, (byte) 8));
                    break;
                }
                break;
            case 11:
                if (tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new ai7(pk7Var, b6));
                    break;
                }
                break;
            case 12:
                bm.g3(new af7(pk7Var, tLObject, b8));
                break;
            case 13:
                bm.g3(new af7(pk7Var, tLObject, b2));
                break;
            case 14:
                pk7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pk7Var.Z3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                    break;
                }
                break;
            case 15:
                pk7Var.getClass();
                if (tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new ai7(pk7Var, b5));
                    break;
                }
                break;
            case 16:
                bm.g3(new af7(pk7Var, tLObject, b9));
                break;
            case 17:
                byte b10 = 11;
                if (tLObject instanceof Vector) {
                    ArrayList arrayList5 = new ArrayList();
                    Vector vector = (Vector) tLObject;
                    while (b9 < vector.objects.size()) {
                        arrayList5.add((TLRPC.DialogFilter) vector.objects.get(b9));
                        b9++;
                    }
                    en7 messagesStorage = pk7Var.getMessagesStorage();
                    messagesStorage.a.b(new ki7(messagesStorage, arrayList5, new cg7(pk7Var, b7), b10));
                    break;
                } else if (tLObject instanceof TLRPC.TL_messages_dialogFilters) {
                    TLRPC.TL_messages_dialogFilters tL_messages_dialogFilters = (TLRPC.TL_messages_dialogFilters) tLObject;
                    boolean z = pk7Var.o4;
                    boolean z2 = tL_messages_dialogFilters.tags_enabled;
                    if (z != z2) {
                        SharedPreferences.Editor edit = pk7Var.a4.edit();
                        pk7Var.o4 = z2;
                        edit.putBoolean("folderTags", z2).apply();
                        bm.g3(new cg7(pk7Var, b3));
                    }
                    en7 messagesStorage2 = pk7Var.getMessagesStorage();
                    messagesStorage2.a.b(new ki7(messagesStorage2, tL_messages_dialogFilters.filters, new cg7(pk7Var, b6), b10));
                    break;
                } else {
                    bm.g3(new cg7(pk7Var, b2));
                    break;
                }
            case 18:
                pk7Var.getClass();
                if (tL_error == null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 19:
                if (tLObject instanceof TLRPC.TL_help_peerColors) {
                    final TLRPC.TL_help_peerColors tL_help_peerColors = (TLRPC.TL_help_peerColors) tLObject;
                    bm.g3(new Runnable() { // from class: fg7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b11 = b9;
                            TLRPC.TL_help_peerColors tL_help_peerColors2 = tL_help_peerColors;
                            pk7 pk7Var2 = pk7Var;
                            switch (b11) {
                                case 0:
                                    pk7Var2.V4 = false;
                                    pk7Var2.H3 = gk7.c(0, tL_help_peerColors2);
                                    pk7Var2.a4.edit().putString("peerColors", pk7Var2.H3.toString()).apply();
                                    break;
                                default:
                                    pk7Var2.W4 = false;
                                    pk7Var2.I3 = gk7.c(1, tL_help_peerColors2);
                                    pk7Var2.a4.edit().putString("profilePeerColors", pk7Var2.I3.toString()).apply();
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
                    bm.g3(new Runnable() { // from class: fg7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b11 = b8;
                            TLRPC.TL_help_peerColors tL_help_peerColors22 = tL_help_peerColors2;
                            pk7 pk7Var2 = pk7Var;
                            switch (b11) {
                                case 0:
                                    pk7Var2.V4 = false;
                                    pk7Var2.H3 = gk7.c(0, tL_help_peerColors22);
                                    pk7Var2.a4.edit().putString("peerColors", pk7Var2.H3.toString()).apply();
                                    break;
                                default:
                                    pk7Var2.W4 = false;
                                    pk7Var2.I3 = gk7.c(1, tL_help_peerColors22);
                                    pk7Var2.a4.edit().putString("profilePeerColors", pk7Var2.I3.toString()).apply();
                                    break;
                            }
                        }
                    });
                    break;
                }
                break;
            case 21:
                pk7Var.c2 = false;
                if (tL_error == null) {
                    TLRPC.TL_updates_state tL_updates_state = (TLRPC.TL_updates_state) tLObject;
                    pk7Var.getMessagesStorage().M1(tL_updates_state.date);
                    pk7Var.getMessagesStorage().N1(tL_updates_state.pts);
                    pk7Var.getMessagesStorage().P1(tL_updates_state.seq);
                    pk7Var.getMessagesStorage().O1(tL_updates_state.qts);
                    for (int i2 = 0; i2 < 3; i2++) {
                        pk7Var.c4(i2, 2);
                    }
                    en7 messagesStorage3 = pk7Var.getMessagesStorage();
                    en7 messagesStorage4 = pk7Var.getMessagesStorage();
                    messagesStorage4.I();
                    int i3 = messagesStorage4.w;
                    en7 messagesStorage5 = pk7Var.getMessagesStorage();
                    messagesStorage5.I();
                    int i4 = messagesStorage5.r;
                    en7 messagesStorage6 = pk7Var.getMessagesStorage();
                    messagesStorage6.I();
                    int i5 = messagesStorage6.n;
                    en7 messagesStorage7 = pk7Var.getMessagesStorage();
                    messagesStorage7.I();
                    messagesStorage3.E1(i3, i4, i5, messagesStorage7.s);
                    break;
                } else if (tL_error.code != 401) {
                    pk7Var.e3();
                    break;
                }
                break;
            case 22:
                bm.g3(new af7(pk7Var, tLObject, b4));
                break;
            case 23:
                pk7 pk7Var2 = this.b;
                ConcurrentHashMap concurrentHashMap = pk7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = pk7Var2.R;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    ArrayList arrayList6 = new ArrayList();
                    for (int i6 = 0; i6 < tL_messages_peerDialogs.dialogs.size(); i6++) {
                        TLRPC.Dialog dialog = tL_messages_peerDialogs.dialogs.get(i6);
                        qi3.w(dialog);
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
                        pk7Var2.a4(arrayList6, null, null, false, 0);
                        break;
                    }
                }
                break;
            case 24:
                pk7Var.getClass();
                bm.g3(new af7(pk7Var, tLObject, b7));
                break;
            case 25:
                if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_affectedMessages)) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages3 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    pk7Var.Z3(tL_messages_affectedMessages3.pts, -1, tL_messages_affectedMessages3.pts_count);
                    break;
                }
                break;
            case 26:
                pk7Var.getClass();
                bm.g3(new af7(pk7Var, tLObject, b5));
                break;
            default:
                bm.g3(new ai7(pk7Var, (byte) 20));
                break;
        }
    }
}
