// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wva extends f4c {
    public final short c;
    public final short d;

    public wva(f4c f4cVar, int i, int i2) {
        super(f4cVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // f4c
    public final void a(al0 al0Var, byte[] bArr) {
        al0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
