// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class vra extends vzb {
    public final short c;
    public final short d;

    public vra(vzb vzbVar, int i, int i2) {
        super(vzbVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // vzb
    public final void a(pk0 pk0Var, byte[] bArr) {
        pk0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
