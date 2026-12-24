// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class yxd extends qpd {
    public final /* synthetic */ fyd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxd(fyd fydVar) {
        super((byte) 1);
        this.c = fydVar;
    }

    @Override // qpd
    public final void T(vs vsVar, String str, String str2, boolean z) {
        fyd fydVar = this.c;
        fydVar.u = vsVar;
        fydVar.v = str;
        ksf ksfVar = new ksf(new Status(0, null, null, null), vsVar, str, str2, z);
        synchronized (fydVar.s) {
            TaskCompletionSource taskCompletionSource = fydVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(ksfVar);
            }
            fydVar.p = null;
        }
    }

    @Override // qpd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // qpd
    public final void W(int i) {
        fyd fydVar = this.c;
        fyd.g(fydVar, i);
        if (fydVar.E != null) {
            fyd.k(fydVar).post(new ixd(this, i, (byte) 2));
        }
    }

    @Override // qpd
    public final void X(int i) {
        fyd.g(this.c, i);
    }

    @Override // qpd
    public final void Y(fod fodVar) {
        fyd.k(this.c).post(new dx4((Object) this, (Object) fodVar, (byte) 20));
    }

    @Override // qpd
    public final void Z(int i) {
        fyd.g(this.c, i);
    }

    @Override // qpd
    public final void b0(int i) {
        fyd.k(this.c).post(new ixd(this, i, (byte) 1));
    }

    @Override // qpd
    public final void c0(rod rodVar) {
        fyd.k(this.c).post(new y4e(this, rodVar, (byte) 17));
    }

    @Override // qpd
    public final void d0(int i) {
        fyd.k(this.c).post(new ixd(this, i, (byte) 0));
    }

    @Override // qpd
    public final void e0(long j) {
        fyd.f(this.c, j, 0);
    }

    @Override // qpd
    public final void f0(int i, long j) {
        fyd.f(this.c, j, i);
    }

    @Override // qpd
    public final void h0(int i) {
        fyd.k(this.c).post(new ixd(this, i, (byte) 3));
    }

    @Override // qpd
    public final void i0(String str, String str2) {
        fyd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        fyd.k(this.c).post(new uz1(this, str, str2, false, (byte) 5));
    }
}
