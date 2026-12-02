// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
