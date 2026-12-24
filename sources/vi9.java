// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_editQuickReplyShortcut;
import org.telegram.tlgen.TLMethod_messages_getQuickReplies;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vi9 {
    public static volatile vi9[] g = new vi9[4];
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

    public vi9(int i) {
        this.a = i;
    }

    public static vi9 f(int i) {
        vi9 vi9Var;
        vi9 vi9Var2 = g[i];
        if (vi9Var2 != null) {
            return vi9Var2;
        }
        synchronized (h[i]) {
            vi9Var = g[i];
            if (vi9Var == null) {
                vi9[] vi9VarArr = g;
                vi9 vi9Var3 = new vi9(i);
                vi9VarArr[i] = vi9Var3;
                vi9Var = vi9Var3;
            }
        }
        return vi9Var;
    }

    public static boolean g(String str) {
        return "hello".equalsIgnoreCase(str) || "away".equalsIgnoreCase(str);
    }

    public final void a(String str) {
        ui9 ui9Var;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                ui9Var = null;
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            ui9Var = (ui9) obj;
            if (TextUtils.equals(str, ui9Var.b)) {
                break;
            }
        }
        if (ui9Var != null) {
            arrayList.remove(ui9Var);
            j38.f(this.a).k(j38.H1, new Object[0]);
        }
    }

    public final void b(Runnable runnable) {
        if (this.f) {
            runnable.run();
        } else {
            i(runnable, true);
        }
    }

    public final ui9 c(long j) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ui9 ui9Var = (ui9) obj;
            if (ui9Var.a == j) {
                return ui9Var;
            }
        }
        return null;
    }

    public final ui9 d(String str) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ui9 ui9Var = (ui9) obj;
            if (TextUtils.equals(str, ui9Var.b)) {
                return ui9Var;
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
            if (!g(((ui9) arrayList2.get(i)).b)) {
                arrayList.add((ui9) arrayList2.get(i));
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
            et7 a0 = et7.a0(i2);
            a0.a.b(new qn7((Object) this, (Object) a0, hwc.h(i2).e(), (Object) runnable, (byte) 29));
            return;
        }
        TLMethod_messages_getQuickReplies tLMethod_messages_getQuickReplies = new TLMethod_messages_getQuickReplies();
        tLMethod_messages_getQuickReplies.hash = 0L;
        int i3 = 0;
        int i4 = 0;
        loop0: while (true) {
            ArrayList arrayList = this.b;
            if (i4 >= arrayList.size()) {
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_getQuickReplies, new uk5(this, (byte) 22));
                return;
            }
            ui9 ui9Var = (ui9) arrayList.get(i4);
            long s = x57.s(tLMethod_messages_getQuickReplies.hash, ui9Var.a);
            tLMethod_messages_getQuickReplies.hash = s;
            String str = ui9Var.b;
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
            long s2 = x57.s(s, j);
            tLMethod_messages_getQuickReplies.hash = s2;
            long s3 = x57.s(s2, ui9Var.e == null ? 0L : r0.i1());
            tLMethod_messages_getQuickReplies.hash = s3;
            fi7 fi7Var = ui9Var.e;
            if (fi7Var == null || (message = fi7Var.k) == null || (message.flags & 32768) == 0) {
                tLMethod_messages_getQuickReplies.hash = x57.s(s3, 0L);
            } else {
                tLMethod_messages_getQuickReplies.hash = x57.s(s3, message.edit_date);
            }
            i4++;
            i = 1;
            i3 = 0;
        }
    }

    public final boolean j(final TLRPC.Update update, String str, int i) {
        final byte b = 1;
        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
            b(new dh6((Object) this, (Object) ((TL_update.TL_updateQuickReplyMessage) update).message, (Object) str, i, (byte) 24));
            return true;
        }
        if (update instanceof TL_update.TL_updateQuickReplies) {
            final byte b2 = 2;
            b(new Runnable(this) { // from class: si9
                public final /* synthetic */ vi9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ui9 ui9Var;
                    byte b3 = b2;
                    vi9 vi9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b3) {
                        case 0:
                            int i2 = vi9Var.a;
                            ui9 c = vi9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vi9Var.b.remove(c);
                                vi9Var.a(c.b);
                                int i3 = c.a;
                                et7 a0 = et7.a0(i2);
                                a0.a.b(new wq7(a0, i3, (byte) 5));
                                vi9Var.l();
                                j38.f(i2).k(j38.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            vi9 vi9Var2 = this.b;
                            int i4 = vi9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ui9 c2 = vi9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fi7 fi7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(fi7Var != null ? fi7Var.i1() : c2.d)) && c2.e != null) {
                                    vi9Var2.l();
                                    j38.f(i4).k(j38.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = hwc.h(i4).e();
                                    et7 a02 = et7.a0(i4);
                                    a02.a.b(new ti9(vi9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ui9Var = null;
                                    } else if (((ui9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ui9Var = (ui9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ui9Var == null) {
                                    ui9Var = new ui9();
                                }
                                ui9Var.a = tL_quickReply.shortcut_id;
                                ui9Var.b = tL_quickReply.shortcut;
                                ui9Var.f = tL_quickReply.count;
                                ui9Var.c = i5;
                                ui9Var.d = tL_quickReply.top_message;
                                fi7 fi7Var2 = ui9Var.e;
                                if (fi7Var2 != null && fi7Var2.i1() != tL_quickReply.top_message) {
                                    ui9Var.e = null;
                                }
                                arrayList3.add(ui9Var);
                                vi9Var.a(ui9Var.b);
                            }
                            vi9Var.l();
                            j38.f(vi9Var.a).k(j38.H1, new Object[0]);
                            break;
                        default:
                            vi9 vi9Var3 = this.b;
                            ArrayList arrayList5 = vi9Var3.b;
                            int i7 = vi9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ui9 c3 = vi9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fi7 fi7Var3 = c3.e;
                                if (fi7Var3 != null && fi7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = hwc.h(i7).e();
                                    et7 a03 = et7.a0(i7);
                                    a03.a.b(new ti9(vi9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ui9 ui9Var2 = new ui9();
                                ui9Var2.a = tL_quickReply2.shortcut_id;
                                ui9Var2.b = tL_quickReply2.shortcut;
                                ui9Var2.f = tL_quickReply2.count;
                                ui9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ui9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ui9Var2);
                                vi9Var3.a(ui9Var2.b);
                            }
                            vi9Var3.l();
                            j38.f(i7).k(j38.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (update instanceof TL_update.TL_updateNewQuickReply) {
            final byte b3 = 3;
            b(new Runnable(this) { // from class: si9
                public final /* synthetic */ vi9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ui9 ui9Var;
                    byte b32 = b3;
                    vi9 vi9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = vi9Var.a;
                            ui9 c = vi9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vi9Var.b.remove(c);
                                vi9Var.a(c.b);
                                int i3 = c.a;
                                et7 a0 = et7.a0(i2);
                                a0.a.b(new wq7(a0, i3, (byte) 5));
                                vi9Var.l();
                                j38.f(i2).k(j38.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            vi9 vi9Var2 = this.b;
                            int i4 = vi9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ui9 c2 = vi9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fi7 fi7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(fi7Var != null ? fi7Var.i1() : c2.d)) && c2.e != null) {
                                    vi9Var2.l();
                                    j38.f(i4).k(j38.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = hwc.h(i4).e();
                                    et7 a02 = et7.a0(i4);
                                    a02.a.b(new ti9(vi9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ui9Var = null;
                                    } else if (((ui9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ui9Var = (ui9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ui9Var == null) {
                                    ui9Var = new ui9();
                                }
                                ui9Var.a = tL_quickReply.shortcut_id;
                                ui9Var.b = tL_quickReply.shortcut;
                                ui9Var.f = tL_quickReply.count;
                                ui9Var.c = i5;
                                ui9Var.d = tL_quickReply.top_message;
                                fi7 fi7Var2 = ui9Var.e;
                                if (fi7Var2 != null && fi7Var2.i1() != tL_quickReply.top_message) {
                                    ui9Var.e = null;
                                }
                                arrayList3.add(ui9Var);
                                vi9Var.a(ui9Var.b);
                            }
                            vi9Var.l();
                            j38.f(vi9Var.a).k(j38.H1, new Object[0]);
                            break;
                        default:
                            vi9 vi9Var3 = this.b;
                            ArrayList arrayList5 = vi9Var3.b;
                            int i7 = vi9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ui9 c3 = vi9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fi7 fi7Var3 = c3.e;
                                if (fi7Var3 != null && fi7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = hwc.h(i7).e();
                                    et7 a03 = et7.a0(i7);
                                    a03.a.b(new ti9(vi9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ui9 ui9Var2 = new ui9();
                                ui9Var2.a = tL_quickReply2.shortcut_id;
                                ui9Var2.b = tL_quickReply2.shortcut;
                                ui9Var2.f = tL_quickReply2.count;
                                ui9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ui9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ui9Var2);
                                vi9Var3.a(ui9Var2.b);
                            }
                            vi9Var3.l();
                            j38.f(i7).k(j38.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        final byte b4 = 0;
        if (update instanceof TL_update.TL_updateDeleteQuickReply) {
            b(new Runnable(this) { // from class: si9
                public final /* synthetic */ vi9 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ui9 ui9Var;
                    byte b32 = b4;
                    vi9 vi9Var = this.b;
                    TLRPC.Update update2 = update;
                    switch (b32) {
                        case 0:
                            int i2 = vi9Var.a;
                            ui9 c = vi9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                            if (c != null) {
                                vi9Var.b.remove(c);
                                vi9Var.a(c.b);
                                int i3 = c.a;
                                et7 a0 = et7.a0(i2);
                                a0.a.b(new wq7(a0, i3, (byte) 5));
                                vi9Var.l();
                                j38.f(i2).k(j38.H1, new Object[0]);
                                break;
                            }
                            break;
                        case 1:
                            vi9 vi9Var2 = this.b;
                            int i4 = vi9Var2.a;
                            TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                            ui9 c2 = vi9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                            if (c2 != null) {
                                int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                                c2.f = size;
                                if (size <= 0) {
                                    vi9Var2.b.remove(c2);
                                }
                                ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                                fi7 fi7Var = c2.e;
                                if (!arrayList.contains(Integer.valueOf(fi7Var != null ? fi7Var.i1() : c2.d)) && c2.e != null) {
                                    vi9Var2.l();
                                    j38.f(i4).k(j38.H1, new Object[0]);
                                    break;
                                } else {
                                    c2.e = null;
                                    long e = hwc.h(i4).e();
                                    et7 a02 = et7.a0(i4);
                                    a02.a.b(new ti9(vi9Var2, a02, c2, e, (byte) 0));
                                    break;
                                }
                            }
                            break;
                        case 2:
                            ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                            ArrayList arrayList3 = vi9Var.b;
                            ArrayList arrayList4 = new ArrayList(arrayList3);
                            arrayList3.clear();
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= arrayList4.size()) {
                                        ui9Var = null;
                                    } else if (((ui9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                        ui9Var = (ui9) arrayList4.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                                if (ui9Var == null) {
                                    ui9Var = new ui9();
                                }
                                ui9Var.a = tL_quickReply.shortcut_id;
                                ui9Var.b = tL_quickReply.shortcut;
                                ui9Var.f = tL_quickReply.count;
                                ui9Var.c = i5;
                                ui9Var.d = tL_quickReply.top_message;
                                fi7 fi7Var2 = ui9Var.e;
                                if (fi7Var2 != null && fi7Var2.i1() != tL_quickReply.top_message) {
                                    ui9Var.e = null;
                                }
                                arrayList3.add(ui9Var);
                                vi9Var.a(ui9Var.b);
                            }
                            vi9Var.l();
                            j38.f(vi9Var.a).k(j38.H1, new Object[0]);
                            break;
                        default:
                            vi9 vi9Var3 = this.b;
                            ArrayList arrayList5 = vi9Var3.b;
                            int i7 = vi9Var3.a;
                            TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                            ui9 c3 = vi9Var3.c(tL_quickReply2.shortcut_id);
                            if (c3 != null) {
                                c3.b = tL_quickReply2.shortcut;
                                c3.f = tL_quickReply2.count;
                                c3.d = tL_quickReply2.top_message;
                                fi7 fi7Var3 = c3.e;
                                if (fi7Var3 != null && fi7Var3.i1() != tL_quickReply2.top_message) {
                                    c3.e = null;
                                    long e2 = hwc.h(i7).e();
                                    et7 a03 = et7.a0(i7);
                                    a03.a.b(new ti9(vi9Var3, a03, c3, e2, (byte) 0));
                                    break;
                                }
                            } else {
                                ui9 ui9Var2 = new ui9();
                                ui9Var2.a = tL_quickReply2.shortcut_id;
                                ui9Var2.b = tL_quickReply2.shortcut;
                                ui9Var2.f = tL_quickReply2.count;
                                ui9Var2.d = tL_quickReply2.top_message;
                                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                    ((ui9) arrayList5.get(i8)).c = i8;
                                }
                                arrayList5.add(ui9Var2);
                                vi9Var3.a(ui9Var2.b);
                            }
                            vi9Var3.l();
                            j38.f(i7).k(j38.H1, new Object[0]);
                            break;
                    }
                }
            });
            return true;
        }
        if (!(update instanceof TL_update.TL_updateDeleteQuickReplyMessages)) {
            return false;
        }
        b(new Runnable(this) { // from class: si9
            public final /* synthetic */ vi9 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ui9 ui9Var;
                byte b32 = b;
                vi9 vi9Var = this.b;
                TLRPC.Update update2 = update;
                switch (b32) {
                    case 0:
                        int i2 = vi9Var.a;
                        ui9 c = vi9Var.c(((TL_update.TL_updateDeleteQuickReply) update2).shortcut_id);
                        if (c != null) {
                            vi9Var.b.remove(c);
                            vi9Var.a(c.b);
                            int i3 = c.a;
                            et7 a0 = et7.a0(i2);
                            a0.a.b(new wq7(a0, i3, (byte) 5));
                            vi9Var.l();
                            j38.f(i2).k(j38.H1, new Object[0]);
                            break;
                        }
                        break;
                    case 1:
                        vi9 vi9Var2 = this.b;
                        int i4 = vi9Var2.a;
                        TL_update.TL_updateDeleteQuickReplyMessages tL_updateDeleteQuickReplyMessages = (TL_update.TL_updateDeleteQuickReplyMessages) update2;
                        ui9 c2 = vi9Var2.c(tL_updateDeleteQuickReplyMessages.shortcut_id);
                        if (c2 != null) {
                            int size = c2.f - tL_updateDeleteQuickReplyMessages.messages.size();
                            c2.f = size;
                            if (size <= 0) {
                                vi9Var2.b.remove(c2);
                            }
                            ArrayList<Integer> arrayList = tL_updateDeleteQuickReplyMessages.messages;
                            fi7 fi7Var = c2.e;
                            if (!arrayList.contains(Integer.valueOf(fi7Var != null ? fi7Var.i1() : c2.d)) && c2.e != null) {
                                vi9Var2.l();
                                j38.f(i4).k(j38.H1, new Object[0]);
                                break;
                            } else {
                                c2.e = null;
                                long e = hwc.h(i4).e();
                                et7 a02 = et7.a0(i4);
                                a02.a.b(new ti9(vi9Var2, a02, c2, e, (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 2:
                        ArrayList<TLRPC.TL_quickReply> arrayList2 = ((TL_update.TL_updateQuickReplies) update2).quick_replies;
                        ArrayList arrayList3 = vi9Var.b;
                        ArrayList arrayList4 = new ArrayList(arrayList3);
                        arrayList3.clear();
                        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                            TLRPC.TL_quickReply tL_quickReply = arrayList2.get(i5);
                            int i6 = 0;
                            while (true) {
                                if (i6 >= arrayList4.size()) {
                                    ui9Var = null;
                                } else if (((ui9) arrayList4.get(i6)).a == tL_quickReply.shortcut_id) {
                                    ui9Var = (ui9) arrayList4.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (ui9Var == null) {
                                ui9Var = new ui9();
                            }
                            ui9Var.a = tL_quickReply.shortcut_id;
                            ui9Var.b = tL_quickReply.shortcut;
                            ui9Var.f = tL_quickReply.count;
                            ui9Var.c = i5;
                            ui9Var.d = tL_quickReply.top_message;
                            fi7 fi7Var2 = ui9Var.e;
                            if (fi7Var2 != null && fi7Var2.i1() != tL_quickReply.top_message) {
                                ui9Var.e = null;
                            }
                            arrayList3.add(ui9Var);
                            vi9Var.a(ui9Var.b);
                        }
                        vi9Var.l();
                        j38.f(vi9Var.a).k(j38.H1, new Object[0]);
                        break;
                    default:
                        vi9 vi9Var3 = this.b;
                        ArrayList arrayList5 = vi9Var3.b;
                        int i7 = vi9Var3.a;
                        TLRPC.TL_quickReply tL_quickReply2 = ((TL_update.TL_updateNewQuickReply) update2).quick_reply;
                        ui9 c3 = vi9Var3.c(tL_quickReply2.shortcut_id);
                        if (c3 != null) {
                            c3.b = tL_quickReply2.shortcut;
                            c3.f = tL_quickReply2.count;
                            c3.d = tL_quickReply2.top_message;
                            fi7 fi7Var3 = c3.e;
                            if (fi7Var3 != null && fi7Var3.i1() != tL_quickReply2.top_message) {
                                c3.e = null;
                                long e2 = hwc.h(i7).e();
                                et7 a03 = et7.a0(i7);
                                a03.a.b(new ti9(vi9Var3, a03, c3, e2, (byte) 0));
                                break;
                            }
                        } else {
                            ui9 ui9Var2 = new ui9();
                            ui9Var2.a = tL_quickReply2.shortcut_id;
                            ui9Var2.b = tL_quickReply2.shortcut;
                            ui9Var2.f = tL_quickReply2.count;
                            ui9Var2.d = tL_quickReply2.top_message;
                            for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                                ((ui9) arrayList5.get(i8)).c = i8;
                            }
                            arrayList5.add(ui9Var2);
                            vi9Var3.a(ui9Var2.b);
                        }
                        vi9Var3.l();
                        j38.f(i7).k(j38.H1, new Object[0]);
                        break;
                }
            }
        });
        return true;
    }

    public final void k(int i, String str) {
        ui9 c = c(i);
        if (c == null) {
            return;
        }
        c.b = str;
        TLMethod_messages_editQuickReplyShortcut tLMethod_messages_editQuickReplyShortcut = new TLMethod_messages_editQuickReplyShortcut();
        tLMethod_messages_editQuickReplyShortcut.shortcut_id = i;
        tLMethod_messages_editQuickReplyShortcut.shortcut = str;
        int i2 = this.a;
        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_editQuickReplyShortcut, new lj2((byte) 7));
        l();
        j38.f(i2).k(j38.H1, new Object[0]);
    }

    public final void l() {
        et7 a0 = et7.a0(this.a);
        a0.a.b(new bh9(this, a0, (byte) 10));
    }
}
