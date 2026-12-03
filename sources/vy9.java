// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vy9 {
    public long a;
    public boolean b;
    public int c;
    public s87 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static vy9 a(int i, TLRPC.Message message) {
        vy9 vy9Var = new vy9();
        vy9Var.a = s87.Q1(xgc.h(i).e(), message);
        vy9Var.b = false;
        vy9Var.c = message.id;
        vy9Var.d = new s87(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return vy9Var;
    }

    public static vy9 b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        vy9 vy9Var = new vy9();
        vy9Var.a = uh3.n(saveddialog.peer);
        vy9Var.b = saveddialog.pinned;
        vy9Var.c = saveddialog.top_message;
        vy9Var.f = saveddialog.unread_count;
        vy9Var.g = saveddialog.read_inbox_max_id;
        vy9Var.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (vy9Var.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            vy9Var.d = new s87(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return vy9Var;
    }

    public final int c() {
        TLRPC.Message message;
        s87 s87Var = this.d;
        return (s87Var == null || (message = s87Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        s87 s87Var = this.d;
        return (s87Var == null || (message = s87Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
