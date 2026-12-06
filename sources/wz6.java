// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class wz6 {
    public final Object a;
    public final byte b;

    public wz6(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof x07) {
            this.b = (byte) 2;
        } else {
            hb8.i();
            throw null;
        }
    }
}
