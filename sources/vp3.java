// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vp3 implements c7c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // c7c
    public final void b(n28 n28Var, int i, int i2) {
        n28Var.O(i);
    }

    @Override // c7c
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

    @Override // c7c
    public final /* synthetic */ void e(int i, n28 n28Var) {
        psb.b(this, n28Var, i);
    }

    @Override // c7c
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override // c7c
    public final void d(long j) {
    }

    @Override // c7c
    public final void g(jq4 jq4Var) {
    }

    @Override // c7c
    public final void a(long j, int i, int i2, int i3, b7c b7cVar) {
    }
}
