// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kv1 b;
    public final /* synthetic */ tub c;

    public /* synthetic */ yu1(kv1 kv1Var, tub tubVar, byte b) {
        this.a = b;
        this.b = kv1Var;
        this.c = tubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tub tubVar = this.c;
        kv1 kv1Var = this.b;
        switch (b) {
            case 0:
                u41.b0(kv1Var.a).Q(R.raw.contact_check, 36, ki6.a0(null, null, 2131742182, tubVar.title)).k(true);
                break;
            case 1:
                kv1Var.i(tubVar);
                break;
            case 2:
                kv1Var.a(tubVar);
                break;
            default:
                kv1Var.a.La(tubVar);
                break;
        }
    }
}
