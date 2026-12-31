// default package

import android.graphics.Bitmap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wba implements sy {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final qq4 d;
    public final qq4 e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ yba h;

    public wba(yba ybaVar, long j) {
        this.h = ybaVar;
        this.a = j;
        boolean z = ybaVar.y || ybaVar.b.contains(1);
        this.b = z;
        boolean z2 = ybaVar.z || ybaVar.b.contains(2);
        this.c = z2;
        a7i.q(z || z2);
        pq4 pq4Var = new pq4();
        pq4Var.s = rj7.n("audio/raw");
        this.d = new qq4(pq4Var);
        pq4 pq4Var2 = new pq4();
        pq4Var2.s = rj7.n("audio/raw");
        pq4Var2.O = 44100;
        pq4Var2.M = 2;
        pq4Var2.P = 2;
        this.e = new qq4(pq4Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006d A[Catch: RuntimeException -> 0x007c, b94 -> 0x0087, TRY_LEAVE, TryCatch #2 {b94 -> 0x0087, RuntimeException -> 0x007c, blocks: (B:34:0x0026, B:37:0x0030, B:39:0x003a, B:41:0x0040, B:42:0x004c, B:17:0x0050, B:19:0x0058, B:21:0x006d), top: B:33:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        boolean z = false;
        boolean z2 = true;
        boolean z3 = this.b && !this.f;
        boolean z4 = this.c && !this.g;
        a7i.q(z3 || z4);
        yba ybaVar = this.h;
        if (z3) {
            try {
                xba d = ybaVar.d(this.e);
                if (d == null) {
                    z = true;
                } else {
                    yba ybaVar2 = d.d;
                    if (ybaVar2.k.decrementAndGet() == 0 && !ybaVar2.j()) {
                        ybaVar2.f.f(new d5a(d, (byte) 13));
                    }
                    this.f = true;
                }
            } catch (b94 e) {
                ybaVar.a(e);
                return;
            } catch (RuntimeException e2) {
                ybaVar.a(b94.a(1000, e2));
                return;
            }
        }
        if (z4) {
            if (ybaVar.d(yba.B) != null) {
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ybaVar.i(createBitmap);
                this.g = true;
            }
            if (z2) {
                return;
            }
            ybaVar.f.g(new d5a(this, (byte) 12), 10L);
            return;
        }
        z2 = z;
        if (z2) {
        }
    }

    @Override // sy
    public final int b(d50 d50Var) {
        boolean z = this.b && !this.f;
        boolean z2 = this.c && !this.g;
        if (z) {
            if (z2) {
                d50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            d50Var.a = 99;
            return 2;
        }
        d50Var.a = 50;
        return 2;
    }

    @Override // sy
    public final zr5 e() {
        return be9.h;
    }

    @Override // sy
    public final void start() {
        long j = this.a;
        yba ybaVar = this.h;
        ybaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        ybaVar.c((z2 && z) ? 2 : 1);
        if (z2) {
            ybaVar.g(2, this.d);
        }
        if (z) {
            ybaVar.g(2, yba.B);
        }
        a();
    }

    @Override // sy
    public final void release() {
    }
}
