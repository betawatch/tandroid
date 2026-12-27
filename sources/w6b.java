// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class w6b implements kt7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public w6b(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // kt7
    public final cx4 a() {
        return null;
    }

    @Override // kt7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w6b.class != obj.getClass()) {
            return false;
        }
        w6b w6bVar = (w6b) obj;
        return this.a == w6bVar.a && this.b == w6bVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // kt7
    public final void b(r67 r67Var) {
    }
}
