// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zv0 {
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

    public zv0(int i, long j) {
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
        gdd gddVar = new gdd();
        int i = this.a;
        gddVar.peer = wp7.w1(i).n1(this.b);
        gddVar.limit = 20;
        int i2 = this.g;
        gddVar.order_by_date = i2 == 3;
        gddVar.order_by_revenue = i2 == 2;
        if (TextUtils.isEmpty(this.j)) {
            gddVar.offset = "";
        } else {
            gddVar.offset = this.j;
        }
        ConnectionsManager.getInstance(i).sendRequest(gddVar, new sg(this, (byte) 7));
    }
}
