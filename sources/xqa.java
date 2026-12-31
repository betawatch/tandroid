// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class xqa implements gj7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public xqa(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // gj7
    public final qq4 a() {
        return null;
    }

    @Override // gj7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xqa.class != obj.getClass()) {
            return false;
        }
        xqa xqaVar = (xqa) obj;
        return this.a == xqaVar.a && this.b == xqaVar.b;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.a) + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // gj7
    public final void b(cx6 cx6Var) {
    }
}
