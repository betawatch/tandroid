// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class voe extends j16 {
    public final StringBuilder e;

    public voe() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // j16
    public final j16 s() {
        j16.t(this.e);
        return this;
    }

    @Override // j16
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
