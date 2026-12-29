// default package

import android.net.Uri;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w88 implements nh6 {
    public final long a;
    public final o93 b;
    public final byte c;
    public final vbb d;
    public final v88 e;
    public volatile Object f;

    public w88(zzf zzfVar) {
        this.d = new vbb((i93) zzfVar.b);
        this.b = (o93) zzfVar.c;
        this.c = (byte) 4;
        this.e = (v88) zzfVar.d;
        this.a = ih6.h.getAndIncrement();
    }

    @Override // nh6
    public final void a() {
        this.d.b = 0L;
        m93 m93Var = new m93(this.d, this.b);
        try {
            m93Var.a.open(m93Var.b);
            m93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.q(uri, m93Var);
        } finally {
            lbf.h(m93Var);
        }
    }

    @Override // nh6
    public final void e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w88(i93 i93Var, o93 o93Var, int i, v88 v88Var) {
        this.d = new vbb(i93Var);
        this.b = o93Var;
        this.c = i;
        this.e = v88Var;
        this.a = ih6.h.getAndIncrement();
    }
}
