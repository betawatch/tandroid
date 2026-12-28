// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yu0 {
    public final int a;
    public final long b;
    public int c;
    public boolean d;
    public final ArrayList e = new ArrayList();
    public long f;
    public boolean g;
    public boolean h;
    public int i;

    public yu0(int i, long j) {
        this.g = false;
        this.h = false;
        this.a = i;
        this.b = j;
        if (System.currentTimeMillis() - this.f > 900000) {
            this.c = 0;
            this.h = false;
            this.d = false;
            if (this.i != 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.i, true);
                this.i = 0;
            }
            this.g = false;
            a();
        }
    }

    public final void a() {
        if (this.g || this.h || this.d) {
            return;
        }
        this.f = System.currentTimeMillis();
        this.g = true;
        m5e m5eVar = new m5e();
        int i = this.a;
        m5eVar.peer = gj7.w1(i).n1(this.b);
        m5eVar.limit = 20;
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            qxb qxbVar = (qxb) h50.g(1, arrayList);
            m5eVar.flags |= 4;
            m5eVar.offset_date = qxbVar.date;
            m5eVar.offset_link = qxbVar.url;
        }
        this.i = ConnectionsManager.getInstance(i).sendRequest(m5eVar, new fg(this, (byte) 6));
    }
}
