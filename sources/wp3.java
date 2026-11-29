// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wp3 implements y4c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // y4c
    public final void b(n08 n08Var, int i, int i2) {
        n08Var.O(i);
    }

    @Override // y4c
    public final int c(h83 h83Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = h83Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // y4c
    public final /* synthetic */ void e(int i, n08 n08Var) {
        yqb.b(this, n08Var, i);
    }

    @Override // y4c
    public final int f(h83 h83Var, int i, boolean z) {
        return c(h83Var, i, z);
    }

    @Override // y4c
    public final void d(long j) {
    }

    @Override // y4c
    public final void g(np4 np4Var) {
    }

    @Override // y4c
    public final void a(long j, int i, int i2, int i3, x4c x4cVar) {
    }
}
