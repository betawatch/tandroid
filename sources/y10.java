// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y10 {
    public final ypb a;
    public final Handler b;
    public pa4 c;
    public n10 d;
    public byte f;
    public b20 h;
    public float g = 1.0f;
    public byte e = 0;

    public y10(Context context, Looper looper, pa4 pa4Var) {
        this.a = t2i.a(new x10(context, (byte) 0));
        this.c = pa4Var;
        this.b = new Handler(looper);
    }

    public final void a() {
        byte b = this.e;
        if (b == 1 || b == 0 || this.h == null) {
            return;
        }
        k20.a((AudioManager) this.a.get(), this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (this.e != i) {
            this.e = i;
            float f = i == 4 ? 0.2f : 1.0f;
            if (this.g != f) {
                this.g = f;
                pa4 pa4Var = this.c;
                if (pa4Var != null) {
                    pa4Var.h.j(34);
                }
            }
        }
    }

    public final int c(int i, boolean z) {
        byte b;
        z10 z10Var;
        byte b2 = 0;
        if (i == 1 || (b = this.f) != 1) {
            a();
            b(0);
            return 1;
        }
        byte b3 = this.e;
        if (z) {
            if (b3 != 2) {
                b20 b20Var = this.h;
                if (b20Var == null) {
                    if (b20Var == null) {
                        z10Var = new z10();
                        n10 n10Var = n10.i;
                        z10Var.a = b;
                    } else {
                        z10 z10Var2 = new z10();
                        z10Var2.a = b20Var.a;
                        z10Var = z10Var2;
                    }
                    n10 n10Var2 = this.d;
                    boolean z2 = n10Var2 != null && n10Var2.a == 1;
                    n10Var2.getClass();
                    this.h = new b20(z10Var.a, new w10(this, b2), this.b, n10Var2, z2, true);
                }
                int i2 = k20.i((AudioManager) this.a.get(), this.h);
                if (i2 == 1 || i2 == 2) {
                    b(2);
                    return 1;
                }
                b(1);
                return -1;
            }
        } else {
            if (b3 == 1) {
                return -1;
            }
            if (b3 == 3) {
                return 0;
            }
        }
        return 1;
    }
}
