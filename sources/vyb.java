// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vyb extends lx5 {
    public final StringBuilder e;

    public vyb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // lx5
    public final lx5 s() {
        lx5.t(this.e);
        return this;
    }

    @Override // lx5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
