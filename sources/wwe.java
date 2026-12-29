// default package

import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.support.LongSparseLongArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wwe extends ph0 {
    public static final int[] w = new int[5];
    public sp6 a;
    public sp6 b;
    public LongSparseIntArray c;
    public LongSparseIntArray d;
    public sp6 e;
    public sp6 f;
    public LongSparseLongArray h;
    public LongSparseIntArray n;
    public LongSparseIntArray r;
    public sp6 s;

    public static long q(int i, long j) {
        return j + (i << 12);
    }

    public final void A(int i, long j, boolean z) {
        TLRPC.TL_forumTopic tL_forumTopic;
        wzd wzdVar = new wzd();
        long j2 = -j;
        wzdVar.peer = getMessagesController().n1(j2);
        wzdVar.topic_id = i;
        wzdVar.flags |= 4;
        wzdVar.closed = z;
        sp6 sp6Var = (sp6) this.b.f(j);
        if (sp6Var != null && (tL_forumTopic = (TLRPC.TL_forumTopic) sp6Var.f(i)) != null) {
            tL_forumTopic.closed = z;
            getMessagesStorage().n2(j2, tL_forumTopic, 8);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wzdVar, new swe());
    }

    public final void B(int i, long j, boolean z) {
        wzd wzdVar = new wzd();
        long j2 = -j;
        wzdVar.peer = getMessagesController().n1(j2);
        wzdVar.topic_id = i;
        wzdVar.flags = 8;
        wzdVar.hidden = !z;
        TLRPC.TL_forumTopic g = g(j, i);
        if (g != null) {
            boolean z2 = wzdVar.hidden;
            g.hidden = z2;
            if (z2) {
                g.closed = true;
            }
            E(j2, g, 44);
            getMessagesStorage().n2(j2, g, 44);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wzdVar, null);
    }

    public final int C(int i, long j, long j2, boolean z) {
        long j3 = -j;
        TLRPC.TL_forumTopic g = g(j3, j2);
        if (g == null) {
            return -1;
        }
        if (z) {
            i += g.unread_poll_votes_count;
            g.unread_poll_votes_count = i;
            if (i < 0) {
                i = 0;
                g.unread_poll_votes_count = 0;
            }
        } else {
            g.unread_poll_votes_count = i;
        }
        z(j3, true);
        return i;
    }

    public final int D(int i, long j, long j2, boolean z) {
        long j3 = -j;
        TLRPC.TL_forumTopic g = g(j3, j2);
        if (g == null) {
            return -1;
        }
        if (z) {
            i += g.unread_reactions_count;
            g.unread_reactions_count = i;
            if (i < 0) {
                i = 0;
                g.unread_reactions_count = 0;
            }
        } else {
            g.unread_reactions_count = i;
        }
        z(j3, true);
        return i;
    }

    public final void E(long j, TLRPC.TL_forumTopic tL_forumTopic, int i) {
        long j2 = -j;
        TLRPC.TL_forumTopic g = g(j2, tL_forumTopic.id);
        if (g != null) {
            if ((i & 1) != 0) {
                g.title = tL_forumTopic.title;
            }
            if ((i & 2) != 0) {
                g.icon_emoji_id = tL_forumTopic.icon_emoji_id;
            }
            if ((i & 8) != 0) {
                g.closed = tL_forumTopic.closed;
            }
            if ((i & 4) != 0) {
                g.pinned = tL_forumTopic.pinned;
            }
            if ((i & 32) != 0) {
                g.hidden = tL_forumTopic.hidden;
            }
            z(j2, true);
        }
    }

    public final void F(ArrayList arrayList, long j) {
        if (j > 0) {
            return;
        }
        long j2 = -j;
        nm.h3(new mwe(this, j, arrayList, qe2.p0(getMessagesController().O0(Long.valueOf(j2))), j2, (byte) 0));
    }

    public final void a(long j, ArrayList arrayList, boolean z) {
        if (arrayList != null) {
            ArrayList m = m(j);
            byte b = 0;
            boolean z2 = true;
            if (m != null) {
                boolean z3 = false;
                for (int i = 0; i < m.size(); i++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                    if (tL_forumTopic != null) {
                        int indexOf = arrayList.indexOf(Integer.valueOf(tL_forumTopic.id));
                        boolean z4 = indexOf >= 0;
                        if (tL_forumTopic.pinned != z4 || (z4 && tL_forumTopic.pinnedOrder != indexOf)) {
                            tL_forumTopic.pinned = z4;
                            tL_forumTopic.pinnedOrder = indexOf;
                            getMessagesStorage().n2(j, tL_forumTopic, 4);
                            z3 = true;
                        }
                    }
                }
                z2 = z3;
            }
            if (z && z2) {
                nm.h3(new lwe(this, b));
            }
        }
    }

    public final void b(long j) {
        this.s.l(j);
    }

    public final void c() {
        nm.h3(new lwe(this, (byte) 1));
    }

    public final void d(int i, int i2, long j) {
        mzd mzdVar = new mzd();
        long j2 = -j;
        mzdVar.peer = getMessagesController().n1(j2);
        mzdVar.top_msg_id = i;
        if (i2 == 0) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new dl7(messagesStorage, j2, i, (byte) 2));
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(mzdVar, new rwe(this, j, i));
    }

    public final void e(ArrayList arrayList, long j) {
        ArrayList arrayList2 = (ArrayList) this.a.f(j);
        sp6 sp6Var = (sp6) this.b.f(j);
        if (sp6Var != null && arrayList2 != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                long intValue = ((Integer) arrayList.get(i)).intValue();
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) sp6Var.f(intValue);
                sp6Var.l(intValue);
                if (tL_forumTopic != null) {
                    this.e.l(q(tL_forumTopic.top_message, j));
                    arrayList2.remove(tL_forumTopic);
                }
            }
            z(j, true);
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            d(((Integer) arrayList.get(i2)).intValue(), 0, j);
        }
    }

    public final boolean f(long j) {
        return this.d.get(j, 0) == 1;
    }

    public final TLRPC.TL_forumTopic g(long j, long j2) {
        sp6 sp6Var = (sp6) this.b.f(j);
        if (sp6Var == null) {
            return null;
        }
        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) sp6Var.f(j2);
        if (tL_forumTopic != null || !getMessagesController().F2(-j)) {
            return tL_forumTopic;
        }
        int i = lt4.a;
        return (TLRPC.TL_forumTopic) sp6Var.f((int) (j2 ^ (j2 >>> 32)));
    }

    public final ArrayList h(long j) {
        ArrayList m = m(j);
        ArrayList arrayList = new ArrayList();
        if (m != null) {
            for (int i = 0; i < m.size(); i++) {
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i);
                if (tL_forumTopic != null && tL_forumTopic.pinned) {
                    arrayList.add(Integer.valueOf(tL_forumTopic.id));
                }
            }
        }
        return arrayList;
    }

    public final void i(long j) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        int[] iArr = w;
        Arrays.fill(iArr, 0);
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i);
                iArr[0] = iArr[0] + (tL_forumTopic.unread_count > 0 ? 1 : 0);
                iArr[1] = iArr[1] + (tL_forumTopic.unread_mentions_count > 0 ? 1 : 0);
                iArr[2] = iArr[2] + (tL_forumTopic.unread_reactions_count <= 0 ? 0 : 1);
                if (!getMessagesController().t2(-j, tL_forumTopic.id, null)) {
                    iArr[3] = iArr[3] + tL_forumTopic.unread_count;
                }
                iArr[4] = iArr[4] + tL_forumTopic.unread_poll_votes_count;
            }
        }
    }

    public final CharSequence j(bxb bxbVar, dc7 dc7Var, TextPaint textPaint) {
        return k(bxbVar, dc7Var, textPaint, null);
    }

    public final CharSequence k(bxb bxbVar, dc7 dc7Var, TextPaint textPaint, Drawable[] drawableArr) {
        TLRPC.TL_forumTopic g;
        TLRPC.MessageReplyHeader messageReplyHeader = dc7Var.k.reply_to;
        if (messageReplyHeader == null) {
            return null;
        }
        int i = messageReplyHeader.reply_to_top_id;
        if (i == 0) {
            i = messageReplyHeader.reply_to_msg_id;
        }
        if (i == 0 || (g = g(bxbVar.id, i)) == null) {
            return null;
        }
        return lt4.j(g, textPaint, drawableArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l(long j, long j2) {
        q2e q2eVar;
        TLRPC.TL_forumTopic g = g(-j, j2);
        if (g == null || g.totalMessagesCount != 0) {
            return;
        }
        if (getMessagesController().F2(j)) {
            v2e v2eVar = new v2e();
            v2eVar.peer = getMessagesController().n1(j2);
            v2eVar.parent_peer = getMessagesController().n1(j);
            v2eVar.limit = 1;
            q2eVar = v2eVar;
        } else {
            q2e q2eVar2 = new q2e();
            q2eVar2.peer = getMessagesController().n1(j);
            q2eVar2.msg_id = (int) j2;
            q2eVar2.limit = 1;
            q2eVar = q2eVar2;
        }
        getConnectionsManager().sendRequest(q2eVar, new ex6(this, g, j, j2, (byte) 3));
    }

    public final ArrayList m(long j) {
        return (ArrayList) this.a.f(j);
    }

    public final void n(final long j, final long j2, final p50 p50Var) {
        cn7 messagesStorage = getMessagesStorage();
        messagesStorage.a.b(new og2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: iwe
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void x(Object obj) {
                wwe wweVar = wwe.this;
                wweVar.getClass();
                nm.h3(new a15(wweVar, j, (ArrayList) obj, j2, p50Var));
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$-CC.$default$andThen(this, consumer);
            }
        }, (byte) 5));
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
    
        if (r0.c == 0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(final int i, final long j, final boolean z) {
        m1e m1eVar;
        sp6 sp6Var = this.s;
        LongSparseIntArray longSparseIntArray = this.c;
        int i2 = 0;
        if (longSparseIntArray.get(j, 0) != 0) {
            return;
        }
        if (z21.a) {
            ug4.b("load topics " + j + " fromCache=" + z + " loadType=" + i);
        }
        longSparseIntArray.put(j, 1);
        if (z) {
            cn7 messagesStorage = getMessagesStorage();
            messagesStorage.a.b(new og2((Object) messagesStorage, -j, (Object) new Consumer() { // from class: nwe
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void x(Object obj) {
                    final ArrayList arrayList = (ArrayList) obj;
                    final wwe wweVar = wwe.this;
                    final long j2 = j;
                    final boolean z2 = z;
                    final byte b = i;
                    nm.h3(new Runnable() { // from class: pwe
                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z3 = z21.a;
                            long j3 = j2;
                            ArrayList arrayList2 = arrayList;
                            if (z3) {
                                h50.q(arrayList2 == null ? 0 : arrayList2.size(), nu8.o(j3, "loaded from cache ", " topics_count="));
                            }
                            wwe wweVar2 = wwe.this;
                            wweVar2.c.put(j3, 0);
                            wweVar2.v(j3, arrayList2, null, z2, b, -1);
                            wweVar2.z(j3, true);
                        }
                    });
                }

                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$-CC.$default$andThen(this, consumer);
                }
            }, (byte) 5));
            return;
        }
        long j2 = -j;
        if (getMessagesController().F2(j2)) {
            s2e s2eVar = new s2e();
            s2eVar.parent_peer = mk7.w1(this.currentAccount).n1(j2);
            uwe uweVar = (uwe) sp6Var.f(j);
            if (uweVar == null) {
                uweVar = new uwe();
            }
            long j3 = 0;
            if (i != 0 && i != 3) {
                if (i != 1) {
                    m1eVar = s2eVar;
                } else {
                    s2eVar.limit = 100;
                    s2eVar.offset_date = uweVar.b;
                    s2eVar.offset_id = uweVar.a;
                    s2eVar.offset_peer = mk7.w1(this.currentAccount).n1(uweVar.c);
                    m1eVar = s2eVar;
                    if (z21.a) {
                        StringBuilder sb = new StringBuilder("offset_date=");
                        sb.append(uweVar.b);
                        sb.append(" offset_id=");
                        sb.append(uweVar.a);
                        sb.append(" offset_topic=");
                        nu8.r(uweVar.c, sb);
                        m1eVar = s2eVar;
                    }
                }
            }
            ArrayList m = m(j);
            s2eVar.limit = 20;
            s2eVar.offset_id = ConnectionsManager.DEFAULT_DATACENTER_ID;
            s2eVar.offset_date = 0;
            s2eVar.offset_peer = new o8c();
            if (m != null) {
                int min = Math.min(m.size(), 20);
                if (m.size() >= min) {
                    long j4 = 0;
                    while (i2 < min) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) m.get(i2);
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        if (message != null && message.id == tL_forumTopic.top_message) {
                            long j5 = (message.flags & 32768) != 0 ? message.edit_date : message.date;
                            if (tL_forumTopic.pinned) {
                                j3 = 1;
                            }
                            j4 = zz6.s(zz6.s(zz6.s(zz6.s(j4, j3), Math.abs(gj3.n(tL_forumTopic.from_id))), tL_forumTopic.top_message), j5);
                            i2++;
                            j3 = 0;
                        }
                    }
                    j3 = j4;
                }
                s2eVar.hash = j3;
                m1eVar = s2eVar;
            }
            j3 = 0;
            s2eVar.hash = j3;
            m1eVar = s2eVar;
        } else {
            m1e m1eVar2 = new m1e();
            m1eVar2.peer = getMessagesController().n1(j2);
            m1eVar = m1eVar2;
            if (i == 0) {
                m1eVar2.limit = 20;
                m1eVar = m1eVar2;
            } else if (i == 1) {
                m1eVar2.limit = 100;
                uwe uweVar2 = (uwe) sp6Var.f(j);
                if (uweVar2 == null) {
                    uweVar2 = new uwe();
                }
                m1eVar2.offset_date = uweVar2.b;
                m1eVar2.offset_id = uweVar2.a;
                m1eVar2.offset_topic = (int) uweVar2.c;
                m1eVar = m1eVar2;
                if (z21.a) {
                    StringBuilder sb2 = new StringBuilder("offset_date=");
                    sb2.append(uweVar2.b);
                    sb2.append(" offset_id=");
                    sb2.append(uweVar2.a);
                    sb2.append(" offset_topic=");
                    nu8.r(uweVar2.c, sb2);
                    m1eVar = m1eVar2;
                }
            }
        }
        getConnectionsManager().sendRequest(m1eVar, new RequestDelegate() { // from class: owe
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                final sp6 sp6Var2 = new sp6();
                boolean z2 = tLObject instanceof cgd;
                final wwe wweVar = wwe.this;
                final long j6 = j;
                final byte b = i;
                int i3 = 0;
                if (z2) {
                    final cgd cgdVar = (cgd) tLObject;
                    while (i3 < cgdVar.messages.size()) {
                        sp6Var2.k(cgdVar.messages.get(i3).id, cgdVar.messages.get(i3));
                        i3++;
                    }
                    final byte b2 = 0;
                    nm.h3(new Runnable() { // from class: qwe
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b2;
                            agd agdVar = cgdVar;
                            switch (b3) {
                                case 0:
                                    cgd cgdVar2 = (cgd) agdVar;
                                    wwe wweVar2 = wweVar;
                                    wweVar2.getMessagesStorage().s1(cgdVar2.users, cgdVar2.chats, true, true);
                                    wweVar2.getMessagesController().o4(cgdVar2.users, false);
                                    wweVar2.getMessagesController().h4(cgdVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = wweVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = lt4.l(cgdVar2.dialogs);
                                    int size = cgdVar2.dialogs.size();
                                    sp6 sp6Var3 = sp6Var2;
                                    byte b4 = b;
                                    wweVar2.v(j7, l, sp6Var3, false, b4, size);
                                    wweVar2.z(j7, true);
                                    wweVar2.getMessagesStorage().I1(wweVar2.getConnectionsManager().getCurrentTime(), -j7, (List) wweVar2.a.f(j7), true);
                                    wweVar2.getMessagesStorage().p1(cgdVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!cgdVar2.dialogs.isEmpty() && b4 == 1) {
                                        soc socVar = (soc) h50.g(1, cgdVar2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) sp6Var3.f(socVar.top_message);
                                        wweVar2.y(socVar.top_message, message2 != null ? message2.date : 0, j7, gj3.n(socVar.peer));
                                        break;
                                    } else if (wweVar2.m(j7) == null || wweVar2.m(j7).size() < cgdVar2.dialogs.size()) {
                                        wweVar2.b(j7);
                                        wweVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    egd egdVar = (egd) agdVar;
                                    wwe wweVar3 = wweVar;
                                    wweVar3.getMessagesStorage().s1(egdVar.users, egdVar.chats, true, true);
                                    wweVar3.getMessagesController().o4(egdVar.users, false);
                                    wweVar3.getMessagesController().h4(egdVar.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = wweVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = lt4.l(egdVar.dialogs);
                                    int i4 = egdVar.count;
                                    sp6 sp6Var4 = sp6Var2;
                                    byte b5 = b;
                                    wweVar3.v(j8, l2, sp6Var4, false, b5, i4);
                                    wweVar3.z(j8, true);
                                    wweVar3.getMessagesStorage().I1(wweVar3.getConnectionsManager().getCurrentTime(), -j8, (List) wweVar3.a.f(j8), true);
                                    wweVar3.getMessagesStorage().p1(egdVar.messages, false, true, false, 0, false, 0, 0L);
                                    if (!egdVar.dialogs.isEmpty() && b5 == 1) {
                                        soc socVar2 = (soc) h50.g(1, egdVar.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) sp6Var4.f(socVar2.top_message);
                                        wweVar3.y(socVar2.top_message, message3 != null ? message3.date : 0, j8, gj3.n(socVar2.peer));
                                        break;
                                    } else if (wweVar3.m(j8) == null || wweVar3.m(j8).size() < egdVar.count) {
                                        wweVar3.b(j8);
                                        wweVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof egd) {
                    final egd egdVar = (egd) tLObject;
                    while (i3 < egdVar.messages.size()) {
                        sp6Var2.k(egdVar.messages.get(i3).id, egdVar.messages.get(i3));
                        i3++;
                    }
                    final byte b3 = 1;
                    nm.h3(new Runnable() { // from class: qwe
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b32 = b3;
                            agd agdVar = egdVar;
                            switch (b32) {
                                case 0:
                                    cgd cgdVar2 = (cgd) agdVar;
                                    wwe wweVar2 = wweVar;
                                    wweVar2.getMessagesStorage().s1(cgdVar2.users, cgdVar2.chats, true, true);
                                    wweVar2.getMessagesController().o4(cgdVar2.users, false);
                                    wweVar2.getMessagesController().h4(cgdVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray2 = wweVar2.c;
                                    long j7 = j6;
                                    longSparseIntArray2.put(j7, 0);
                                    ArrayList l = lt4.l(cgdVar2.dialogs);
                                    int size = cgdVar2.dialogs.size();
                                    sp6 sp6Var3 = sp6Var2;
                                    byte b4 = b;
                                    wweVar2.v(j7, l, sp6Var3, false, b4, size);
                                    wweVar2.z(j7, true);
                                    wweVar2.getMessagesStorage().I1(wweVar2.getConnectionsManager().getCurrentTime(), -j7, (List) wweVar2.a.f(j7), true);
                                    wweVar2.getMessagesStorage().p1(cgdVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!cgdVar2.dialogs.isEmpty() && b4 == 1) {
                                        soc socVar = (soc) h50.g(1, cgdVar2.dialogs);
                                        TLRPC.Message message2 = (TLRPC.Message) sp6Var3.f(socVar.top_message);
                                        wweVar2.y(socVar.top_message, message2 != null ? message2.date : 0, j7, gj3.n(socVar.peer));
                                        break;
                                    } else if (wweVar2.m(j7) == null || wweVar2.m(j7).size() < cgdVar2.dialogs.size()) {
                                        wweVar2.b(j7);
                                        wweVar2.p(j7);
                                        break;
                                    }
                                    break;
                                default:
                                    egd egdVar2 = (egd) agdVar;
                                    wwe wweVar3 = wweVar;
                                    wweVar3.getMessagesStorage().s1(egdVar2.users, egdVar2.chats, true, true);
                                    wweVar3.getMessagesController().o4(egdVar2.users, false);
                                    wweVar3.getMessagesController().h4(egdVar2.chats, false);
                                    LongSparseIntArray longSparseIntArray3 = wweVar3.c;
                                    long j8 = j6;
                                    longSparseIntArray3.put(j8, 0);
                                    ArrayList l2 = lt4.l(egdVar2.dialogs);
                                    int i4 = egdVar2.count;
                                    sp6 sp6Var4 = sp6Var2;
                                    byte b5 = b;
                                    wweVar3.v(j8, l2, sp6Var4, false, b5, i4);
                                    wweVar3.z(j8, true);
                                    wweVar3.getMessagesStorage().I1(wweVar3.getConnectionsManager().getCurrentTime(), -j8, (List) wweVar3.a.f(j8), true);
                                    wweVar3.getMessagesStorage().p1(egdVar2.messages, false, true, false, 0, false, 0, 0L);
                                    if (!egdVar2.dialogs.isEmpty() && b5 == 1) {
                                        soc socVar2 = (soc) h50.g(1, egdVar2.dialogs);
                                        TLRPC.Message message3 = (TLRPC.Message) sp6Var4.f(socVar2.top_message);
                                        wweVar3.y(socVar2.top_message, message3 != null ? message3.date : 0, j8, gj3.n(socVar2.peer));
                                        break;
                                    } else if (wweVar3.m(j8) == null || wweVar3.m(j8).size() < egdVar2.count) {
                                        wweVar3.b(j8);
                                        wweVar3.p(j8);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (tLObject instanceof dgd) {
                    nm.h3(new l3a(wweVar, j6, (dgd) tLObject, (byte) 12));
                    return;
                }
                if (!(tLObject instanceof ued)) {
                    nm.h3(new kwe(wweVar, j6, (byte) 0));
                    return;
                }
                final ued uedVar = (ued) tLObject;
                while (i3 < uedVar.messages.size()) {
                    sp6Var2.k(uedVar.messages.get(i3).id, uedVar.messages.get(i3));
                    i3++;
                }
                nm.h3(new Runnable() { // from class: jwe
                    @Override // java.lang.Runnable
                    public final void run() {
                        wwe wweVar2 = wwe.this;
                        sp6 sp6Var3 = wweVar2.a;
                        cn7 messagesStorage2 = wweVar2.getMessagesStorage();
                        ued uedVar2 = uedVar;
                        messagesStorage2.s1(uedVar2.users, uedVar2.chats, true, true);
                        wweVar2.getMessagesController().o4(uedVar2.users, false);
                        wweVar2.getMessagesController().h4(uedVar2.chats, false);
                        LongSparseIntArray longSparseIntArray2 = wweVar2.c;
                        long j7 = j6;
                        longSparseIntArray2.put(j7, 0);
                        ued uedVar3 = uedVar;
                        ArrayList<Long> arrayList = uedVar3.top_icons;
                        if (arrayList != null) {
                            wweVar2.f.k(j7, arrayList);
                            wweVar2.h.put(j7, System.currentTimeMillis());
                        }
                        byte b4 = b;
                        if (b4 == 0 && uedVar3.count == 0 && uedVar3.topics.isEmpty()) {
                            sp6Var3.l(j7);
                            wweVar2.b.l(j7);
                        }
                        ArrayList<TLRPC.TL_forumTopic> arrayList2 = uedVar3.topics;
                        int i4 = uedVar2.count;
                        sp6 sp6Var4 = sp6Var2;
                        wweVar2.v(j7, arrayList2, sp6Var4, false, b4, i4);
                        wweVar2.z(j7, true);
                        wweVar2.getMessagesStorage().I1(wweVar2.getConnectionsManager().getCurrentTime(), -j7, (List) sp6Var3.f(j7), true);
                        wweVar2.getMessagesStorage().p1(uedVar3.messages, false, true, false, 0, false, 0, 0L);
                        if (!uedVar3.topics.isEmpty() && b4 == 1) {
                            TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) h50.g(1, uedVar3.topics);
                            TLRPC.Message message2 = (TLRPC.Message) sp6Var4.f(tL_forumTopic2.top_message);
                            wweVar2.y(tL_forumTopic2.top_message, message2 != null ? message2.date : 0, j7, tL_forumTopic2.id);
                        } else if (wweVar2.m(j7) == null || wweVar2.m(j7).size() < uedVar3.count) {
                            wweVar2.b(j7);
                            wweVar2.p(j7);
                        }
                    }
                });
            }
        });
    }

    public final void p(long j) {
        o(1, j, false);
    }

    public final void r(long j, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        sp6 sp6Var = this.a;
        sp6 sp6Var2 = this.b;
        long j2 = -j;
        sp6 sp6Var3 = (sp6) sp6Var2.f(j2);
        if (g(j2, tL_forumTopic.id) != null) {
            return;
        }
        if (sp6Var3 == null) {
            sp6Var3 = new sp6();
            sp6Var2.k(j2, sp6Var3);
        }
        ArrayList arrayList = (ArrayList) sp6Var.f(j2);
        if (arrayList == null) {
            arrayList = zt6.s(sp6Var, j2);
        }
        sp6Var3.k(tL_forumTopic.id, tL_forumTopic);
        arrayList.add(tL_forumTopic);
        if (z) {
            getMessagesStorage().I1(getConnectionsManager().getCurrentTime(), j, Collections.singletonList(tL_forumTopic), false);
        }
        z(j2, true);
    }

    public final void s(long j, oxc oxcVar) {
        int i;
        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
        tL_forumTopic.id = oxcVar.topic_id;
        int i2 = oxcVar.flags;
        if ((i2 & 1) != 0) {
            tL_forumTopic.title = oxcVar.title;
            i = 1;
        } else {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            tL_forumTopic.icon_emoji_id = oxcVar.icon_emoji_id;
            i |= 2;
        }
        if ((i2 & 4) != 0) {
            tL_forumTopic.closed = oxcVar.closed;
            i |= 8;
        }
        if ((i2 & 8) != 0) {
            tL_forumTopic.hidden = oxcVar.hidden;
            i |= 32;
        }
        if (i == 0) {
            return;
        }
        E(j, tL_forumTopic, i);
        getMessagesStorage().n2(j, tL_forumTopic, i);
    }

    public final void t(long j, long j2) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(bn7.a(-j, j2));
        nm.h3(new lne((Object) this, (Object) arrayList, (byte) 7));
    }

    public final void u(long j, int i, boolean z, e eVar) {
        e7e e7eVar = new e7e();
        e7eVar.peer = getMessagesController().n1(-j);
        e7eVar.topic_id = i;
        e7eVar.pinned = z;
        ArrayList h = h(j);
        ArrayList arrayList = new ArrayList(h);
        arrayList.remove(Integer.valueOf(i));
        if (z) {
            arrayList.add(0, Integer.valueOf(i));
        }
        a(j, arrayList, true);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(e7eVar, new wu0((Object) this, (Object) eVar, j, (Object) h, (byte) 8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0266, code lost:
    
        if (r29 != 3) goto L122;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(long j, ArrayList arrayList, sp6 sp6Var, boolean z, int i, int i2) {
        sp6 sp6Var2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        ArrayList arrayList4;
        ?? r1;
        sp6 sp6Var3;
        String str;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList5 = arrayList;
        sp6 sp6Var4 = sp6Var;
        LongSparseIntArray longSparseIntArray = this.d;
        sp6 sp6Var5 = this.b;
        sp6 sp6Var6 = this.a;
        String str2 = "topics_end_reached_";
        if (i == 3 && getMessagesController().F2(-j)) {
            getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
            sp6Var6.l(j);
            sp6Var5.l(j);
            longSparseIntArray.delete(j);
            b(j);
        }
        if (z21.a) {
            StringBuilder sb = new StringBuilder("processTopics=new_topics_size=");
            sb.append(arrayList5 == null ? 0 : arrayList5.size());
            sb.append(" fromCache=");
            sb.append(z);
            sb.append(" load_type=");
            sb.append(i);
            sb.append(" totalCount=");
            sb.append(i2);
            ug4.b(sb.toString());
        }
        ArrayList arrayList6 = (ArrayList) sp6Var6.f(j);
        sp6 sp6Var7 = (sp6) sp6Var5.f(j);
        if (arrayList6 == null) {
            arrayList6 = zt6.s(sp6Var6, j);
        }
        if (sp6Var7 == null) {
            sp6Var7 = new sp6();
            sp6Var5.k(j, sp6Var7);
        }
        if (arrayList5 != null) {
            int i6 = 0;
            ArrayList arrayList7 = null;
            ArrayList arrayList8 = null;
            z2 = false;
            while (i6 < arrayList5.size()) {
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) arrayList5.get(i6);
                if (tL_forumTopic2 instanceof TLRPC.TL_forumTopicDeleted) {
                    ArrayList arrayList9 = arrayList7 == null ? new ArrayList() : arrayList7;
                    sp6Var3 = sp6Var6;
                    str = str2;
                    arrayList9.add(Long.valueOf(tL_forumTopic2.id));
                    arrayList7 = arrayList9;
                } else {
                    sp6Var3 = sp6Var6;
                    str = str2;
                    if (!sp6Var7.d(tL_forumTopic2.id)) {
                        if (sp6Var4 != null) {
                            tL_forumTopic2.topMessage = (TLRPC.Message) sp6Var4.f(tL_forumTopic2.top_message);
                            tL_forumTopic2.topicStartMessage = (TLRPC.Message) sp6Var4.f(tL_forumTopic2.id);
                        }
                        if (tL_forumTopic2.topMessage == null && !tL_forumTopic2.isShort) {
                            ArrayList arrayList10 = arrayList8 == null ? new ArrayList() : arrayList8;
                            arrayList10.add(tL_forumTopic2);
                            arrayList8 = arrayList10;
                        }
                        if (tL_forumTopic2.topicStartMessage == null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_forumTopic2.topicStartMessage = tL_message;
                            tL_message.message = "";
                            tL_message.id = tL_forumTopic2.id;
                            tL_message.peer_id = getMessagesController().C1(-j);
                            tL_forumTopic2.topicStartMessage.action = new qhc();
                            tL_forumTopic2.topicStartMessage.action.title = tL_forumTopic2.title;
                        }
                        arrayList6.add(tL_forumTopic2);
                        sp6Var7.k(tL_forumTopic2.id, tL_forumTopic2);
                        this.e.k(q(tL_forumTopic2.top_message, j), tL_forumTopic2);
                        i4 = i6;
                    } else if (!tL_forumTopic2.isShort && (tL_forumTopic = (TLRPC.TL_forumTopic) sp6Var7.f(tL_forumTopic2.id)) != null) {
                        boolean z3 = tL_forumTopic.closed;
                        boolean z4 = tL_forumTopic2.closed;
                        if (z3 != z4) {
                            tL_forumTopic.closed = z4;
                            getMessagesStorage().n2(-j, tL_forumTopic2, 8);
                            z2 = true;
                        }
                        if (!z) {
                            boolean z5 = tL_forumTopic.pinned;
                            boolean z6 = tL_forumTopic2.pinned;
                            if (z5 != z6) {
                                tL_forumTopic.pinned = z6;
                                z2 = true;
                            }
                        }
                        if (!z) {
                            if (TextUtils.equals(tL_forumTopic.title, tL_forumTopic2.title)) {
                                i3 = 0;
                            } else {
                                tL_forumTopic.title = tL_forumTopic2.title;
                                i3 = 1;
                            }
                            long j2 = tL_forumTopic.icon_emoji_id;
                            int i7 = i3;
                            i4 = i6;
                            long j3 = tL_forumTopic2.icon_emoji_id;
                            if (j2 == j3 && tL_forumTopic.icon_color == tL_forumTopic2.icon_color) {
                                i5 = i7;
                            } else {
                                tL_forumTopic.icon_emoji_id = j3;
                                tL_forumTopic.icon_color = tL_forumTopic2.icon_color;
                                i5 = i7 | 2;
                            }
                            boolean z7 = tL_forumTopic.hidden;
                            boolean z8 = tL_forumTopic2.hidden;
                            if (z7 != z8) {
                                tL_forumTopic.hidden = z8;
                                i5 |= 32;
                            }
                            if (i5 != 0) {
                                getMessagesStorage().n2(-j, tL_forumTopic2, i5);
                            } else {
                                i6 = i4 + 1;
                                arrayList5 = arrayList;
                                sp6Var4 = sp6Var;
                                sp6Var6 = sp6Var3;
                                str2 = str;
                            }
                        }
                    }
                    z2 = true;
                    i6 = i4 + 1;
                    arrayList5 = arrayList;
                    sp6Var4 = sp6Var;
                    sp6Var6 = sp6Var3;
                    str2 = str;
                }
                i4 = i6;
                i6 = i4 + 1;
                arrayList5 = arrayList;
                sp6Var4 = sp6Var;
                sp6Var6 = sp6Var3;
                str2 = str;
            }
            sp6Var2 = sp6Var6;
            arrayList2 = arrayList7;
            arrayList3 = arrayList8;
        } else {
            sp6Var2 = sp6Var6;
            arrayList2 = null;
            arrayList3 = null;
            z2 = false;
        }
        String str3 = str2;
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList6.size(); i9++) {
            TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) arrayList6.get(i9);
            if (tL_forumTopic3 != null && tL_forumTopic3.pinned) {
                int i10 = i8 + 1;
                if (tL_forumTopic3.pinnedOrder != i8) {
                    tL_forumTopic3.pinnedOrder = i8;
                    i8 = i10;
                    z2 = true;
                } else {
                    i8 = i10;
                }
            }
        }
        if (arrayList2 == null || i != 2) {
            arrayList4 = arrayList6;
        } else {
            for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                int i12 = 0;
                while (true) {
                    if (i12 >= arrayList6.size()) {
                        break;
                    }
                    if (((TLRPC.TL_forumTopic) arrayList6.get(i12)).id == ((Long) arrayList2.get(i11)).longValue()) {
                        arrayList6.remove(i12);
                        break;
                    }
                    i12++;
                }
            }
            cn7 messagesStorage = getMessagesStorage();
            arrayList4 = arrayList6;
            messagesStorage.a.b(new im7(messagesStorage, arrayList2, j, (byte) 5));
        }
        if (arrayList3 == null || i == 2) {
            if (i != 0 || z) {
                r1 = 1;
                r1 = 1;
                if (i != 1) {
                }
            } else {
                r1 = 1;
            }
            if (arrayList4.size() >= i2 && i2 >= 0 && !f(j)) {
                longSparseIntArray.put(j, r1);
                getUserConfig().j().edit().putBoolean(str3 + j, r1).apply();
                z2 = true;
            }
        } else {
            w(j, arrayList3, null);
        }
        if (sp6Var7.m() > arrayList4.size()) {
            ug4.d("[TopicsController]: cache desynchronization");
            HashSet hashSet = new HashSet(sp6Var7.m());
            for (int i13 = 0; i13 < sp6Var7.m(); i13++) {
                hashSet.add(Long.valueOf(sp6Var7.j(i13)));
            }
            int size = arrayList4.size();
            int i14 = 0;
            while (i14 < size) {
                Object obj = arrayList4.get(i14);
                i14++;
                if (((TLRPC.TL_forumTopic) obj) != null) {
                    hashSet.remove(Long.valueOf(r6.id));
                }
            }
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                sp6Var7.l(((Long) it.next()).longValue());
            }
            z2 = true;
        }
        if (z2) {
            z(j, false);
        }
        getNotificationCenter().k(ex7.z5, Long.valueOf(j), Boolean.TRUE);
        if ((i == 0 || (i == 0 && !z)) && z && ((ArrayList) sp6Var2.f(j)).isEmpty()) {
            nm.h3(new kwe(this, j, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w(long j, ArrayList arrayList, p50 p50Var) {
        n1e n1eVar;
        long j2 = -j;
        boolean F2 = getMessagesController().F2(j2);
        HashSet hashSet = new HashSet();
        int i = 0;
        if (F2) {
            t2e t2eVar = new t2e();
            while (i < arrayList.size()) {
                long n = gj3.n(((TLRPC.TL_forumTopic) arrayList.get(i)).from_id);
                hashSet.add(Long.valueOf(n));
                t2eVar.ids.add(getMessagesController().n1(n));
                i++;
            }
            t2eVar.parent_peer = getMessagesController().n1(j2);
            n1eVar = t2eVar;
        } else {
            n1e n1eVar2 = new n1e();
            while (i < arrayList.size()) {
                i = zt6.g(((TLRPC.TL_forumTopic) arrayList.get(i)).id, i, 1, n1eVar2.topics);
            }
            n1eVar2.peer = getMessagesController().n1(j2);
            n1eVar = n1eVar2;
        }
        getConnectionsManager().sendRequest(n1eVar, new ju0((Object) this, F2, j, (Object) hashSet, (Object) p50Var, (byte) 5));
    }

    public final void x(ArrayList arrayList, long j) {
        l4e l4eVar = new l4e();
        l4eVar.order = new ArrayList<>();
        l4eVar.peer = getMessagesController().n1(-j);
        l4eVar.order.addAll(arrayList);
        l4eVar.force = true;
        a(j, arrayList, false);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(l4eVar, null);
    }

    public final void y(int i, int i2, long j, long j2) {
        uwe uweVar = new uwe();
        uweVar.a = i;
        uweVar.b = i2;
        uweVar.c = j2;
        this.s.k(j, uweVar);
    }

    public final void z(long j, boolean z) {
        ArrayList arrayList = (ArrayList) this.a.f(j);
        if (arrayList != null) {
            if (this.r.get(j, 0) > 0) {
                Collections.sort(arrayList, new k3a((byte) 27));
            }
            if (z) {
                getNotificationCenter().k(ex7.z5, Long.valueOf(j), Boolean.TRUE);
            }
        }
    }
}
