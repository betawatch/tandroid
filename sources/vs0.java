// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_ephemeral_sendMessage;
import org.telegram.tlgen.TLMethod_messages_createForumTopic;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_messages_sendInlineBotResult;
import org.telegram.tlgen.TLMethod_messages_sendMultiMedia;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vs0 extends li0 {
    public static volatile vs0[] f = new vs0[4];
    public final n4a a;
    public final n4a b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public vs0(int i) {
        super(i);
        this.a = new n4a((byte) 12);
        this.b = new n4a((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        this.e = a.b.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static vs0 b(int i) {
        vs0 vs0Var;
        vs0 vs0Var2 = f[i];
        if (vs0Var2 != null) {
            return vs0Var2;
        }
        synchronized (vs0.class) {
            vs0Var = f[i];
            if (vs0Var == null) {
                vs0[] vs0VarArr = f;
                vs0 vs0Var3 = new vs0(i);
                vs0VarArr[i] = vs0Var3;
                vs0Var = vs0Var3;
            }
        }
        return vs0Var;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return uwc.w(pq7.v1(i).a2(Long.valueOf(j)));
        }
        pq7.v1(i).N0(Long.valueOf(-j));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(final TLMethod tLMethod, List list, final Runnable runnable) {
        TLRPC.InputPeer inputPeer;
        TLRPC.InputPeer inputPeer2;
        TLRPC.InputPeer inputPeer3;
        long j;
        long j2;
        String str;
        long D;
        if (list == null || list.isEmpty() || this.c.remove(tLMethod)) {
            return true;
        }
        boolean z = tLMethod instanceof TLRPC.TL_messages_sendMessage;
        if (z) {
            inputPeer2 = ((TLRPC.TL_messages_sendMessage) tLMethod).peer;
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            inputPeer2 = ((TLRPC.TL_messages_sendMedia) tLMethod).peer;
        } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
            inputPeer2 = ((TLMethod_ephemeral_sendMessage) tLMethod).peer;
        } else if (tLMethod instanceof TLMethod_messages_sendInlineBotResult) {
            inputPeer2 = ((TLMethod_messages_sendInlineBotResult) tLMethod).peer;
        } else if (tLMethod instanceof TLMethod_messages_forwardMessages) {
            inputPeer2 = ((TLMethod_messages_forwardMessages) tLMethod).to_peer;
        } else if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
            inputPeer2 = ((TLMethod_messages_sendMultiMedia) tLMethod).peer;
        } else {
            inputPeer = null;
            final long m = km3.m(inputPeer);
            if (inputPeer != null || m <= 0 || !uwc.x(getMessagesController().a2(Long.valueOf(m)))) {
                return true;
            }
            final long[] jArr = new long[list.size()];
            byte b = 0;
            for (int i = 0; i < list.size(); i++) {
                jArr[i] = ((fi7) list.get(i)).i1();
            }
            if (z) {
                j2 = ((TLRPC.TL_messages_sendMessage) tLMethod).random_id;
            } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                j2 = ((TLRPC.TL_messages_sendMedia) tLMethod).random_id;
            } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                j2 = ((TLMethod_ephemeral_sendMessage) tLMethod).random_id;
            } else {
                if (!(tLMethod instanceof TLMethod_messages_sendInlineBotResult)) {
                    if (tLMethod instanceof TLMethod_messages_forwardMessages) {
                        ArrayList<Long> arrayList = ((TLMethod_messages_forwardMessages) tLMethod).random_id;
                        int size = arrayList.size();
                        long j3 = 0;
                        j = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Long l = arrayList.get(i2);
                            i2++;
                            j3 = x57.s(j3, l.longValue());
                            inputPeer = inputPeer;
                        }
                        inputPeer3 = inputPeer;
                        j2 = j3;
                    } else {
                        inputPeer3 = inputPeer;
                        j = 0;
                        if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                            ArrayList<TLRPC.TL_inputSingleMedia> arrayList2 = ((TLMethod_messages_sendMultiMedia) tLMethod).multi_media;
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            j2 = 0;
                            while (i3 < size2) {
                                TLRPC.TL_inputSingleMedia tL_inputSingleMedia = arrayList2.get(i3);
                                i3++;
                                j2 = x57.s(j2, tL_inputSingleMedia.random_id);
                            }
                        } else {
                            j2 = 0;
                        }
                    }
                    if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof TLMethod_ephemeral_sendMessage ? ((TLMethod_ephemeral_sendMessage) tLMethod).reply_to : tLMethod instanceof TLMethod_messages_sendInlineBotResult ? ((TLMethod_messages_sendInlineBotResult) tLMethod).reply_to : tLMethod instanceof TLMethod_messages_forwardMessages ? ((TLMethod_messages_forwardMessages) tLMethod).reply_to : tLMethod instanceof TLMethod_messages_sendMultiMedia ? ((TLMethod_messages_sendMultiMedia) tLMethod).reply_to : null) instanceof TLRPC.TL_inputReplyToMessage)) {
                        return true;
                    }
                    if ((tLMethod instanceof TLMethod_messages_forwardMessages) && ((TLMethod_messages_forwardMessages) tLMethod).top_msg_id != 0) {
                        return true;
                    }
                    if (z) {
                        str = ((TLRPC.TL_messages_sendMessage) tLMethod).message;
                    } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        str = ((TLRPC.TL_messages_sendMedia) tLMethod).message;
                    } else if (tLMethod instanceof TLMethod_ephemeral_sendMessage) {
                        str = ((TLMethod_ephemeral_sendMessage) tLMethod).message;
                    } else {
                        if (tLMethod instanceof TLMethod_messages_sendMultiMedia) {
                            ArrayList<TLRPC.TL_inputSingleMedia> arrayList3 = ((TLMethod_messages_sendMultiMedia) tLMethod).multi_media;
                            int size3 = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size3) {
                                TLRPC.TL_inputSingleMedia tL_inputSingleMedia2 = arrayList3.get(i4);
                                i4++;
                                TLRPC.TL_inputSingleMedia tL_inputSingleMedia3 = tL_inputSingleMedia2;
                                if (!TextUtils.isEmpty(tL_inputSingleMedia3.message)) {
                                    str = tL_inputSingleMedia3.message;
                                    break;
                                }
                            }
                        }
                        str = null;
                    }
                    if (j2 != j) {
                        D = ~j2;
                    } else {
                        getSendMessagesHelper().getClass();
                        D = eqa.D();
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = xo6.M0(2131743426, null);
                    } else if (str.length() > 16) {
                        str = str.substring(0, 16).concat("...");
                    }
                    final String str2 = str;
                    xs7 xs7Var = new xs7() { // from class: ns0
                        @Override // xs7
                        public final void a(int i5) {
                            vs0 vs0Var = vs0.this;
                            TLMethod tLMethod2 = tLMethod;
                            Runnable runnable2 = runnable;
                            if (i5 <= 0) {
                                vs0Var.c.add(tLMethod2);
                                cn.g3(runnable2);
                                return;
                            }
                            boolean z2 = tLMethod2 instanceof TLMethod_messages_forwardMessages;
                            if (z2) {
                                TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages = (TLMethod_messages_forwardMessages) tLMethod2;
                                tLMethod_messages_forwardMessages.top_msg_id = i5;
                                tLMethod_messages_forwardMessages.flags |= 512;
                            } else {
                                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                                tL_inputReplyToMessage.reply_to_msg_id = i5;
                                if (tLMethod2 instanceof TLRPC.TL_messages_sendMessage) {
                                    TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod2;
                                    tL_messages_sendMessage.reply_to = tL_inputReplyToMessage;
                                    tL_messages_sendMessage.flags |= 1;
                                } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                    tL_messages_sendMedia.reply_to = tL_inputReplyToMessage;
                                    tL_messages_sendMedia.flags |= 1;
                                } else if (tLMethod2 instanceof TLMethod_ephemeral_sendMessage) {
                                    ((TLMethod_ephemeral_sendMessage) tLMethod2).reply_to = tL_inputReplyToMessage;
                                } else if (tLMethod2 instanceof TLMethod_messages_sendInlineBotResult) {
                                    ((TLMethod_messages_sendInlineBotResult) tLMethod2).reply_to = tL_inputReplyToMessage;
                                } else if (z2) {
                                    TLMethod_messages_forwardMessages tLMethod_messages_forwardMessages2 = (TLMethod_messages_forwardMessages) tLMethod2;
                                    tLMethod_messages_forwardMessages2.reply_to = tL_inputReplyToMessage;
                                    tLMethod_messages_forwardMessages2.flags |= 1;
                                } else if (tLMethod2 instanceof TLMethod_messages_sendMultiMedia) {
                                    TLMethod_messages_sendMultiMedia tLMethod_messages_sendMultiMedia = (TLMethod_messages_sendMultiMedia) tLMethod2;
                                    tLMethod_messages_sendMultiMedia.reply_to = tL_inputReplyToMessage;
                                    tLMethod_messages_sendMultiMedia.flags |= 1;
                                }
                            }
                            vs0Var.getMessagesStorage().a.b(new m10(vs0Var, jArr, m, i5, runnable2));
                        }
                    };
                    final long m2 = km3.m(inputPeer3);
                    LongSparseArray longSparseArray = this.d;
                    List list2 = (List) longSparseArray.get(m2);
                    if (list2 != null) {
                        list2.add(xs7Var);
                        return false;
                    }
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(xs7Var);
                    longSparseArray.put(m2, arrayList4);
                    TLMethod_messages_createForumTopic tLMethod_messages_createForumTopic = new TLMethod_messages_createForumTopic();
                    tLMethod_messages_createForumTopic.title = TextUtils.isEmpty(str2) ? "#New Chat" : str2;
                    tLMethod_messages_createForumTopic.title_missing = true;
                    tLMethod_messages_createForumTopic.peer = inputPeer3;
                    tLMethod_messages_createForumTopic.random_id = D;
                    final long j4 = D;
                    getConnectionsManager().sendRequestTyped(tLMethod_messages_createForumTopic, new oc(b), new dyc() { // from class: ps0
                        @Override // dyc
                        public final void a(Object obj, Object obj2) {
                            ArrayList<TLRPC.Update> arrayList5;
                            TLRPC.Updates updates = (TLRPC.Updates) obj;
                            vs0 vs0Var = vs0.this;
                            long j5 = m2;
                            if (updates == null) {
                                vs0Var.g(-1, j5);
                                return;
                            }
                            ArrayList<TLRPC.Update> arrayList6 = updates.updates;
                            int size4 = arrayList6.size();
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            while (i7 < size4) {
                                TLRPC.Update update = arrayList6.get(i7);
                                i7++;
                                TLRPC.Update update2 = update;
                                if (update2 instanceof TL_update.TL_updateMessageID) {
                                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update2;
                                    arrayList5 = arrayList6;
                                    if (tL_updateMessageID.random_id == j4) {
                                        i5 = tL_updateMessageID.id;
                                    }
                                } else {
                                    arrayList5 = arrayList6;
                                    if (update2 instanceof TL_update.TL_updateNewMessage) {
                                        TLRPC.Message message = ((TL_update.TL_updateNewMessage) update2).message;
                                        if (i6 == 0 && message != null && (message.action instanceof TLRPC.TL_messageActionTopicCreate) && fi7.E0(message) == j5) {
                                            i6 = message.id;
                                        }
                                    }
                                }
                                arrayList6 = arrayList5;
                            }
                            if (i5 == 0) {
                                i5 = i6;
                            }
                            vs0Var.getMessagesController().d4(updates, false);
                            if (i5 == 0) {
                                vs0Var.g(-1, j5);
                                return;
                            }
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            String str3 = str2;
                            tL_messageActionTopicCreate.title = str3;
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = vs0Var.getMessagesController().B1(j5);
                            tL_messageService.dialog_id = j5;
                            tL_messageService.id = i5;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            tL_forumTopic.id = i5;
                            tL_forumTopic.my = true;
                            tL_forumTopic.flags |= 2;
                            tL_forumTopic.topicStartMessage = tL_messageService;
                            tL_forumTopic.title = str3;
                            tL_forumTopic.top_message = i5;
                            tL_forumTopic.topMessage = tL_messageService;
                            tL_forumTopic.from_id = vs0Var.getMessagesController().B1(vs0Var.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = 0;
                            tL_forumTopic.title_missing = true;
                            vs0Var.getMessagesController().m4.r(j5, tL_forumTopic, true);
                            vs0Var.g(i5, j5);
                            vs0Var.getNotificationCenter().k(j38.S5, new ts0(j5, i5));
                        }
                    });
                    return false;
                }
                j2 = ((TLMethod_messages_sendInlineBotResult) tLMethod).random_id;
            }
            inputPeer3 = inputPeer;
            j = 0;
            if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof TLMethod_ephemeral_sendMessage ? ((TLMethod_ephemeral_sendMessage) tLMethod).reply_to : tLMethod instanceof TLMethod_messages_sendInlineBotResult ? ((TLMethod_messages_sendInlineBotResult) tLMethod).reply_to : tLMethod instanceof TLMethod_messages_forwardMessages ? ((TLMethod_messages_forwardMessages) tLMethod).reply_to : tLMethod instanceof TLMethod_messages_sendMultiMedia ? ((TLMethod_messages_sendMultiMedia) tLMethod).reply_to : null) instanceof TLRPC.TL_inputReplyToMessage)) {
            }
        }
        inputPeer = inputPeer2;
        final long m3 = km3.m(inputPeer);
        return inputPeer != null ? true : true;
    }

    public final boolean c(int i, long j) {
        LongSparseArray U = this.a.U(j, i);
        if (U != null && U.size() > 0) {
            int size = U.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((qs0) U.valueAt(i2)).e) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e(long j, long j2) {
        return this.e.getBoolean(j + "_" + j2, false);
    }

    public final void f(long j, int i, long j2) {
        long j3 = i;
        qs0 qs0Var = (qs0) this.a.e0(j, j3, j2);
        if (qs0Var == null) {
            return;
        }
        getNotificationCenter().k(j38.U5, new rs0(j, qs0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((xs7) it.next()).a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        n4a n4aVar;
        long j3 = i;
        n4a n4aVar2 = this.a;
        long j4 = j;
        LongSparseArray U = n4aVar2.U(j4, j3);
        if (U != null) {
            int size = U.size();
            int i2 = 0;
            while (i2 < size) {
                qs0 qs0Var = (qs0) U.valueAt(i2);
                if (qs0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(j38.U5, new rs0(j4, qs0Var.b, j5));
                    n4aVar = n4aVar2;
                    n4aVar.e0(j, j5, qs0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    n4aVar = n4aVar2;
                }
                i2++;
                j4 = j;
                n4aVar2 = n4aVar;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        this.e.edit().putBoolean(j + "_" + j2, z).apply();
    }
}
