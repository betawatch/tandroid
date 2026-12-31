// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xy6 {
    public final Object a;
    public final byte b;

    public xy6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof xz6) {
            this.b = (byte) 2;
        } else {
            h58.d();
            throw null;
        }
    }
}
