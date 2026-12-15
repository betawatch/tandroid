// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xrd implements ai1 {
    public final ood a;

    public xrd(ood oodVar) {
        this.a = oodVar;
    }

    @Override // ai1
    public final void a(kud kudVar) {
        n7f.i(kudVar, "channel must not be null");
    }

    @Override // ai1
    public final void b(kud kudVar) {
        n7f.i(kudVar, "channel must not be null");
    }

    @Override // ai1
    public final void c(kud kudVar) {
        n7f.i(kudVar, "channel must not be null");
    }

    @Override // ai1
    public final void d(kud kudVar) {
        n7f.i(kudVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && xrd.class == obj.getClass() && this.a == ((xrd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
