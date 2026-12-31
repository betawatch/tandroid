// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jfa b;

    public /* synthetic */ yea(jfa jfaVar, byte b) {
        this.a = b;
        this.b = jfaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jfa jfaVar = this.b;
        switch (b) {
            case 0:
                jfaVar.j0();
                break;
            case 1:
                j4h.u(jfaVar.getParentActivity(), rf6.M0(2131752077, null));
                break;
            default:
                jfaVar.c.j3.O(true);
                break;
        }
    }
}
