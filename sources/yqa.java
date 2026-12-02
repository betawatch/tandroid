// default package

import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class yqa implements ta3 {
    public final of4 a;
    public final ya3[] e;
    public final ab3[] f;
    public int g;
    public int h;
    public ya3 i;
    public wa3 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public xqa p;
    public xqa q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public yqa(ya3[] ya3VarArr, ab3[] ab3VarArr) {
        this.e = ya3VarArr;
        this.g = ya3VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = ab3VarArr;
        this.h = ab3VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        of4 of4Var = new of4(this);
        this.a = of4Var;
        of4Var.start();
    }

    @Override // ta3
    public final void a(long j) {
        synchronized (this.b) {
            y1f.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // ta3
    public final Object d() {
        ya3 ya3Var;
        synchronized (this.b) {
            wa3 wa3Var = this.j;
            if (wa3Var != null) {
                throw wa3Var;
            }
            y1f.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                ya3Var = null;
            } else {
                ya3[] ya3VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                ya3Var = ya3VarArr[i2];
            }
            this.i = ya3Var;
        }
        return ya3Var;
    }

    public ya3 f() {
        return new ya3(1, 0);
    }

    @Override // ta3
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            ya3 ya3Var = this.i;
            if (ya3Var != null) {
                n(ya3Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((ya3) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((ab3) this.d.removeFirst()).release();
            }
        }
    }

    public ab3 g() {
        return new SimpleDecoderOutputBuffer(new ov3(this, (byte) 17));
    }

    public wa3 h(Throwable th) {
        return new ep5("Unexpected decode error", th);
    }

    public abstract wa3 i(ya3 ya3Var, ab3 ab3Var, boolean z);

    public final boolean j() {
        wa3 h;
        synchronized (this.b) {
            while (!this.l) {
                if (!this.c.isEmpty() && this.h > 0) {
                    break;
                }
                this.b.wait();
            }
            if (this.l) {
                return false;
            }
            ya3 ya3Var = (ya3) this.c.removeFirst();
            ab3[] ab3VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            ab3 ab3Var = ab3VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (ya3Var.isEndOfStream()) {
                ab3Var.addFlag(4);
            } else {
                ab3Var.timeUs = ya3Var.e;
                if (ya3Var.isFirstSample()) {
                    ab3Var.addFlag(TLObject.FLAG_27);
                }
                if (!l(ya3Var.e)) {
                    ab3Var.shouldBeSkipped = true;
                }
                try {
                    h = i(ya3Var, ab3Var, z);
                } catch (OutOfMemoryError e) {
                    h = h(e);
                } catch (RuntimeException e2) {
                    h = h(e2);
                }
                if (h != null) {
                    synchronized (this.b) {
                        this.j = h;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k) {
                    ab3Var.release();
                } else {
                    boolean z2 = ab3Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        ab3Var.release();
                    } else {
                        ab3Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(ab3Var);
                        xqa xqaVar = this.p;
                        Executor executor = this.o;
                        if (xqaVar != null && executor != null) {
                            executor.execute(xqaVar);
                        }
                    }
                }
                n(ya3Var, true);
            }
            return true;
        }
    }

    @Override // ta3
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final ab3 c() {
        synchronized (this.b) {
            wa3 wa3Var = this.j;
            if (wa3Var != null) {
                throw wa3Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (ab3) this.d.removeFirst();
        }
    }

    public final boolean l(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            z = j2 == -9223372036854775807L || j >= j2;
        }
        return z;
    }

    @Override // ta3
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(ya3 ya3Var) {
        synchronized (this.b) {
            wa3 wa3Var = this.j;
            if (wa3Var != null) {
                throw wa3Var;
            }
            y1f.f(ya3Var == this.i);
            this.c.addLast(ya3Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(ya3 ya3Var, boolean z) {
        ya3Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = ya3Var;
        xqa xqaVar = this.q;
        Executor executor = this.o;
        if (!z || xqaVar == null || executor == null) {
            return;
        }
        executor.execute(xqaVar);
    }

    public final void o(ab3 ab3Var) {
        synchronized (this.b) {
            ab3Var.clear();
            ab3[] ab3VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            ab3VarArr[i] = ab3Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [xqa] */
    /* JADX WARN: Type inference failed for: r4v2, types: [xqa] */
    public final void p(final sa3 sa3Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: xqa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    sa3 sa3Var2 = sa3Var;
                    switch (b2) {
                        case 0:
                            sa3Var2.a();
                            break;
                        default:
                            sa3Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: xqa
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    sa3 sa3Var2 = sa3Var;
                    switch (b22) {
                        case 0:
                            sa3Var2.a();
                            break;
                        default:
                            sa3Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        ya3[] ya3VarArr = this.e;
        y1f.p(i2 == ya3VarArr.length);
        for (ya3 ya3Var : ya3VarArr) {
            ya3Var.b(i);
        }
    }

    @Override // ta3
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
