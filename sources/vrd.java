// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vrd implements ai1 {
    public final mod a;

    public vrd(mod modVar) {
        this.a = modVar;
    }

    @Override // ai1
    public final void a(iud iudVar) {
        l7f.i(iudVar, "channel must not be null");
    }

    @Override // ai1
    public final void b(iud iudVar) {
        l7f.i(iudVar, "channel must not be null");
    }

    @Override // ai1
    public final void c(iud iudVar) {
        l7f.i(iudVar, "channel must not be null");
    }

    @Override // ai1
    public final void d(iud iudVar) {
        l7f.i(iudVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && vrd.class == obj.getClass() && this.a == ((vrd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
