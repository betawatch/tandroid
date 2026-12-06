// default package

import android.net.Uri;
import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w48 implements ef6 {
    public final long a;
    public final r93 b;
    public final byte c;
    public final q9b d;
    public final v48 e;
    public volatile Object f;

    public w48(z6d z6dVar) {
        this.d = new q9b((l93) z6dVar.b);
        this.b = (r93) z6dVar.c;
        this.c = (byte) 4;
        this.e = (v48) z6dVar.d;
        this.a = ze6.h.getAndIncrement();
    }

    @Override // ef6
    public final void a() {
        this.d.b = 0L;
        p93 p93Var = new p93(this.d, this.b);
        try {
            p93Var.a.open(p93Var.b);
            p93Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.x(uri, p93Var);
            try {
                p93Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = dkc.a;
            try {
                p93Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // ef6
    public final void c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w48(l93 l93Var, r93 r93Var, int i, v48 v48Var) {
        this.d = new q9b(l93Var);
        this.b = r93Var;
        this.c = i;
        this.e = v48Var;
        this.a = ze6.h.getAndIncrement();
    }
}
