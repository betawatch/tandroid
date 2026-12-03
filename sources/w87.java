// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseBooleanArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class w87 {
    public final Boolean a;
    public final byte b;
    public final long c;
    public final ArrayList e;
    public final SparseBooleanArray g;
    public final boolean i;
    public final boolean j;
    public final /* synthetic */ y87 k;
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w87(y87 y87Var, Boolean bool, int i, ArrayList arrayList, long j, SparseBooleanArray sparseBooleanArray) {
        LongSparseArray longSparseArray;
        int i2;
        long j2;
        TLRPC.MessageFwdHeader messageFwdHeader;
        u87 u87Var;
        this.k = y87Var;
        this.g = new SparseBooleanArray();
        this.a = bool;
        this.b = i;
        this.c = j;
        this.e = arrayList;
        if (sparseBooleanArray != null) {
            this.g = sparseBooleanArray;
        }
        int i3 = 0;
        while (i3 < arrayList.size()) {
            u87 u87Var2 = (u87) arrayList.get(i3);
            if (i == 0 && sparseBooleanArray == null) {
                this.g.put(u87Var2.f1(), true);
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            if (i != 1) {
                tL_message.date = ConnectionsManager.getInstance(u87Var2.K1).getCurrentTime();
            } else {
                tL_message.date = u87Var2.k.date;
            }
            TLRPC.Message message = u87Var2.k;
            int i4 = u87Var2.K1;
            tL_message.id = message.id;
            int i5 = i3;
            tL_message.grouped_id = message.grouped_id;
            tL_message.peer_id = message.peer_id;
            tL_message.from_id = message.from_id;
            tL_message.message = message.message;
            tL_message.rich_message = message.rich_message;
            tL_message.media = message.media;
            tL_message.action = message.action;
            tL_message.edit_date = 0;
            ArrayList<TLRPC.MessageEntity> arrayList2 = message.entities;
            if (arrayList2 != null) {
                tL_message.entities.addAll(arrayList2);
            }
            boolean booleanValue = bool == null ? u87Var2.k.out : bool.booleanValue();
            tL_message.out = booleanValue;
            if (booleanValue) {
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                tL_peerUser.user_id = ygc.h(i4).e();
            }
            tL_message.unread = false;
            TLRPC.Message message2 = u87Var2.k;
            tL_message.via_bot_id = message2.via_bot_id;
            tL_message.reply_markup = message2.reply_markup;
            tL_message.post = message2.post;
            tL_message.legacy = message2.legacy;
            tL_message.restriction_reason = message2.restriction_reason;
            TLRPC.Message message3 = message2.replyMessage;
            tL_message.replyMessage = message3;
            if (message3 == null && (u87Var = u87Var2.C) != null) {
                tL_message.replyMessage = u87Var.k;
            }
            tL_message.reply_to = message2.reply_to;
            tL_message.invert_media = message2.invert_media;
            if (i == 0) {
                long e = ygc.h(i4).e();
                j2 = 0;
                if (y87Var.i) {
                    i2 = i4;
                } else {
                    TLRPC.Message message4 = u87Var2.k;
                    messageFwdHeader = message4.fwd_from;
                    if (messageFwdHeader != null) {
                        if (u87Var2.U2()) {
                            y87Var.m = true;
                        } else {
                            y87Var.h = true;
                        }
                        i2 = i4;
                    } else {
                        i2 = i4;
                        long j3 = message4.from_id.user_id;
                        if (j3 == 0 || message4.dialog_id != e || j3 != e) {
                            messageFwdHeader = new TLRPC.TL_messageFwdHeader();
                            messageFwdHeader.from_id = u87Var2.k.from_id;
                            if (u87Var2.U2()) {
                                y87Var.m = true;
                            } else {
                                y87Var.h = true;
                            }
                        }
                    }
                    if (messageFwdHeader != null) {
                        tL_message.fwd_from = messageFwdHeader;
                        tL_message.flags |= 4;
                    }
                    if (u87Var2.b5()) {
                        tL_message.id = u87Var2.Q0();
                        TLRPC.MessageFwdHeader messageFwdHeader2 = tL_message.fwd_from;
                        if (messageFwdHeader2 != null && messageFwdHeader2.from_id != null) {
                            messageFwdHeader2.from_id = (TLRPC.Peer) TLObject.deepCopy(u87Var2.k.peer_id, new c37((byte) 21));
                            long n = vh3.n(u87Var2.k.from_id);
                            if (n > 0) {
                                tL_message.via_bot_id = n;
                            }
                        }
                    }
                }
                messageFwdHeader = null;
                if (messageFwdHeader != null) {
                }
                if (u87Var2.b5()) {
                }
            } else {
                i2 = i4;
                j2 = 0;
            }
            v87 v87Var = new v87(y87Var, i2, tL_message, i);
            v87Var.u1 = i == 0;
            v87Var.t1 = true;
            if (!this.i) {
                ArrayList<TLRPC.MessageEntity> arrayList3 = v87Var.k.entities;
                int size = arrayList3.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        break;
                    }
                    TLRPC.MessageEntity messageEntity = arrayList3.get(i6);
                    i6++;
                    if (messageEntity instanceof TLRPC.TL_messageEntitySpoiler) {
                        this.i = true;
                        break;
                    }
                }
            }
            v87Var.k.dialog_id = j;
            if (v87Var.d1() != j2) {
                p87 p87Var = (p87) this.d.get(v87Var.d1(), null);
                if (p87Var == null) {
                    p87Var = new p87();
                    this.d.put(v87Var.d1(), p87Var);
                }
                p87Var.d.add(v87Var);
            }
            this.f.add(0, v87Var);
            if (u87Var2.T3()) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) u87Var2.k.media;
                x87 x87Var = new x87();
                x87Var.poll = tL_messageMediaPoll.poll;
                x87Var.provider = tL_messageMediaPoll.provider;
                TLRPC.TL_pollResults tL_pollResults = new TLRPC.TL_pollResults();
                x87Var.results = tL_pollResults;
                int i7 = tL_messageMediaPoll.results.total_voters;
                tL_pollResults.total_voters = i7;
                x87Var.a = i7;
                v87Var.k.media = x87Var;
                if (u87Var2.C()) {
                    int size2 = tL_messageMediaPoll.results.results.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i8);
                        if (pollAnswerVoters.chosen) {
                            TLRPC.PollAnswerVoters pollAnswerVoters2 = new TLRPC.PollAnswerVoters();
                            pollAnswerVoters2.chosen = pollAnswerVoters.chosen;
                            pollAnswerVoters2.correct = pollAnswerVoters.correct;
                            pollAnswerVoters2.flags = pollAnswerVoters.flags;
                            pollAnswerVoters2.option = pollAnswerVoters.option;
                            pollAnswerVoters2.voters = pollAnswerVoters.voters;
                            this.h.add(pollAnswerVoters2);
                            x87Var.results.results.add(pollAnswerVoters2);
                        } else {
                            x87Var.results.results.add(pollAnswerVoters);
                        }
                    }
                }
            }
            i3 = i5 + 1;
        }
        u87 u87Var3 = null;
        int i9 = 0;
        while (true) {
            int size3 = this.d.size();
            longSparseArray = this.d;
            if (i9 >= size3) {
                break;
            }
            ((p87) longSparseArray.valueAt(i9)).a();
            i9++;
        }
        if (longSparseArray == null || longSparseArray.size() <= 0) {
            if (arrayList.size() == 1) {
                int i10 = ((u87) arrayList.get(0)).D;
                if (i10 == 0 || i10 == 19) {
                    this.j = !TextUtils.isEmpty(r1.v);
                    return;
                } else {
                    this.j = !TextUtils.isEmpty(r1.z);
                    return;
                }
            }
            return;
        }
        p87 p87Var2 = (p87) this.d.valueAt(0);
        ArrayList arrayList4 = p87Var2.d;
        if (!arrayList4.isEmpty() && p87Var2.f.isEmpty()) {
            p87Var2.a();
        }
        u87 u87Var4 = null;
        int i11 = 0;
        while (true) {
            if (i11 >= arrayList4.size()) {
                u87Var3 = u87Var4;
                break;
            }
            u87 u87Var5 = (u87) arrayList4.get(i11);
            if (!TextUtils.isEmpty(u87Var5.z)) {
                if (u87Var4 != null) {
                    break;
                } else {
                    u87Var4 = u87Var5;
                }
            }
            i11++;
        }
        this.j = u87Var3 != null;
    }

    public final w87 a(ArrayList arrayList) {
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.size() > 1 || arrayList == null) {
            return null;
        }
        boolean z = false;
        for (int i = 0; i < arrayList2.size(); i++) {
            u87 u87Var = (u87) arrayList2.get(i);
            if (u87Var != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    u87 u87Var2 = (u87) arrayList.get(i2);
                    if (u87Var2 != null && u87Var.f1() == u87Var2.f1() && u87.B0(u87Var.k) == u87.B0(u87Var2.k)) {
                        arrayList2.set(i, u87Var2);
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
        }
        if (!z) {
            return null;
        }
        return new w87(this.k, this.a, this.b, arrayList2, this.c, null);
    }

    public final void b(ArrayList arrayList) {
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                return;
            }
            u87 u87Var = (u87) arrayList2.get(i);
            if (this.g.get(u87Var.f1(), false)) {
                arrayList.add(u87Var);
            }
            i++;
        }
    }
}
