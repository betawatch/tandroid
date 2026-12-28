// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ye6 {
    public final Object a;
    public e51 b = new e51();
    public boolean c;
    public boolean d;

    public ye6(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ye6.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ye6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
