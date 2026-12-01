// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wp3 implements a7c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // a7c
    public final void b(m28 m28Var, int i, int i2) {
        m28Var.O(i);
    }

    @Override // a7c
    public final int c(f83 f83Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = f83Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // a7c
    public final /* synthetic */ void e(int i, m28 m28Var) {
        nsb.b(this, m28Var, i);
    }

    @Override // a7c
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override // a7c
    public final void d(long j) {
    }

    @Override // a7c
    public final void g(kq4 kq4Var) {
    }

    @Override // a7c
    public final void a(long j, int i, int i2, int i3, z6c z6cVar) {
    }
}
