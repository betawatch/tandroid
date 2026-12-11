// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wva implements il7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public wva(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // il7
    public final sr4 a() {
        return null;
    }

    @Override // il7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wva.class != obj.getClass()) {
            return false;
        }
        wva wvaVar = (wva) obj;
        return this.a == wvaVar.a && this.b == wvaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // il7
    public final void b(sy6 sy6Var) {
    }
}
