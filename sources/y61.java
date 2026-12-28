// default package

import android.net.Uri;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class y61 extends qh0 {
    public final x61 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y61(byte[] bArr) {
        super(false);
        x61 x61Var = new x61(bArr);
        this.a = x61Var;
        evh.f(bArr.length > 0);
    }

    @Override // h93
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // h93
    public final Uri getUri() {
        return this.b;
    }

    @Override // h93
    public final long open(n93 n93Var) {
        transferInitializing(n93Var);
        Uri uri = n93Var.a;
        long j = n93Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = n93Var.e;
        if (j2 > bArr.length) {
            throw new k93(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(n93Var);
        return j != -1 ? j : this.e;
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.e;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.c;
        bArr2.getClass();
        System.arraycopy(bArr2, this.d, bArr, i, min);
        this.d += min;
        this.e -= min;
        bytesTransferred(min);
        return min;
    }
}
