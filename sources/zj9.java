// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zj9 extends fz5 {
    public final vb1 e;

    public zj9(vb1 vb1Var) {
        this.e = vb1Var;
    }

    @Override // fz5
    public final boolean k() {
        return false;
    }

    @Override // fz5
    public final void l(Throwable th) {
        this.e.resumeWith(gfc.a);
    }
}
