// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zv5 implements wva, iia {
    public static final zv5 c;
    public static final zv5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new zv5(b, true);
        d = new zv5(b, false);
    }

    public zv5(sz7 sz7Var, rz7 rz7Var) {
        this.a = (byte) 3;
        byte b = rz7Var.a;
        ByteBuffer byteBuffer = rz7Var.b;
        evh.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        of1 of1Var = new of1(min, bArr);
        if (sz7Var.a) {
            throw new qz7();
        }
        if (of1Var.e()) {
            this.b = false;
            return;
        }
        int f = of1Var.f(2);
        boolean e = of1Var.e();
        if (sz7Var.b) {
            throw new qz7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : of1Var.e();
        of1Var.m();
        if (!sz7Var.d) {
            throw new qz7();
        }
        if (of1Var.e()) {
            if (!sz7Var.e) {
                throw new qz7();
            }
            of1Var.m();
        }
        if (sz7Var.c) {
            throw new qz7();
        }
        if (f != 3) {
            of1Var.m();
        }
        of1Var.n(sz7Var.f);
        if (f != 2 && f != 0 && !e2) {
            of1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? yv7.d4 : of1Var.f(8)) != 0;
    }

    @Override // iia
    public final void B(gha ghaVar) {
        sp.d(false);
        sp.E();
    }

    @Override // iia
    public final void C(gha ghaVar, boolean z) {
    }

    @Override // iia
    public final void D(gha ghaVar, int i) {
    }

    @Override // iia
    public final void S(gha ghaVar, int i) {
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // iia
    public final void g(gha ghaVar, int i) {
        sp.d(false);
        sp.E();
    }

    @Override // iia
    public final void k(gha ghaVar) {
    }

    @Override // iia
    public final void l0(gha ghaVar, String str) {
    }

    @Override // iia
    public final void o0(gha ghaVar, String str) {
        MediaController x;
        xa7 xa7Var;
        cf1 cf1Var = (cf1) ghaVar;
        if (cf1Var != null) {
            dvh.e("Must be called from the main thread.");
            ai9 ai9Var = cf1Var.j;
            if (ai9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = sp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ai9Var.p(new ef1());
            dvh.e("Must be called from the main thread.");
            if (ai9Var.w()) {
                ai9.x(new j8g(ai9Var, (byte) 3));
            } else {
                ai9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                ccf ccfVar = PhotoViewer.s0().J2;
                if (ccfVar != null) {
                    j = ccfVar.S();
                }
            } else if (z && (xa7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(xa7Var);
            }
            if (j >= 0) {
                sp.x(j);
            }
            sp.d(true);
        }
    }

    @Override // iia
    public final void s(gha ghaVar, int i) {
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("IncorrectFragmentation{expected=");
                sb.append(!this.b);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ zv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public zv5(Context context, Looper looper, apb apbVar) {
        this.a = (byte) 5;
        new czf(context.getApplicationContext());
        apbVar.a(looper, null);
        apbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ zv5() {
        this.a = (byte) 1;
    }
}
