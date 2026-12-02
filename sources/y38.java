// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
