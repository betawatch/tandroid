// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xne implements gv7 {
    public static final xne a = new xne();
    public static final qc4 b = new qc4("imageFormat", m00.n(nsb.q(qsd.class, new kqd(1))));
    public static final qc4 c = new qc4("originalImageSize", m00.n(nsb.q(qsd.class, new kqd(2))));
    public static final qc4 d = new qc4("compressedImageSize", m00.n(nsb.q(qsd.class, new kqd(3))));
    public static final qc4 e = new qc4("isOdmlImage", m00.n(nsb.q(qsd.class, new kqd(4))));

    @Override // u44
    public final void a(Object obj, Object obj2) {
        ydf ydfVar = (ydf) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ydfVar.a);
        hv7Var.a(c, ydfVar.b);
        hv7Var.a(d, null);
        hv7Var.a(e, null);
    }
}
