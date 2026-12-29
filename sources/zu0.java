// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        l9e l9eVar = new l9e();
        int i = this.a;
        l9eVar.peer = mk7.w1(i).n1(this.b);
        l9eVar.limit = 20;
        int i2 = this.g;
        l9eVar.order_by_date = i2 == 3;
        l9eVar.order_by_revenue = i2 == 2;
        if (TextUtils.isEmpty(this.j)) {
            l9eVar.offset = "";
        } else {
            l9eVar.offset = this.j;
        }
        ConnectionsManager.getInstance(i).sendRequest(l9eVar, new fg(this, (byte) 7));
    }
}
