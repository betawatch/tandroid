// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zo3 implements o4c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // o4c
    public final void b(b08 b08Var, int i, int i2) {
        b08Var.O(i);
    }

    @Override // o4c
    public final int c(i73 i73Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = i73Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // o4c
    public final /* synthetic */ void e(int i, b08 b08Var) {
        mqb.b(this, b08Var, i);
    }

    @Override // o4c
    public final int f(i73 i73Var, int i, boolean z) {
        return c(i73Var, i, z);
    }

    @Override // o4c
    public final void d(long j) {
    }

    @Override // o4c
    public final void g(ip4 ip4Var) {
    }

    @Override // o4c
    public final void a(long j, int i, int i2, int i3, n4c n4cVar) {
    }
}
