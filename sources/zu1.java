// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv1 b;
    public final /* synthetic */ bxb c;

    public /* synthetic */ zu1(kv1 kv1Var, bxb bxbVar, byte b) {
        this.a = b;
        this.b = kv1Var;
        this.c = bxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.c;
        kv1 kv1Var = this.b;
        switch (b) {
            case 0:
                v41.b0(kv1Var.a).Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131742147, bxbVar.title)).k(true);
                break;
            case 1:
                kv1Var.i(bxbVar);
                break;
            case 2:
                kv1Var.a(bxbVar);
                break;
            default:
                kv1Var.a.La(bxbVar);
                break;
        }
    }
}
