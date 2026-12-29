// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        j8e j8eVar = new j8e();
        int i = this.a;
        j8eVar.peer = mk7.w1(i).n1(this.b);
        j8eVar.limit = 20;
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            yzb yzbVar = (yzb) h50.g(1, arrayList);
            j8eVar.flags |= 4;
            j8eVar.offset_date = yzbVar.date;
            j8eVar.offset_link = yzbVar.url;
        }
        this.i = ConnectionsManager.getInstance(i).sendRequest(j8eVar, new fg(this, (byte) 6));
    }
}
