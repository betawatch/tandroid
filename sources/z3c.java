// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class z3c extends v06 {
    public final StringBuilder e;

    public z3c() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // v06
    public final v06 s() {
        v06.t(this.e);
        return this;
    }

    @Override // v06
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
