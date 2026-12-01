// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
