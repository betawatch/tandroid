// default package

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x30 {
    public final k40 b;
    public boolean g;
    public boolean h;
    public boolean i;
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public int f = 1;

    public x30(Context context, File file, is6 is6Var) {
        boolean z = false;
        f40 f40Var = new f40(context, (byte) 0);
        f40Var.c = file;
        h40 h40Var = (h40) eqd.b.a();
        if (h40Var == null) {
            eg6.i("Noise suppression mode is required");
            throw null;
        }
        f40Var.d = h40Var;
        f40Var.a = false;
        f40Var.e = new e27(this, is6Var, (byte) 5);
        f40Var.f = new fj2(this, is6Var, z, (byte) 6);
        f40Var.g = new esf((byte) 13);
        this.b = new k40(f40Var);
    }

    public final boolean a() {
        k40 k40Var = this.b;
        k40Var.getClass();
        k40.q();
        p30 p30Var = null;
        p30Var = null;
        p30Var = null;
        p30Var = null;
        p30Var = null;
        if (k40Var.G == 5 && k40Var.z != null && k40Var.r == 0 && k40Var.s == k40Var.j()) {
            k40Var.p();
            i40 i40Var = k40Var.z;
            long j = k40Var.j();
            long length = i40Var.b.length();
            k40Var.a(i40Var, length);
            synchronized (k40Var.l) {
                if (i40Var.d && !i40Var.e) {
                    i40Var.e = true;
                    k40Var.k.execute(new y30(k40Var, i40Var, length, j, (byte) 0));
                    File file = i40Var.b;
                    byte[] bArr = k40Var.B;
                    k40Var.C = new p30(file, j, bArr != null ? (byte[]) bArr.clone() : null);
                    k40Var.s(8);
                    k40Var.c();
                    k40Var.t();
                    k40Var.l("detached_preview");
                    p30Var = k40Var.C;
                }
            }
        }
        if (p30Var == null) {
            return false;
        }
        this.b.o();
        this.h = true;
        return true;
    }

    public final boolean b() {
        k40 k40Var = this.b;
        k40Var.getClass();
        k40.q();
        return k40Var.e().a == 5;
    }

    public final boolean c() {
        k40 k40Var = this.b;
        k40Var.getClass();
        k40.q();
        if (k40Var.G != 1) {
            return false;
        }
        File file = k40Var.b;
        if ((!file.isDirectory() && !file.mkdirs()) || !file.canWrite()) {
            k40Var.g(new IllegalStateException("Output directory is not writable: " + file));
            return false;
        }
        k40Var.h.b("start requested");
        k40Var.d();
        k40Var.s(2);
        k40Var.u(0L, -1L, null);
        return true;
    }
}
