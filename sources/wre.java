// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wre extends k16 {
    public final StringBuilder e;

    public wre() {
        super(4, (byte) 2);
        this.e = new StringBuilder();
    }

    @Override // k16
    public final k16 s() {
        k16.t(this.e);
        return this;
    }

    @Override // k16
    public final String toString() {
        return "<!--" + this.e.toString() + "-->";
    }
}
