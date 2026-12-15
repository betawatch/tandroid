// default package

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vv5 implements nxa, kja {
    public static final vv5 c;
    public static final vv5 d;
    public final /* synthetic */ byte a;
    public boolean b;

    static {
        byte b = 0;
        c = new vv5(b, true);
        d = new vv5(b, false);
    }

    public vv5(oz7 oz7Var, nz7 nz7Var) {
        this.a = (byte) 3;
        byte b = nz7Var.a;
        ByteBuffer byteBuffer = nz7Var.b;
        o7f.f(b == 6 || b == 3);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(min, bArr);
        if (oz7Var.a) {
            throw new mz7();
        }
        if (nf1Var.e()) {
            this.b = false;
            return;
        }
        int f = nf1Var.f(2);
        boolean e = nf1Var.e();
        if (oz7Var.b) {
            throw new mz7();
        }
        if (!e) {
            this.b = true;
            return;
        }
        boolean e2 = (f == 3 || f == 0) ? true : nf1Var.e();
        nf1Var.m();
        if (!oz7Var.d) {
            throw new mz7();
        }
        if (nf1Var.e()) {
            if (!oz7Var.e) {
                throw new mz7();
            }
            nf1Var.m();
        }
        if (oz7Var.c) {
            throw new mz7();
        }
        if (f != 3) {
            nf1Var.m();
        }
        nf1Var.n(oz7Var.f);
        if (f != 2 && f != 0 && !e2) {
            nf1Var.n(3);
        }
        this.b = ((f == 3 || f == 0) ? uv7.d4 : nf1Var.f(8)) != 0;
    }

    @Override // kja
    public final void C(dia diaVar, String str) {
    }

    @Override // kja
    public final void D(dia diaVar, String str) {
        MediaController y;
        db7 db7Var;
        af1 af1Var = (af1) diaVar;
        if (af1Var != null) {
            n7f.e("Must be called from the main thread.");
            xi9 xi9Var = af1Var.j;
            if (xi9Var == null) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            xi9Var.p(new cf1());
            n7f.e("Must be called from the main thread.");
            if (xi9Var.w()) {
                xi9.x(new uld(xi9Var, (byte) 3));
            } else {
                xi9.t();
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                xpc xpcVar = PhotoViewer.r0().G2;
                if (xpcVar != null) {
                    j = xpcVar.S();
                }
            } else if (z && (db7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(db7Var);
            }
            if (j >= 0) {
                gp.x(j);
            }
            gp.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override // kja
    public final void f(dia diaVar, int i) {
        gp.d(false);
        gp.E();
    }

    @Override // kja
    public final void j(dia diaVar) {
    }

    @Override // kja
    public final void l(dia diaVar, int i) {
    }

    @Override // kja
    public final void r(dia diaVar) {
        gp.d(false);
        gp.E();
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

    @Override // kja
    public final void u(dia diaVar, boolean z) {
    }

    @Override // kja
    public final void w(dia diaVar, int i) {
    }

    @Override // kja
    public final void y(dia diaVar, int i) {
    }

    public /* synthetic */ vv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public vv5(Context context, Looper looper, crb crbVar) {
        this.a = (byte) 5;
        new cif(context.getApplicationContext());
        crbVar.a(looper, null);
        crbVar.a(Looper.getMainLooper(), null);
    }

    public /* synthetic */ vv5() {
        this.a = (byte) 1;
    }
}
