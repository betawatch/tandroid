// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class y38 implements dy2 {
    public final /* synthetic */ do1 a;

    public y38(do1 do1Var) {
        this.a = do1Var;
    }

    @Override // dy2
    public final qy2 getContext() {
        return c44.a;
    }

    @Override // dy2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof bj9;
        do1 do1Var = this.a;
        if (z) {
            do1Var.a(null, ((bj9) obj).a);
        } else {
            do1Var.a(obj, null);
        }
    }
}
