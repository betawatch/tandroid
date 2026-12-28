// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class zu0 {
    public final int a;
    public final long b;
    public int c;
    public boolean d;
    public long f;
    public boolean h;
    public boolean i;
    public String j;
    public final ArrayList e = new ArrayList();
    public int g = 1;

    public zu0(int i, long j) {
        this.h = false;
        this.i = false;
        this.j = null;
        this.a = i;
        this.b = j;
        if (System.currentTimeMillis() - this.f > 900000) {
            this.c = 0;
            this.d = false;
            this.i = false;
            this.f = 0L;
            this.j = null;
            this.h = false;
            a();
        }
    }

    public final void a() {
        if (this.h || this.i || this.d) {
            return;
        }
        this.f = System.currentTimeMillis();
        this.h = true;
        o6e o6eVar = new o6e();
        int i = this.a;
        o6eVar.peer = gj7.w1(i).n1(this.b);
        o6eVar.limit = 20;
        int i2 = this.g;
        o6eVar.order_by_date = i2 == 3;
        o6eVar.order_by_revenue = i2 == 2;
        if (TextUtils.isEmpty(this.j)) {
            o6eVar.offset = "";
        } else {
            o6eVar.offset = this.j;
        }
        ConnectionsManager.getInstance(i).sendRequest(o6eVar, new fg(this, (byte) 7));
    }
}
