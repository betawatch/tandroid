// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xu implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ss7 d;

    public /* synthetic */ xu(gg7 gg7Var, long j, int i) {
        this.d = gg7Var;
        this.b = j;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new bb7(ss7Var, (Object) tLObject, this.c, this.b, (byte) 2));
                break;
            default:
                gg7 gg7Var = (gg7) ss7Var;
                gg7Var.q5.remove(this.b + "_" + this.c);
                if (jxbVar == null && tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ xu(l lVar, int i, long j) {
        this.d = lVar;
        this.c = i;
        this.b = j;
    }
}
