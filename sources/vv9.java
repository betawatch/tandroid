// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vv9 {
    public long a;
    public boolean b;
    public int c;
    public y57 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public boolean i;
    public int j;
    public int k;

    public static vv9 a(int i, TLRPC.Message message) {
        vv9 vv9Var = new vv9();
        vv9Var.a = y57.Q1(pdc.h(i).e(), message);
        vv9Var.b = false;
        vv9Var.c = message.id;
        vv9Var.d = new y57(i, message, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        return vv9Var;
    }

    public static vv9 b(int i, TLRPC.savedDialog saveddialog, ArrayList arrayList) {
        TLRPC.Message message;
        vv9 vv9Var = new vv9();
        vv9Var.a = fg3.n(saveddialog.peer);
        vv9Var.b = saveddialog.pinned;
        vv9Var.c = saveddialog.top_message;
        vv9Var.f = saveddialog.unread_count;
        vv9Var.g = saveddialog.read_inbox_max_id;
        vv9Var.h = saveddialog.read_outbox_max_id;
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                message = null;
                break;
            }
            message = (TLRPC.Message) arrayList.get(i2);
            if (vv9Var.c == message.id) {
                break;
            }
            i2++;
        }
        TLRPC.Message message2 = message;
        if (message2 != null) {
            vv9Var.d = new y57(i, message2, null, null, null, null, null, false, false, 0L, false, false, true, 0);
        }
        return vv9Var;
    }

    public final int c() {
        TLRPC.Message message;
        y57 y57Var = this.d;
        return (y57Var == null || (message = y57Var.k) == null) ? this.j : (message.flags & 32768) != 0 ? message.edit_date : message.date;
    }

    public final boolean d() {
        TLRPC.Message message;
        y57 y57Var = this.d;
        return (y57Var == null || (message = y57Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionHistoryClear)) ? false : true;
    }
}
