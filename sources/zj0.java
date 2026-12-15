// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zj0 extends f4c {
    public final int c;
    public final int d;

    public zj0(f4c f4cVar, int i, int i2) {
        super(f4cVar);
        this.c = i;
        this.d = i2;
    }

    @Override // f4c
    public final void a(al0 al0Var, byte[] bArr) {
        int i = 0;
        while (true) {
            int i2 = this.d;
            if (i >= i2) {
                return;
            }
            if (i == 0 || (i == 31 && i2 <= 62)) {
                al0Var.b(31, 5);
                if (i2 > 62) {
                    al0Var.b(i2 - 31, 16);
                } else if (i == 0) {
                    al0Var.b(Math.min(i2, 31), 5);
                } else {
                    al0Var.b(i2 - 31, 5);
                }
            }
            al0Var.b(bArr[this.c + i], 8);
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
