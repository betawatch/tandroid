// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z72 implements g62, ud, xk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;

    public /* synthetic */ z72(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override // xk7
    public final void a(String str) {
        this.b.a(str);
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new xo8(messageMedia));
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 1:
                if (xkcVar != null) {
                    xkcVar.a(Boolean.FALSE);
                    break;
                }
                break;
            default:
                xkcVar.a(ceVar.h(i, true, true));
                break;
        }
    }
}
