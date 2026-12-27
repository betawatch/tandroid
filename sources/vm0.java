// default package

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vm0 extends jv2 {
    public final LinkedBlockingQueue d;
    public final g95 e;
    public final boolean f;
    public gi3 h;
    public n95 n;
    public int r;
    public boolean s;
    public boolean w;

    public vm0(g95 g95Var, qie qieVar, boolean z) {
        super(qieVar);
        this.e = g95Var;
        this.d = new LinkedBlockingQueue();
        this.f = z;
    }

    @Override // k95
    public final void C() {
        ((qie) this.a).f(new tm0(this, (byte) 1), true);
    }

    @Override // jv2
    public final void e() {
        this.d.clear();
        this.w = false;
        this.s = false;
        this.r = 0;
        n95 n95Var = this.n;
        if (n95Var != null) {
            try {
                n95Var.a();
                this.n = null;
            } catch (p95 e) {
                throw lie.a(e, -9223372036854775807L);
            }
        }
        super.e();
    }

    @Override // jv2
    public final void i(final Bitmap bitmap, final i05 i05Var, final ay2 ay2Var) {
        ((qie) this.a).f(new pie() { // from class: sm0
            @Override // pie
            public final void run() {
                ay2 ay2Var2 = ay2Var;
                v2h.e("Bitmap queued but no timestamps provided.", ay2Var2.b());
                vm0 vm0Var = vm0.this;
                vm0Var.d.add(new um0(bitmap, i05Var, ay2Var2));
                vm0Var.u();
                vm0Var.s = false;
            }
        }, true);
    }

    @Override // jv2
    public final void l() {
        ((qie) this.a).f(new tm0(this, (byte) 2), true);
    }

    @Override // jv2
    public final void q(gi3 gi3Var) {
        this.r = 0;
        this.h = gi3Var;
    }

    @Override // jv2
    public final void s() {
        ((qie) this.a).f(new tm0(this, (byte) 0), true);
    }

    public final void u() {
        if (this.d.isEmpty() || this.r == 0) {
            return;
        }
        um0 um0Var = (um0) this.d.element();
        i05 i05Var = um0Var.b;
        ay2 ay2Var = um0Var.c;
        v2h.q(ay2Var.b());
        long j = um0Var.b.b;
        v2h.q(ay2Var.b());
        int i = ay2Var.e;
        ay2Var.e = i + 1;
        long round = Math.round(ay2Var.b * i);
        v2h.q(round >= 0);
        long j2 = round + j;
        if (!this.w) {
            this.w = true;
            Bitmap bitmap = um0Var.a;
            try {
                n95 n95Var = this.n;
                if (n95Var != null) {
                    n95Var.a();
                }
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                qkf.d();
                int i2 = iArr[0];
                qkf.a(bitmap.getWidth(), bitmap.getHeight());
                qkf.b(3553, i2, 9729);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                qkf.d();
                bx4 bx4Var = i05Var.a;
                this.n = new n95(i2, -1, bx4Var.A, bx4Var.B);
                if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                    gi3 gi3Var = this.h;
                    gi3Var.getClass();
                    Gainmap gainmap = bitmap.getGainmap();
                    gainmap.getClass();
                    gi3Var.m(gainmap);
                }
                if (this.f) {
                    gi3 gi3Var2 = this.h;
                    gi3Var2.getClass();
                    v2h.q(gi3Var2.a.c == 1);
                    gi3Var2.u = true;
                    gi3Var2.v = false;
                }
            } catch (p95 e) {
                throw lie.a(e, -9223372036854775807L);
            }
        }
        this.r--;
        gi3 gi3Var3 = this.h;
        gi3Var3.getClass();
        g95 g95Var = this.e;
        n95 n95Var2 = this.n;
        n95Var2.getClass();
        gi3Var3.c(g95Var, n95Var2, j2);
        bx4 bx4Var2 = i05Var.a;
        int i3 = bx4Var2.A;
        int i4 = bx4Var2.B;
        LinkedHashMap linkedHashMap = ie3.a;
        synchronized (ie3.class) {
        }
        if (um0Var.c.b()) {
            return;
        }
        this.w = false;
        ((um0) this.d.remove()).a.recycle();
        if (this.d.isEmpty() && this.s) {
            gi3 gi3Var4 = this.h;
            gi3Var4.getClass();
            gi3Var4.b();
            ie3.c();
            this.s = false;
        }
    }
}
