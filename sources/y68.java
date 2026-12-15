// default package

import android.net.Uri;
import java.io.IOException;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class y68 implements hh6 {
    public final long a;
    public final ia3 b;
    public final byte c;
    public final ybb d;
    public final x68 e;
    public volatile Object f;

    public y68(aia aiaVar) {
        this.d = new ybb((ca3) aiaVar.c);
        this.b = (ia3) aiaVar.d;
        this.c = (byte) 4;
        this.e = (x68) aiaVar.e;
        this.a = ch6.h.getAndIncrement();
    }

    @Override // hh6
    public final void a() {
        this.d.b = 0L;
        ga3 ga3Var = new ga3(this.d, this.b);
        try {
            ga3Var.a.open(ga3Var.b);
            ga3Var.d = true;
            Uri uri = this.d.a.getUri();
            uri.getClass();
            this.f = this.e.s(uri, ga3Var);
            try {
                ga3Var.close();
            } catch (IOException unused) {
            }
        } finally {
            String str = pmc.a;
            try {
                ga3Var.close();
            } catch (IOException unused2) {
            }
        }
    }

    @Override // hh6
    public final void c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y68(ca3 ca3Var, ia3 ia3Var, int i, x68 x68Var) {
        this.d = new ybb(ca3Var);
        this.b = ia3Var;
        this.c = i;
        this.e = x68Var;
        this.a = ch6.h.getAndIncrement();
    }
}
