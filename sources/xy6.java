// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class xy6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz6 b;
    public final /* synthetic */ byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xy6(zz6 zz6Var, int i, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 2;
        switch (this.a) {
            case 0:
                zz6 zz6Var = this.b;
                Long[] lArr = zz6Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b2 = this.c;
                lArr[b2] = valueOf;
                if (!(tLObject instanceof f6d)) {
                    if (tLObject instanceof e6d) {
                        e6d e6dVar = (e6d) tLObject;
                        zz6Var.H0[b2] = e6dVar.hash;
                        zz6Var.I0[b2] = e6dVar.statuses;
                        zz6Var.getMessagesStorage().a.b(new lg4(zz6Var, b2, e6dVar, (byte) 7));
                        nm.h3(new mz6(zz6Var, b));
                        break;
                    }
                } else {
                    zz6Var.L0[b2] = false;
                    break;
                }
                break;
            case 1:
                this.b.B1(this.c, tLObject instanceof ggd ? ((ggd) tLObject).gifs : null, true, 0, true);
                break;
            default:
                byte b3 = this.c;
                if (b3 == 3 || b3 == 7) {
                    if (tLObject instanceof ygd) {
                        r2 = ((ygd) tLObject).stickers;
                    }
                } else if (b3 == 2) {
                    if (tLObject instanceof ped) {
                        r2 = ((ped) tLObject).stickers;
                    }
                } else if (tLObject instanceof yfd) {
                    r2 = ((yfd) tLObject).stickers;
                }
                this.b.B1(b3, r2, false, 0, true);
                break;
        }
    }
}
