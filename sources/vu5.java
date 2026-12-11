// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vu5 implements yva, uha {
    public static final vu5 c;
    public static final vu5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new vu5(b, true);
        d = new vu5(b, false);
    }

    public vu5(ly7 ly7Var, ky7 ky7Var) {
        this.a = (byte) 3;
        byte b = ky7Var.a;
        ByteBuffer byteBuffer = ky7Var.b;
        g5f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        jf1 jf1Var = new jf1(min, bArr);
        if (ly7Var.a) {
            throw new jy7();
        }
        if (jf1Var.e()) {
            this.b = false;
            return;
        }
        int f = jf1Var.f(2);
        boolean e = jf1Var.e();
        if (ly7Var.b) {
            throw new jy7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : jf1Var.e();
        jf1Var.m();
        if (!ly7Var.d) {
            throw new jy7();
        }
        if (jf1Var.e()) {
            if (!ly7Var.e) {
                throw new jy7();
            }
            jf1Var.m();
        }
        if (ly7Var.c) {
            throw new jy7();
        }
        if (f != 3) {
            jf1Var.m();
        }
        jf1Var.n(ly7Var.f);
        if (f != 2 && f != 0 && !e2) {
            jf1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? ru7.d4 : jf1Var.f(8)) != 0;
    }

    @Override // uha
    public final void a(nga ngaVar, int i) {
        fp.d(false);
        fp.E();
    }

    @Override // uha
    public final void b(nga ngaVar) {
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // uha
    public final void d(nga ngaVar, int i) {
    }

    @Override // uha
    public final void e(nga ngaVar) {
        fp.d(false);
        fp.E();
    }

    @Override // uha
    public final void i(nga ngaVar, boolean z) {
    }

    @Override // uha
    public final void j(nga ngaVar, int i) {
    }

    @Override // uha
    public final void k(nga ngaVar, int i) {
    }

    @Override // uha
    public final void m(nga ngaVar, String str) {
    }

    @Override // uha
    public final void o(nga ngaVar, String str) {
        MediaController y;
        ca7 ca7Var;
        we1 we1Var = (we1) ngaVar;
        if (we1Var != null) {
            f5f.e("Must be called from the main thread.");
            ph9 ph9Var = we1Var.j;
            if (ph9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = fp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ph9Var.p(new ye1());
            f5f.e("Must be called from the main thread.");
            if (ph9Var.w()) {
                ph9.x(new njd(ph9Var, (byte) 3));
            } else {
                ph9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                tnc tncVar = PhotoViewer.r0().G2;
                if (tncVar != null) {
                    j = tncVar.S();
                }
            } else if (z && (ca7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(ca7Var);
            }
            if (j >= 0) {
                fp.x(j);
            }
            fp.d(true);
        }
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

    public /* synthetic */ vu5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vu5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public vu5(Context context, Looper looper, epb epbVar) {
        this.a = (byte) 5;
        new wff(context.getApplicationContext());
        epbVar.a(looper, null);
        epbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ vu5() {
        this.a = (byte) 1;
    }
}
