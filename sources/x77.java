// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x77 {
    public final Object a;
    public final byte b;

    public x77(Object obj) {
        this.a = obj;
        if (obj instanceof String) {
            this.b = (byte) 1;
        } else if (obj instanceof x87) {
            this.b = (byte) 2;
        } else {
            le8.d();
            throw null;
        }
    }
}
