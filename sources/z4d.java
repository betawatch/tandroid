// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z4d implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5d b;

    public /* synthetic */ z4d(d5d d5dVar, byte b) {
        this.a = b;
        this.b = d5dVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        n7 n7Var;
        byte b = this.a;
        d5d d5dVar = this.b;
        switch (b) {
            case 0:
                d5dVar.g0((String) obj);
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj;
                if (!d5dVar.isFinished && (n7Var = d5dVar.O) != null) {
                    if (user != null) {
                        bm.w1(n7Var);
                        d5dVar.n0(null, user);
                        break;
                    } else {
                        bm.f3(new a5d(d5dVar, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }
}
