// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        qed qedVar = new qed();
        int i = this.a;
        qedVar.peer = kq7.w1(i).n1(this.b);
        qedVar.limit = 20;
        int i2 = this.g;
        qedVar.order_by_date = i2 == 3;
        qedVar.order_by_revenue = i2 == 2;
        if (TextUtils.isEmpty(this.j)) {
            qedVar.offset = "";
        } else {
            qedVar.offset = this.j;
        }
        ConnectionsManager.getInstance(i).sendRequest(qedVar, new sg(this, (byte) 7));
    }
}
