// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class we6 {
    public final Object a;
    public w41 b = new w41();
    public boolean c;
    public boolean d;

    public we6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || we6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((we6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
