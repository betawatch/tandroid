// default package

import android.net.Uri;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class z61 extends qh0 {
    public final y61 a;
    public Uri b;
    public byte[] c;
    public int d;
    public int e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z61(byte[] bArr) {
        super(false);
        y61 y61Var = new y61(bArr);
        this.a = y61Var;
        wyh.f(bArr.length > 0);
    }

    @Override // i93
    public final void close() {
        if (this.f) {
            this.f = false;
            transferEnded();
        }
        this.b = null;
        this.c = null;
    }

    @Override // i93
    public final Uri getUri() {
        return this.b;
    }

    @Override // i93
    public final long open(o93 o93Var) {
        transferInitializing(o93Var);
        Uri uri = o93Var.a;
        long j = o93Var.f;
        this.b = uri;
        byte[] bArr = this.a.a;
        this.c = bArr;
        long j2 = o93Var.e;
        if (j2 > bArr.length) {
            throw new l93(2008);
        }
        int i = (int) j2;
        this.d = i;
        int length = bArr.length - i;
        this.e = length;
        if (j != -1) {
            this.e = (int) Math.min(length, j);
        }
        this.f = true;
        transferStarted(o93Var);
        return j != -1 ? j : this.e;
    }

    @Override // a93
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
