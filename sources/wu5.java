// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wu5 implements ewa, cia {
    public static final wu5 c;
    public static final wu5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new wu5(b, true);
        d = new wu5(b, false);
    }

    public wu5(yy7 yy7Var, xy7 xy7Var) {
        this.a = (byte) 3;
        byte b = xy7Var.a;
        ByteBuffer byteBuffer = xy7Var.b;
        p5f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        kf1 kf1Var = new kf1(min, bArr);
        if (yy7Var.a) {
            throw new wy7();
        }
        if (kf1Var.e()) {
            this.b = false;
            return;
        }
        int f = kf1Var.f(2);
        boolean e = kf1Var.e();
        if (yy7Var.b) {
            throw new wy7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : kf1Var.e();
        kf1Var.m();
        if (!yy7Var.d) {
            throw new wy7();
        }
        if (kf1Var.e()) {
            if (!yy7Var.e) {
                throw new wy7();
            }
            kf1Var.m();
        }
        if (yy7Var.c) {
            throw new wy7();
        }
        if (f != 3) {
            kf1Var.m();
        }
        kf1Var.n(yy7Var.f);
        if (f != 2 && f != 0 && !e2) {
            kf1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? dv7.d4 : kf1Var.f(8)) != 0;
    }

    @Override // cia
    public final void B(vga vgaVar) {
        fp.d(false);
        fp.E();
    }

    @Override // cia
    public final void C(vga vgaVar, boolean z) {
    }

    @Override // cia
    public final void D(vga vgaVar, int i) {
    }

    @Override // cia
    public final void K(vga vgaVar, int i) {
    }

    @Override // cia
    public final void O(vga vgaVar, String str) {
    }

    @Override // cia
    public final void P(vga vgaVar, String str) {
        MediaController z;
        pa7 pa7Var;
        xe1 xe1Var = (xe1) vgaVar;
        if (xe1Var != null) {
            o5f.e("Must be called from the main thread.");
            yh9 yh9Var = xe1Var.j;
            if (yh9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = fp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            yh9Var.p(new ze1());
            o5f.e("Must be called from the main thread.");
            if (yh9Var.w()) {
                yh9.x(new vjd(yh9Var, (byte) 3));
            } else {
                yh9.t();
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                doc docVar = PhotoViewer.r0().G2;
                if (docVar != null) {
                    j = docVar.S();
                }
            } else if (z2 && (pa7Var = (z = MediaController.z()).v0) != null) {
                j = z.B(pa7Var);
            }
            if (j >= 0) {
                fp.x(j);
            }
            fp.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // cia
    public final void l(vga vgaVar, int i) {
        fp.d(false);
        fp.E();
    }

    @Override // cia
    public final void m(vga vgaVar) {
    }

    @Override // cia
    public final void p(vga vgaVar, int i) {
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

    public /* synthetic */ wu5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public wu5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public wu5(Context context, Looper looper, ipb ipbVar) {
        this.a = (byte) 5;
        new egf(context.getApplicationContext());
        ipbVar.a(looper, null);
        ipbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ wu5() {
        this.a = (byte) 1;
    }
}
