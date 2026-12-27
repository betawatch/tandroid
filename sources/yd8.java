// default package

import android.net.Uri;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yd8 implements nn6 {
    public final long a;
    public final jc3 b;
    public final byte c;
    public final kkb d;
    public final xd8 e;
    public volatile Object f;

    public yd8(jqa jqaVar) {
        this.d = new kkb((dc3) jqaVar.c);
        this.b = (jc3) jqaVar.d;
        this.c = (byte) 4;
        this.e = (xd8) jqaVar.e;
        this.a = in6.h.getAndIncrement();
    }

    @Override // nn6
    public final void a() {
        this.d.b = 0L;
        hc3 hc3Var = new hc3(this.d, this.b);
        try {
            hc3Var.a.open(hc3Var.b);
            hc3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.X0(uri, hc3Var);
        } finally {
            ufe.h(hc3Var);
        }
    }

    @Override // nn6
    public final void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yd8(dc3 dc3Var, jc3 jc3Var, int i, xd8 xd8Var) {
        this.d = new kkb(dc3Var);
        this.b = jc3Var;
        this.c = i;
        this.e = xd8Var;
        this.a = in6.h.getAndIncrement();
    }
}
