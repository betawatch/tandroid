// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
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
        ecd ecdVar = new ecd();
        int i = this.a;
        ecdVar.peer = wp7.w1(i).n1(this.b);
        ecdVar.limit = 20;
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            c1c c1cVar = (c1c) w50.g(1, arrayList);
            ecdVar.flags |= 4;
            ecdVar.offset_date = c1cVar.date;
            ecdVar.offset_link = c1cVar.url;
        }
        this.i = ConnectionsManager.getInstance(i).sendRequest(ecdVar, new sg(this, (byte) 6));
    }
}
