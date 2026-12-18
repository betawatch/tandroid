// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v4e extends swd {
    public final /* synthetic */ c5e c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4e(c5e c5eVar) {
        super((byte) 1);
        this.c = c5eVar;
    }

    @Override // swd
    public final void T(ws wsVar, String str, String str2, boolean z) {
        c5e c5eVar = this.c;
        c5eVar.u = wsVar;
        c5eVar.v = str;
        izf izfVar = new izf(new Status(0, null, null, null), wsVar, str, str2, z);
        synchronized (c5eVar.s) {
            TaskCompletionSource taskCompletionSource = c5eVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(izfVar);
            }
            c5eVar.p = null;
        }
    }

    @Override // swd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // swd
    public final void W(int i) {
        c5e c5eVar = this.c;
        c5e.g(c5eVar, i);
        if (c5eVar.E != null) {
            c5e.k(c5eVar).post(new f4e(this, i, (byte) 2));
        }
    }

    @Override // swd
    public final void X(int i) {
        c5e.g(this.c, i);
    }

    @Override // swd
    public final void Y(kvd kvdVar) {
        c5e.k(this.c).post(new vbe(this, kvdVar, (byte) 18));
    }

    @Override // swd
    public final void Z(int i) {
        c5e.g(this.c, i);
    }

    @Override // swd
    public final void b0(int i) {
        c5e.k(this.c).post(new f4e(this, i, (byte) 1));
    }

    @Override // swd
    public final void c0(wvd wvdVar) {
        c5e.k(this.c).post(new a15((Object) this, (Object) wvdVar, (byte) 20));
    }

    @Override // swd
    public final void d0(int i) {
        c5e.k(this.c).post(new f4e(this, i, (byte) 0));
    }

    @Override // swd
    public final void e0(long j) {
        c5e.f(this.c, j, 0);
    }

    @Override // swd
    public final void f0(int i, long j) {
        c5e.f(this.c, j, i);
    }

    @Override // swd
    public final void h0(int i) {
        c5e.k(this.c).post(new f4e(this, i, (byte) 3));
    }

    @Override // swd
    public final void i0(String str, String str2) {
        c5e.H.b("Receive (type=text, ns=%s) %s", str, str2);
        c5e.k(this.c).post(new z02(this, str, str2, false, (byte) 5));
    }
}
