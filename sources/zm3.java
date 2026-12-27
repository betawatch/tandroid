// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm3 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yp3 b;

    public /* synthetic */ zm3(yp3 yp3Var, byte b) {
        this.a = b;
        this.b = yp3Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        yp3 yp3Var = this.b;
        switch (b) {
            case 0:
                yp3Var.T1 = (Long) obj;
                yp3Var.y5();
                break;
            default:
                yp3Var.y4((TL_account.TL_birthday) obj);
                break;
        }
    }
}
