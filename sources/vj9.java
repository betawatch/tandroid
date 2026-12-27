// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ek9 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ vj9(ek9 ek9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ek9Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        ek9 ek9Var = this.b;
        switch (b) {
            case 0:
                q28.f(ek9Var.b).d(new vj9(ek9Var, tLObject, (byte) 1));
                break;
            default:
                ek9Var.b(tLObject);
                break;
        }
    }
}
