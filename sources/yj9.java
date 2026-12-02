// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yj9 extends fz5 {
    public final gz5 e;

    public yj9(gz5 gz5Var) {
        this.e = gz5Var;
    }

    @Override // fz5
    public final boolean k() {
        return false;
    }

    @Override // fz5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof or2;
        gz5 gz5Var = this.e;
        if (z) {
            gz5Var.resumeWith(k4f.a(((or2) v).a));
        } else {
            gz5Var.resumeWith(wld.a(v));
        }
    }
}
