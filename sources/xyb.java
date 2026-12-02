// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class xyb extends kx5 {
    public final StringBuilder e;

    public xyb() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // kx5
    public final kx5 s() {
        kx5.t(this.e);
        return this;
    }

    @Override // kx5
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
