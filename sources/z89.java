// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z89 {
    public static volatile z89[] g = new z89[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public boolean e;
    public boolean f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public z89(int i) {
        this.a = i;
    }

    public static z89 f(int i) {
        z89 z89Var;
        z89 z89Var2 = g[i];
        if (z89Var2 != null) {
            return z89Var2;
        }
        synchronized (h[i]) {
            z89Var = g[i];
            if (z89Var == null) {
                z89[] z89VarArr = g;
                z89 z89Var3 = new z89(i);
                z89VarArr[i] = z89Var3;
                z89Var = z89Var3;
            }
        }
        return z89Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        y89 y89Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                y89Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            y89Var = (y89) obj;
            if (TextUtils.equals(str, y89Var.b)) {
                break;
            }
        }
        if (y89Var != null) {
            arrayList.remove(y89Var);
            ru7.f(this.a).k(ru7.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final y89 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y89 y89Var = (y89) obj;
            if (y89Var.a == j) {
                return y89Var;
            }
        }
        return null;
    }

    public final y89 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y89 y89Var = (y89) obj;
            if (TextUtils.equals(str, y89Var.b)) {
                return y89Var;
            }
        }
        return null;
    }

    public final ArrayList e() {
        ArrayList arrayList = this.d;
        arrayList.clear();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.b;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            if (!g(((y89) arrayList2.get(i)).b)) {
                arrayList.add((y89) arrayList2.get(i));
            }
            i++;
        }
    }

    public final void h() {
        i(null, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b0, code lost:
    
        throw new java.lang.NumberFormatException("Too large for unsigned long: ".concat(r11.toString()));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Runnable runnable, boolean z) {
        long j;
        TLRPC.Message message;
        if (this.e || this.f) {
            return;
        }
        int i = 1;
        this.e = true;
        int i2 = this.a;
        if (z) {
            zk7 a0 = zk7.a0(i2);
            a0.a.b(new rf7((Object) this, (Object) a0, djc.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLRPC.TL_messages_getQuickReplies tL_messages_getQuickReplies = new TLRPC.TL_messages_getQuickReplies();
        tL_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_getQuickReplies, new z65(this, (byte) 24));
                return;
            }
            y89 y89Var = (y89) arrayList.get(i4);
            long r = rx6.r(tL_messages_getQuickReplies.hash, y89Var.a);
            tL_messages_getQuickReplies.hash = r;
            String str = y89Var.b;
            if (str == null) {
                j = 0;
            } else {
                int i5 = 16;
                String substring = Utilities.a(str).substring(i3, 16);
                int length = substring.length();
                if (length == 0) {
                    throw new NumberFormatException("empty string");
                }
                int i6 = (substring.charAt(i3) != '+' || length <= i) ? i3 : i;
                long j2 = 0;
                while (i6 < length) {
                    int digit = Character.digit(substring.charAt(i6), i5);
                    if (digit == -1) {
                        throw new NumberFormatException(substring.toString());
                    }
                    if (j2 < 0 || j2 > 1152921504606846975L || (j2 == 1152921504606846975L && digit > 15)) {
                        break loop0;
                    }
                    j2 = (j2 << 4) + digit;
                    i6++;
                    length = length;
                    i5 = 16;
                }
                j = j2;
            }
            long r2 = rx6.r(r, j);
            tL_messages_getQuickReplies.hash = r2;
            long r3 = rx6.r(r2, y89Var.e == null ? 0L : r0.f1());
            tL_messages_getQuickReplies.hash = r3;
            ca7 ca7Var = y89Var.e;
            if (ca7Var == null || (message = ca7Var.k) == null || (message.flags & 32768) == 0) {
                tL_messages_getQuickReplies.hash = rx6.r(r3, 0L);
            } else {
                tL_messages_getQuickReplies.hash = rx6.r(r3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new p96((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 26));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: w89
                public final /* synthetic */ z89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    y89 y89Var;
                    byte b3 = b2;
                    z89 z89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = z89Var.a;
                            y89 c = z89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                z89Var.b.remove(c);
                                z89Var.a(c.b);
                                int i3 = c.a;
                                zk7 a0 = zk7.a0(i2);
                                a0.a.b(new qi7(a0, i3, (byte) 5));
                                z89Var.l();
                                ru7.f(i2).k(ru7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            z89 z89Var2 = this.b;
                            int i4 = z89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            y89 c2 = z89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    z89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ca7 ca7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(ca7Var != null ? ca7Var.f1() : c2.d)) && c2.e != null) {
                                    z89Var2.l();
                                    ru7.f(i4).k(ru7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = djc.h(i4).e();
                                    zk7 a02 = zk7.a0(i4);
                                    a02.a.b(new x89(z89Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = z89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        y89Var = null;
                                    } else if (((y89) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        y89Var = (y89) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (y89Var == null) {
                                    y89Var = new y89();
                                }
                                y89Var.a = tL_quickReply.shortcut_id;
                                y89Var.b = tL_quickReply.shortcut;
                                y89Var.f = tL_quickReply.count;
                                y89Var.c = i5;
                                y89Var.d = tL_quickReply.top_message;
                                ca7 ca7Var2 = y89Var.e;
                                if (ca7Var2 != null && ca7Var2.f1() != tL_quickReply.top_message) {
                                    y89Var.e = null;
                                }
                                arrayList3.add(y89Var);
                                z89Var.a(y89Var.b);
                            }
                            z89Var.l();
                            ru7.f(z89Var.a).k(ru7.H1, new Object[0]);
                            break;
                        default:
                            z89 z89Var3 = this.b;
                            ArrayList arrayList5 = z89Var3.b;
                            int i7 = z89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            y89 c3 = z89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ca7 ca7Var3 = c3.e;
                                if (ca7Var3 != null && ca7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = djc.h(i7).e();
                                    zk7 a03 = zk7.a0(i7);
                                    a03.a.b(new x89(z89Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                y89 y89Var2 = new y89();
                                y89Var2.a = tL_quickReply2.shortcut_id;
                                y89Var2.b = tL_quickReply2.shortcut;
                                y89Var2.f = tL_quickReply2.count;
                                y89Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((y89) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(y89Var2);
                                z89Var3.a(y89Var2.b);
                            }
                            z89Var3.l();
                            ru7.f(i7).k(ru7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: w89
                public final /* synthetic */ z89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    y89 y89Var;
                    byte b32 = b3;
                    z89 z89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = z89Var.a;
                            y89 c = z89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                z89Var.b.remove(c);
                                z89Var.a(c.b);
                                int i3 = c.a;
                                zk7 a0 = zk7.a0(i2);
                                a0.a.b(new qi7(a0, i3, (byte) 5));
                                z89Var.l();
                                ru7.f(i2).k(ru7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            z89 z89Var2 = this.b;
                            int i4 = z89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            y89 c2 = z89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    z89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ca7 ca7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(ca7Var != null ? ca7Var.f1() : c2.d)) && c2.e != null) {
                                    z89Var2.l();
                                    ru7.f(i4).k(ru7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = djc.h(i4).e();
                                    zk7 a02 = zk7.a0(i4);
                                    a02.a.b(new x89(z89Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = z89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        y89Var = null;
                                    } else if (((y89) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        y89Var = (y89) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (y89Var == null) {
                                    y89Var = new y89();
                                }
                                y89Var.a = tL_quickReply.shortcut_id;
                                y89Var.b = tL_quickReply.shortcut;
                                y89Var.f = tL_quickReply.count;
                                y89Var.c = i5;
                                y89Var.d = tL_quickReply.top_message;
                                ca7 ca7Var2 = y89Var.e;
                                if (ca7Var2 != null && ca7Var2.f1() != tL_quickReply.top_message) {
                                    y89Var.e = null;
                                }
                                arrayList3.add(y89Var);
                                z89Var.a(y89Var.b);
                            }
                            z89Var.l();
                            ru7.f(z89Var.a).k(ru7.H1, new Object[0]);
                            break;
                        default:
                            z89 z89Var3 = this.b;
                            ArrayList arrayList5 = z89Var3.b;
                            int i7 = z89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            y89 c3 = z89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ca7 ca7Var3 = c3.e;
                                if (ca7Var3 != null && ca7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = djc.h(i7).e();
                                    zk7 a03 = zk7.a0(i7);
                                    a03.a.b(new x89(z89Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                y89 y89Var2 = new y89();
                                y89Var2.a = tL_quickReply2.shortcut_id;
                                y89Var2.b = tL_quickReply2.shortcut;
                                y89Var2.f = tL_quickReply2.count;
                                y89Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((y89) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(y89Var2);
                                z89Var3.a(y89Var2.b);
                            }
                            z89Var3.l();
                            ru7.f(i7).k(ru7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: w89
                public final /* synthetic */ z89 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    y89 y89Var;
                    byte b32 = b4;
                    z89 z89Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = z89Var.a;
                            y89 c = z89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                z89Var.b.remove(c);
                                z89Var.a(c.b);
                                int i3 = c.a;
                                zk7 a0 = zk7.a0(i2);
                                a0.a.b(new qi7(a0, i3, (byte) 5));
                                z89Var.l();
                                ru7.f(i2).k(ru7.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            z89 z89Var2 = this.b;
                            int i4 = z89Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            y89 c2 = z89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    z89Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                ca7 ca7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(ca7Var != null ? ca7Var.f1() : c2.d)) && c2.e != null) {
                                    z89Var2.l();
                                    ru7.f(i4).k(ru7.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = djc.h(i4).e();
                                    zk7 a02 = zk7.a0(i4);
                                    a02.a.b(new x89(z89Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = z89Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        y89Var = null;
                                    } else if (((y89) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        y89Var = (y89) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (y89Var == null) {
                                    y89Var = new y89();
                                }
                                y89Var.a = tL_quickReply.shortcut_id;
                                y89Var.b = tL_quickReply.shortcut;
                                y89Var.f = tL_quickReply.count;
                                y89Var.c = i5;
                                y89Var.d = tL_quickReply.top_message;
                                ca7 ca7Var2 = y89Var.e;
                                if (ca7Var2 != null && ca7Var2.f1() != tL_quickReply.top_message) {
                                    y89Var.e = null;
                                }
                                arrayList3.add(y89Var);
                                z89Var.a(y89Var.b);
                            }
                            z89Var.l();
                            ru7.f(z89Var.a).k(ru7.H1, new Object[0]);
                            break;
                        default:
                            z89 z89Var3 = this.b;
                            ArrayList arrayList5 = z89Var3.b;
                            int i7 = z89Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            y89 c3 = z89Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                ca7 ca7Var3 = c3.e;
                                if (ca7Var3 != null && ca7Var3.f1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = djc.h(i7).e();
                                    zk7 a03 = zk7.a0(i7);
                                    a03.a.b(new x89(z89Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                y89 y89Var2 = new y89();
                                y89Var2.a = tL_quickReply2.shortcut_id;
                                y89Var2.b = tL_quickReply2.shortcut;
                                y89Var2.f = tL_quickReply2.count;
                                y89Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((y89) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(y89Var2);
                                z89Var3.a(y89Var2.b);
                            }
                            z89Var3.l();
                            ru7.f(i7).k(ru7.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: w89
            public final /* synthetic */ z89 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                y89 y89Var;
                byte b32 = b;
                z89 z89Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = z89Var.a;
                        y89 c = z89Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            z89Var.b.remove(c);
                            z89Var.a(c.b);
                            int i3 = c.a;
                            zk7 a0 = zk7.a0(i2);
                            a0.a.b(new qi7(a0, i3, (byte) 5));
                            z89Var.l();
                            ru7.f(i2).k(ru7.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        z89 z89Var2 = this.b;
                        int i4 = z89Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        y89 c2 = z89Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                z89Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            ca7 ca7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(ca7Var != null ? ca7Var.f1() : c2.d)) && c2.e != null) {
                                z89Var2.l();
                                ru7.f(i4).k(ru7.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = djc.h(i4).e();
                                zk7 a02 = zk7.a0(i4);
                                a02.a.b(new x89(z89Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = z89Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    y89Var = null;
                                } else if (((y89) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    y89Var = (y89) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (y89Var == null) {
                                y89Var = new y89();
                            }
                            y89Var.a = tL_quickReply.shortcut_id;
                            y89Var.b = tL_quickReply.shortcut;
                            y89Var.f = tL_quickReply.count;
                            y89Var.c = i5;
                            y89Var.d = tL_quickReply.top_message;
                            ca7 ca7Var2 = y89Var.e;
                            if (ca7Var2 != null && ca7Var2.f1() != tL_quickReply.top_message) {
                                y89Var.e = null;
                            }
                            arrayList3.add(y89Var);
                            z89Var.a(y89Var.b);
                        }
                        z89Var.l();
                        ru7.f(z89Var.a).k(ru7.H1, new Object[0]);
                        break;
                    default:
                        z89 z89Var3 = this.b;
                        ArrayList arrayList5 = z89Var3.b;
                        int i7 = z89Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        y89 c3 = z89Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            ca7 ca7Var3 = c3.e;
                            if (ca7Var3 != null && ca7Var3.f1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = djc.h(i7).e();
                                zk7 a03 = zk7.a0(i7);
                                a03.a.b(new x89(z89Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            y89 y89Var2 = new y89();
                            y89Var2.a = tL_quickReply2.shortcut_id;
                            y89Var2.b = tL_quickReply2.shortcut;
                            y89Var2.f = tL_quickReply2.count;
                            y89Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((y89) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(y89Var2);
                            z89Var3.a(y89Var2.b);
                        }
                        z89Var3.l();
                        ru7.f(i7).k(ru7.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        y89 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLRPC.TL_messages_editQuickReplyShortcut tL_messages_editQuickReplyShortcut = new TLRPC.TL_messages_editQuickReplyShortcut();
        tL_messages_editQuickReplyShortcut.shortcut_id = i;
        tL_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tL_messages_editQuickReplyShortcut, new vg2((byte) 7));
        l();
        ru7.f(i2).k(ru7.H1, new Object[0]);
    }

    public final void l() {
        zk7 a0 = zk7.a0(this.a);
        a0.a.b(new iz8(this, a0, (byte) 22));
    }
}
