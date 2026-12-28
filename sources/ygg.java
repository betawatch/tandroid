// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ygg extends u8g {
    public final /* synthetic */ ghg c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ygg(ghg ghgVar) {
        super((byte) 1);
        this.c = ghgVar;
    }

    @Override // u8g
    public final void T(ht htVar, String str, String str2, boolean z) {
        ghg ghgVar = this.c;
        ghgVar.u = htVar;
        ghgVar.v = str;
        jbi jbiVar = new jbi(new Status(0, null, null, null), htVar, str, str2, z);
        synchronized (ghgVar.s) {
            TaskCompletionSource taskCompletionSource = ghgVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(jbiVar);
            }
            ghgVar.p = null;
        }
    }

    @Override // u8g
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // u8g
    public final void W(int i) {
        ghg ghgVar = this.c;
        ghg.g(ghgVar, i);
        if (ghgVar.E != null) {
            ghg.k(ghgVar).post(new igg(this, i, (byte) 2));
        }
    }

    @Override // u8g
    public final void X(int i) {
        ghg.g(this.c, i);
    }

    @Override // u8g
    public final void Y(l7g l7gVar) {
        ghg.k(this.c).post(new zng(this, l7gVar, (byte) 18));
    }

    @Override // u8g
    public final void Z(int i) {
        ghg.g(this.c, i);
    }

    @Override // u8g
    public final void b0(int i) {
        ghg.k(this.c).post(new igg(this, i, (byte) 1));
    }

    @Override // u8g
    public final void c0(x7g x7gVar) {
        ghg.k(this.c).post(new zx4((Object) this, (Object) x7gVar, (byte) 20));
    }

    @Override // u8g
    public final void d0(int i) {
        ghg.k(this.c).post(new igg(this, i, (byte) 0));
    }

    @Override // u8g
    public final void e0(long j) {
        ghg.f(this.c, j, 0);
    }

    @Override // u8g
    public final void f0(int i, long j) {
        ghg.f(this.c, j, i);
    }

    @Override // u8g
    public final void h0(int i) {
        ghg.k(this.c).post(new igg(this, i, (byte) 3));
    }

    @Override // u8g
    public final void i0(String str, String str2) {
        ghg.H.b("Receive (type=text, ns=%s) %s", str, str2);
        ghg.k(this.c).post(new vz1(this, str, str2, false, (byte) 5));
    }
}
