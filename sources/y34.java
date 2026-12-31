// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class y34 implements ps5 {
    public final boolean a;

    public y34(boolean z) {
        this.a = z;
    }

    @Override // ps5
    public final cs7 b() {
        return null;
    }

    @Override // ps5
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.a ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
