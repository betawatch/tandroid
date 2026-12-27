// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x5b implements ws7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public x5b(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // ws7
    public final bx4 a() {
        return null;
    }

    @Override // ws7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x5b.class != obj.getClass()) {
            return false;
        }
        x5b x5bVar = (x5b) obj;
        return this.a == x5bVar.a && this.b == x5bVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // ws7
    public final void b(d67 d67Var) {
    }
}
