// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
