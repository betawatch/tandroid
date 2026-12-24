// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x16 implements f7b, ysa {
    public static final x16 c;
    public static final x16 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new x16(b, true);
        d = new x16(b, false);
    }

    public x16(e78 e78Var, d78 d78Var) {
        this.a = (byte) 3;
        byte b = d78Var.a;
        ByteBuffer byteBuffer = d78Var.b;
        alf.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        dh1 dh1Var = new dh1(min, bArr);
        if (e78Var.a) {
            throw new c78();
        }
        if (dh1Var.e()) {
            this.b = false;
            return;
        }
        int f = dh1Var.f(2);
        boolean e = dh1Var.e();
        if (e78Var.b) {
            throw new c78();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : dh1Var.e();
        dh1Var.m();
        if (!e78Var.d) {
            throw new c78();
        }
        if (dh1Var.e()) {
            if (!e78Var.e) {
                throw new c78();
            }
            dh1Var.m();
        }
        if (e78Var.c) {
            throw new c78();
        }
        if (f != 3) {
            dh1Var.m();
        }
        dh1Var.n(e78Var.f);
        if (f != 2 && f != 0 && !e2) {
            dh1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? j38.d4 : dh1Var.f(8)) != 0;
    }

    @Override // ysa
    public final void a(rra rraVar, int i) {
        hq.d(false);
        hq.E();
    }

    @Override // ysa
    public final void b(rra rraVar) {
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // ysa
    public final void d(rra rraVar, int i) {
    }

    @Override // ysa
    public final void e(rra rraVar) {
        hq.d(false);
        hq.E();
    }

    @Override // ysa
    public final void f(rra rraVar, boolean z) {
    }

    @Override // ysa
    public final void j(rra rraVar, int i) {
    }

    @Override // ysa
    public final void k(rra rraVar, int i) {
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

    @Override // ysa
    public final void w(rra rraVar, String str) {
    }

    @Override // ysa
    public final void z(rra rraVar, String str) {
        MediaController x;
        fi7 fi7Var;
        rg1 rg1Var = (rg1) rraVar;
        if (rg1Var != null) {
            zkf.e("Must be called from the main thread.");
            lr9 lr9Var = rg1Var.j;
            if (lr9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = hq.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            lr9Var.p(new tg1());
            zkf.e("Must be called from the main thread.");
            if (lr9Var.w()) {
                lr9.x(new vyd(lr9Var, (byte) 3));
            } else {
                lr9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                m2d m2dVar = PhotoViewer.r0().J2;
                if (m2dVar != null) {
                    j = m2dVar.S();
                }
            } else if (z && (fi7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(fi7Var);
            }
            if (j >= 0) {
                hq.x(j);
            }
            hq.d(true);
        }
    }

    public /* synthetic */ x16(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public x16(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public x16(Context context, Looper looper, f1c f1cVar) {
        this.a = (byte) 5;
        new npd(context.getApplicationContext());
        f1cVar.a(looper, null);
        f1cVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ x16() {
        this.a = (byte) 1;
    }
}
