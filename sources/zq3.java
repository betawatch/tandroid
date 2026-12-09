// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zq3 implements jac {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // jac
    public final void b(z58 z58Var, int i, int i2) {
        z58Var.O(i);
    }

    @Override // jac
    public final int c(i93 i93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = i93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // jac
    public final /* synthetic */ void e(int i, z58 z58Var) {
        kwb.b(this, z58Var, i);
    }

    @Override // jac
    public final int f(i93 i93Var, int i, boolean z) {
        return c(i93Var, i, z);
    }

    @Override // jac
    public final void d(long j) {
    }

    @Override // jac
    public final void g(ur4 ur4Var) {
    }

    @Override // jac
    public final void a(long j, int i, int i2, int i3, iac iacVar) {
    }
}
