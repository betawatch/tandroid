// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class y34 implements gs5 {
    public final boolean a;

    public y34(boolean z) {
        this.a = z;
    }

    @Override // gs5
    public final vq7 b() {
        return null;
    }

    @Override // gs5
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
