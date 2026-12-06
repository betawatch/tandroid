// default package

import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wq3 implements p9c {
    public final byte[] a = new byte[TLObject.FLAG_12];

    @Override // p9c
    public final void b(r48 r48Var, int i, int i2) {
        r48Var.O(i);
    }

    @Override // p9c
    public final int c(d93 d93Var, int i, boolean z) {
        byte[] bArr = this.a;
        int read = d93Var.read(bArr, 0, Math.min(bArr.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p9c
    public final /* synthetic */ void e(int i, r48 r48Var) {
        pvb.b(this, r48Var, i);
    }

    @Override // p9c
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override // p9c
    public final void d(long j) {
    }

    @Override // p9c
    public final void g(or4 or4Var) {
    }

    @Override // p9c
    public final void a(long j, int i, int i2, int i3, o9c o9cVar) {
    }
}
