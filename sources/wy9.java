// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wy9 {
    public long a;
    public boolean b;
    public int c;
    public t87 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static wy9 a(int i, TLRPC.Message message) {
        wy9 wy9Var = new wy9();
        wy9Var.a = t87.Q1(ygc.h(i).e(), message);
        wy9Var.b = false;
        wy9Var.c = message.id;
        wy9Var.d = new t87(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return wy9Var;
    }

    public static wy9 b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        wy9 wy9Var = new wy9();
        wy9Var.a = uh3.n(saveddialog.peer);
        wy9Var.b = saveddialog.pinned;
        wy9Var.c = saveddialog.top_message;
        wy9Var.f = saveddialog.unread_count;
        wy9Var.g = saveddialog.read_inbox_max_id;
        wy9Var.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (wy9Var.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            wy9Var.d = new t87(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return wy9Var;
    }

    public final int c() {
        TLRPC.Message message;
        t87 t87Var = this.d;
        return (t87Var == null || (message = t87Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        t87 t87Var = this.d;
        return (t87Var == null || (message = t87Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
