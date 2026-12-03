// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vra extends wzb {
    public final short c;
    public final short d;

    public vra(wzb wzbVar, int i, int i2) {
        super(wzbVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override // wzb
    public final void a(ok0 ok0Var, byte[] bArr) {
        ok0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
