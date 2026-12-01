// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zya {
    public final oj a;
    public final TLRPC.TL_payments_paymentFormStarGift b;
    public final nj c;

    public zya(oj ojVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift) {
        long j;
        this.a = ojVar;
        this.b = tL_payments_paymentFormStarGift;
        i2b[][] i2bVarArr = i2b.S;
        if (tL_payments_paymentFormStarGift != null) {
            ArrayList<TLRPC.TL_labeledPrice> arrayList = tL_payments_paymentFormStarGift.invoice.prices;
            int size = arrayList.size();
            int i = 0;
            j = 0;
            while (i < size) {
                TLRPC.TL_labeledPrice tL_labeledPrice = arrayList.get(i);
                i++;
                j += tL_labeledPrice.amount;
            }
        } else {
            j = 0;
        }
        oj ojVar2 = oj.a;
        if (ojVar == ojVar2) {
            this.c = nj.h(j, ojVar2);
            return;
        }
        oj ojVar3 = oj.b;
        if (ojVar == ojVar3) {
            this.c = nj.j(j, ojVar3);
        } else {
            this.c = nj.j(0L, ojVar2);
        }
    }
}
