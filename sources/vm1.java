// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vm1 {
    public static final um1 b = new um1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof vm1) {
            return this.a.equals(((vm1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof tm1) {
            return ((tm1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
