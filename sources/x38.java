// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class x38 implements dy2 {
    public final /* synthetic */ do1 a;

    public x38(do1 do1Var) {
        this.a = do1Var;
    }

    @Override // dy2
    public final qy2 getContext() {
        return d44.a;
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
