// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
