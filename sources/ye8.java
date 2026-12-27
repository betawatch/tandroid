// default package

import android.net.Uri;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ye8 implements pn6 {
    public final long a;
    public final kc3 b;
    public final byte c;
    public final jlb d;
    public final xe8 e;
    public volatile Object f;

    public ye8(ira iraVar) {
        this.d = new jlb((ec3) iraVar.c);
        this.b = (kc3) iraVar.d;
        this.c = (byte) 4;
        this.e = (xe8) iraVar.e;
        this.a = kn6.h.getAndIncrement();
    }

    @Override // pn6
    public final void a() {
        this.d.b = 0L;
        ic3 ic3Var = new ic3(this.d, this.b);
        try {
            ic3Var.a.open(ic3Var.b);
            ic3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.Y0(uri, ic3Var);
        } finally {
            ghe.h(ic3Var);
        }
    }

    @Override // pn6
    public final void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ye8(ec3 ec3Var, kc3 kc3Var, int i, xe8 xe8Var) {
        this.d = new jlb(ec3Var);
        this.b = kc3Var;
        this.c = i;
        this.e = xe8Var;
        this.a = kn6.h.getAndIncrement();
    }
}
