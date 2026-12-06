// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y44 implements qt5 {
    public final boolean a;

    public y44(boolean z) {
        this.a = z;
    }

    @Override // qt5
    public final ft7 b() {
        return null;
    }

    @Override // qt5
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
