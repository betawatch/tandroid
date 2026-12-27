// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class yv0 {
    public final int a;
    public final long b;
    public int c;
    public boolean d;
    public final ArrayList e = new ArrayList();
    public long f;
    public boolean g;
    public boolean h;
    public int i;

    public yv0(int i, long j) {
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
        odd oddVar = new odd();
        int i = this.a;
        oddVar.peer = kq7.w1(i).n1(this.b);
        oddVar.limit = 20;
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            j2c j2cVar = (j2c) w50.g(1, arrayList);
            oddVar.flags |= 4;
            oddVar.offset_date = j2cVar.date;
            oddVar.offset_link = j2cVar.url;
        }
        this.i = ConnectionsManager.getInstance(i).sendRequest(oddVar, new sg(this, (byte) 6));
    }
}
