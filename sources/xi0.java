// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xi0 implements sj6 {
    public final sj6 a;
    public byte b = 0;
    public int c = -1;
    public int d = -1;

    public xi0(sj6 sj6Var) {
        this.a = sj6Var;
    }

    @Override // sj6
    public final void E0(int i, int i2) {
        int i3;
        if (this.b == 2 && (i3 = this.c) >= i && i3 <= i + i2) {
            this.d += i2;
            this.c = i;
        } else {
            a();
            this.c = i;
            this.d = i2;
            this.b = (byte) 2;
        }
    }

    @Override // sj6
    public final void K0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (this.b == 3 && i <= (i4 = this.d + (i3 = this.c)) && (i5 = i + i2) >= i3) {
            this.c = Math.min(i, i3);
            this.d = Math.max(i4, i5) - this.c;
        } else {
            a();
            this.c = i;
            this.d = i2;
            this.b = (byte) 3;
        }
    }

    @Override // sj6
    public final void O(int i, int i2) {
        int i3;
        if (this.b == 1 && i >= (i3 = this.c)) {
            int i4 = this.d;
            if (i <= i3 + i4) {
                this.d = i4 + i2;
                this.c = Math.min(i, i3);
                return;
            }
        }
        a();
        this.c = i;
        this.d = i2;
        this.b = (byte) 1;
    }

    public final void a() {
        byte b = this.b;
        if (b == 0) {
            return;
        }
        sj6 sj6Var = this.a;
        if (b == 1) {
            sj6Var.O(this.c, this.d);
        } else if (b == 2) {
            sj6Var.E0(this.c, this.d);
        } else if (b == 3) {
            sj6Var.K0(this.c, this.d);
        }
        this.b = (byte) 0;
    }

    @Override // sj6
    public final void x(int i, int i2) {
        a();
        this.a.x(i, i2);
    }
}
