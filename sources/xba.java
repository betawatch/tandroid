// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xba implements ax7 {
    public final int a;
    public final bxb b;
    public vwb c;
    public boolean f;
    public boolean h;
    public boolean r;
    public boolean s;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public int n = -1;

    public xba(int i, long j, vwb vwbVar) {
        this.a = i;
        this.b = mk7.w1(i).O0(Long.valueOf(j));
        dxb P0 = mk7.w1(i).P0(j);
        this.c = vwbVar;
        if (P0 == null) {
            if (!this.s) {
                this.s = true;
                ex7.f(i).b(this, ex7.V);
            }
            mk7.w1(i).h3(0, j, false);
        }
    }

    public final void a() {
        if (this.s) {
            this.s = false;
            int i = this.a;
            ex7.f(i).n(this, ex7.V);
            if (this.n >= 0) {
                ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
                this.n = -1;
            }
            this.f = false;
        }
    }

    public final void b() {
        if (this.f || this.h) {
            return;
        }
        vwb vwbVar = this.c;
        if ((vwbVar instanceof axb) && TextUtils.isEmpty(vwbVar.q)) {
            return;
        }
        this.f = true;
        bxb bxbVar = this.b;
        if (qe2.T(bxbVar)) {
            utd utdVar = new utd();
            utdVar.channel = mk7.k1(bxbVar);
            utdVar.filter = this.c;
            utdVar.limit = 30;
            byte b = 0;
            utdVar.offset = this.r ? 0 : this.d.size();
            ConnectionsManager.getInstance(this.a).sendRequestTyped(utdVar, new lc(b), new ps8(this, (byte) 19));
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V) {
            long j = ((dxb) objArr[0]).id;
            bxb bxbVar = this.b;
            if (j == bxbVar.id && !qe2.T(bxbVar) && this.f) {
                this.f = false;
                b();
            }
        }
    }
}
