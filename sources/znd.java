// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class znd extends tfd {
    public final /* synthetic */ god c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public znd(god godVar) {
        super((byte) 1);
        this.c = godVar;
    }

    @Override // tfd
    public final void T(wr wrVar, String str, String str2, boolean z) {
        god godVar = this.c;
        godVar.u = wrVar;
        godVar.v = str;
        oif oifVar = new oif(new Status(0, null, null, null), wrVar, str, str2, z);
        synchronized (godVar.s) {
            TaskCompletionSource taskCompletionSource = godVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(oifVar);
            }
            godVar.p = null;
        }
    }

    @Override // tfd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // tfd
    public final void W(int i) {
        god godVar = this.c;
        god.g(godVar, i);
        if (godVar.E != null) {
            god.k(godVar).post(new jnd(this, i, (byte) 2));
        }
    }

    @Override // tfd
    public final void X(int i) {
        god.g(this.c, i);
    }

    @Override // tfd
    public final void Y(ied iedVar) {
        god.k(this.c).post(new zt4((Object) this, (Object) iedVar, (byte) 20));
    }

    @Override // tfd
    public final void Z(int i) {
        god.g(this.c, i);
    }

    @Override // tfd
    public final void b0(int i) {
        god.k(this.c).post(new jnd(this, i, (byte) 1));
    }

    @Override // tfd
    public final void c0(ued uedVar) {
        god.k(this.c).post(new avd(this, uedVar, (byte) 17));
    }

    @Override // tfd
    public final void d0(int i) {
        god.k(this.c).post(new jnd(this, i, (byte) 0));
    }

    @Override // tfd
    public final void e0(long j) {
        god.f(this.c, j, 0);
    }

    @Override // tfd
    public final void f0(int i, long j) {
        god.f(this.c, j, i);
    }

    @Override // tfd
    public final void h0(int i) {
        god.k(this.c).post(new jnd(this, i, (byte) 3));
    }

    @Override // tfd
    public final void i0(String str, String str2) {
        god.H.b("Receive (type=text, ns=%s) %s", str, str2);
        god.k(this.c).post(new xy1(this, str, str2, false, (byte) 6));
    }
}
