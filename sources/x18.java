// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class x18 implements fy2 {
    public final /* synthetic */ po1 a;

    public x18(po1 po1Var) {
        this.a = po1Var;
    }

    @Override // fy2
    public final sy2 getContext() {
        return z34.a;
    }

    @Override // fy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof ah9;
        po1 po1Var = this.a;
        if (z) {
            po1Var.a(null, ((ah9) obj).a);
        } else {
            po1Var.a(obj, null);
        }
    }
}
