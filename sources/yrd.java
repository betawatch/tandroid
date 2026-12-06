// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yrd extends qjd {
    public final /* synthetic */ fsd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yrd(fsd fsdVar) {
        super((byte) 1);
        this.c = fsdVar;
    }

    @Override // qjd
    public final void T(os osVar, String str, String str2, boolean z) {
        fsd fsdVar = this.c;
        fsdVar.u = osVar;
        fsdVar.v = str;
        lmf lmfVar = new lmf(new Status(0, null, null, null), osVar, str, str2, z);
        synchronized (fsdVar.s) {
            TaskCompletionSource taskCompletionSource = fsdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(lmfVar);
            }
            fsdVar.p = null;
        }
    }

    @Override // qjd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // qjd
    public final void W(int i) {
        fsd fsdVar = this.c;
        fsd.g(fsdVar, i);
        if (fsdVar.E != null) {
            fsd.k(fsdVar).post(new ird(this, i, (byte) 2));
        }
    }

    @Override // qjd
    public final void X(int i) {
        fsd.g(this.c, i);
    }

    @Override // qjd
    public final void Y(fid fidVar) {
        fsd.k(this.c).post(new dw4((Object) this, (Object) fidVar, (byte) 20));
    }

    @Override // qjd
    public final void Z(int i) {
        fsd.g(this.c, i);
    }

    @Override // qjd
    public final void b0(int i) {
        fsd.k(this.c).post(new ird(this, i, (byte) 1));
    }

    @Override // qjd
    public final void c0(rid ridVar) {
        fsd.k(this.c).post(new xyd(this, ridVar, (byte) 17));
    }

    @Override // qjd
    public final void d0(int i) {
        fsd.k(this.c).post(new ird(this, i, (byte) 0));
    }

    @Override // qjd
    public final void e0(long j) {
        fsd.f(this.c, j, 0);
    }

    @Override // qjd
    public final void f0(int i, long j) {
        fsd.f(this.c, j, i);
    }

    @Override // qjd
    public final void h0(int i) {
        fsd.k(this.c).post(new ird(this, i, (byte) 3));
    }

    @Override // qjd
    public final void i0(String str, String str2) {
        fsd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        fsd.k(this.c).post(new b02(this, str, str2, false, (byte) 5));
    }
}
