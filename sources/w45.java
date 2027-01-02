// default package

import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class w45 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;

    public /* synthetic */ w45(c cVar, byte b) {
        this.a = b;
        this.b = cVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c cVar = this.b;
        switch (b) {
            case 0:
                yud yudVar = (yud) obj;
                cVar.F = -1;
                if (yudVar != null) {
                    cVar.i = Boolean.valueOf(yudVar.has_balance);
                    cVar.j = yudVar.url;
                }
                Boolean bool = cVar.i;
                if (bool != null && bool.booleanValue() && !TextUtils.isEmpty(cVar.j)) {
                    cVar.Z();
                    break;
                }
                break;
            case 1:
                ecd ecdVar = (ecd) obj;
                bvb bvbVar = (bvb) obj2;
                cVar.D = -1;
                if (ecdVar == null) {
                    StringBuilder sb = new StringBuilder("requesting gasless info: ");
                    sb.append(bvbVar != null ? bvbVar.text : "NULL_ERROR");
                    c.o(sb.toString());
                    cVar.s0();
                    break;
                } else {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (ecdVar instanceof fcd) {
                        ecd ecdVar2 = cVar.e;
                        if ((ecdVar2 instanceof fcd) && cVar.l) {
                            fcd fcdVar = (fcd) ecdVar2;
                            fcd fcdVar2 = (fcd) ecdVar;
                            if (currentTimeMillis - cVar.k < 30000) {
                                fcdVar2.balance = fcdVar.balance;
                            } else {
                                cVar.l = false;
                            }
                            cVar.e = ecdVar;
                            cVar.b0();
                            cVar.Z();
                            cVar.s0();
                            break;
                        }
                    }
                    cVar.l = false;
                    cVar.e = ecdVar;
                    cVar.b0();
                    cVar.Z();
                    cVar.s0();
                }
                break;
            default:
                k8d k8dVar = (k8d) obj;
                bvb bvbVar2 = (bvb) obj2;
                cVar.E = -1;
                if (k8dVar != null) {
                    Utilities.d.b(new of4(cVar, k8dVar, (byte) 27));
                    break;
                } else {
                    StringBuilder sb2 = new StringBuilder("requesting gasless info: ");
                    sb2.append(bvbVar2 != null ? bvbVar2.text : "NULL_ERROR");
                    c.o(sb2.toString());
                    break;
                }
        }
    }
}
