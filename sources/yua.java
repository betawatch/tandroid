// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yua implements jk7 {
    public final float a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public yua(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // jk7
    public final mr4 a() {
        return null;
    }

    @Override // jk7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yua.class != obj.getClass()) {
            return false;
        }
        yua yuaVar = (yua) obj;
        return this.a == yuaVar.a && this.b == yuaVar.b;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.a).hashCode() + 527) * 31) + this.b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + ((int) this.b);
    }

    @Override // jk7
    public final void b(tx6 tx6Var) {
    }
}
