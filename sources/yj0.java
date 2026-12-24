// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yj0 extends z6c {
    public final int c;
    public final int d;

    public yj0(z6c z6cVar, int i, int i2) {
        super(z6cVar);
        this.c = i;
        this.d = i2;
    }

    @Override // z6c
    public final void a(zk0 zk0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                zk0Var.b(31, 5);
                if (i2 > 62) {
                    zk0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    zk0Var.b(Math.min(i2, 31), 5);
                } else {
                    zk0Var.b(i2 - 31, 5);
                }
            }
            zk0Var.b(bArr[this.c + i], 8);
            i++;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(this.c);
        sb.append("::");
        sb.append((r1 + this.d) - 1);
        sb.append('>');
        return sb.toString();
    }
}
