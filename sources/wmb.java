// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wmb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jnb b;

    public /* synthetic */ wmb(jnb jnbVar, byte b) {
        this.a = b;
        this.b = jnbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jnb jnbVar = this.b;
        switch (b) {
            case 0:
                jnbVar.m1.f();
                break;
            case 1:
                jnbVar.m1.f();
                break;
            case 2:
                jnbVar.dismiss();
                i57.e0(jnbVar.a).j2(jnbVar.getContext(), jnbVar.L1, 1, jnbVar.E1, false, false);
                break;
            case 3:
                cq7.w1(jnbVar.a).N3("stickers", jnbVar.E1, 1, null);
                break;
            default:
                jnbVar.dismiss();
                i57.e0(jnbVar.a).j2(jnbVar.getContext(), jnbVar.L1, 1, jnbVar.E1, false, false);
                break;
        }
    }
}
