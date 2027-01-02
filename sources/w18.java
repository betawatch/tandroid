// default package

import android.net.Uri;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w18 implements xb6 {
    public final long a;
    public final v63 b;
    public final byte c;
    public final wza d;
    public final v18 e;
    public volatile Object f;

    public w18(m7g m7gVar) {
        this.d = new wza((p63) m7gVar.b);
        this.b = (v63) m7gVar.c;
        this.c = (byte) 4;
        this.e = (v18) m7gVar.d;
        this.a = sb6.h.getAndIncrement();
    }

    @Override // xb6
    public final void a() {
        this.d.b = 0L;
        t63 t63Var = new t63(this.d, this.b);
        try {
            t63Var.a.open(t63Var.b);
            t63Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.j(uri, t63Var);
        } finally {
            ojf.h(t63Var);
        }
    }

    @Override // xb6
    public final void b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w18(p63 p63Var, v63 v63Var, int i, v18 v18Var) {
        this.d = new wza(p63Var);
        this.b = v63Var;
        this.c = i;
        this.e = v18Var;
        this.a = sb6.h.getAndIncrement();
    }
}
