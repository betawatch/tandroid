// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ypa implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;

    public /* synthetic */ ypa(bta btaVar, byte b) {
        this.a = b;
        this.b = btaVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        a9c a9cVar;
        byte b = this.a;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                ((Boolean) obj).booleanValue();
                btaVar.dismiss();
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    btaVar.P0 = true;
                }
                btaVar.dismiss();
                break;
            case 2:
                qrd qrdVar = (qrd) obj;
                if (qrdVar != null) {
                    btaVar.s3 = qrdVar.sample_attributes;
                    btaVar.t3 = qrdVar.prices;
                    btaVar.u3 = qrdVar.next_prices;
                    btaVar.f2();
                    break;
                } else {
                    btaVar.getClass();
                    break;
                }
            default:
                btc btcVar = (btc) obj;
                btaVar.K2 = false;
                btaVar.L2 = true;
                if (btcVar != null) {
                    btaVar.q3 = Boolean.valueOf(btcVar.unsaved);
                    n57 n57Var = btaVar.E2;
                    if (n57Var != null && (a9cVar = n57Var.k) != null) {
                        b9c b9cVar = a9cVar.action;
                        if (b9cVar instanceof gcc) {
                            gcc gccVar = (gcc) b9cVar;
                            boolean z = gccVar.saved;
                            boolean z2 = !btcVar.unsaved;
                            if (z != z2) {
                                gccVar.saved = z2;
                            }
                        } else if (b9cVar instanceof ccc) {
                            ccc cccVar = (ccc) b9cVar;
                            boolean z3 = cccVar.saved;
                            boolean z4 = !btcVar.unsaved;
                            if (z3 != z4) {
                                cccVar.saved = z4;
                            }
                        }
                        btaVar.m2(n57Var, null);
                        break;
                    }
                }
                break;
        }
    }
}
