// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yq3 implements dac {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // dac
    public final void b(o58 o58Var, int i, int i2) {
        o58Var.O(i);
    }

    @Override // dac
    public final int c(g93 g93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = g93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // dac
    public final /* synthetic */ void e(int i, o58 o58Var) {
        gwb.b(this, o58Var, i);
    }

    @Override // dac
    public final int f(g93 g93Var, int i, boolean z) {
        return c(g93Var, i, z);
    }

    @Override // dac
    public final void d(long j) {
    }

    @Override // dac
    public final void g(sr4 sr4Var) {
    }

    @Override // dac
    public final void a(long j, int i, int i2, int i3, cac cacVar) {
    }
}
