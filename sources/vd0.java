// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vd0 implements sb1 {
    public final ud0[] a;

    public vd0(ud0[] ud0VarArr) {
        this.a = ud0VarArr;
    }

    @Override // sb1
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (ud0 ud0Var : this.a) {
            gr3 gr3Var = ud0Var.f;
            if (gr3Var == null) {
                yv5.e("handle");
                throw null;
            }
            gr3Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
