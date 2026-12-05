// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z3b implements fkc {
    public final /* synthetic */ o4b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ fkc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ hvb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ e97 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ z3b(o4b o4bVar, long j, boolean[] zArr, fkc fkcVar, Context context, hvb hvbVar, boolean z, String str, e97 e97Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = o4bVar;
        this.b = j;
        this.c = zArr;
        this.d = fkcVar;
        this.e = context;
        this.f = hvbVar;
        this.g = z;
        this.h = str;
        this.i = e97Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // fkc
    public final void a(Object obj) {
        fkc fkcVar = (fkc) obj;
        o4b o4bVar = this.a;
        long j = o4bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        fkc fkcVar2 = this.d;
        e97 e97Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            o4bVar.Y(e97Var, inputInvoice, tL_payments_paymentFormStars, new y2b(o4bVar, i, fkcVar, zArr, fkcVar2));
            return;
        }
        boolean j5 = kh7.s1(o4bVar.a).j5();
        Context context = this.e;
        hvb hvbVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            h6b h6bVar = new h6b(context, hvbVar, j2, this.g ? 9 : 0, this.h, new bz1(o4bVar, zArr2, e97Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, fkcVar2, fkcVar), this.m);
            h6bVar.setOnDismissListener(new lv0(o4bVar, fkcVar, zArr2, zArr, fkcVar2, (byte) 3));
            h6bVar.show();
            return;
        }
        if (fkcVar != null) {
            fkcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && fkcVar2 != null) {
            fkcVar2.a("cancelled");
            zArr[0] = true;
        }
        o4b.d0(context, hvbVar);
    }
}
