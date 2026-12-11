// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z4b implements xkc {
    public final /* synthetic */ o5b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ xkc d;
    public final /* synthetic */ Context e;
    public final /* synthetic */ ewb f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ ca7 i;
    public final /* synthetic */ TLRPC.InputInvoice j;
    public final /* synthetic */ TLRPC.TL_payments_paymentFormStars k;
    public final /* synthetic */ int l;
    public final /* synthetic */ long m;

    public /* synthetic */ z4b(o5b o5bVar, long j, boolean[] zArr, xkc xkcVar, Context context, ewb ewbVar, boolean z, String str, ca7 ca7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, int i, long j2) {
        this.a = o5bVar;
        this.b = j;
        this.c = zArr;
        this.d = xkcVar;
        this.e = context;
        this.f = ewbVar;
        this.g = z;
        this.h = str;
        this.i = ca7Var;
        this.j = inputInvoice;
        this.k = tL_payments_paymentFormStars;
        this.l = i;
        this.m = j2;
    }

    @Override // xkc
    public final void a(Object obj) {
        xkc xkcVar = (xkc) obj;
        o5b o5bVar = this.a;
        long j = o5bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.c;
        xkc xkcVar2 = this.d;
        ca7 ca7Var = this.i;
        TLRPC.InputInvoice inputInvoice = this.j;
        TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars = this.k;
        int i = this.l;
        if (j >= j2) {
            o5bVar.Y(ca7Var, inputInvoice, tL_payments_paymentFormStars, new y3b(o5bVar, i, xkcVar, zArr, xkcVar2));
            return;
        }
        boolean j5 = li7.s1(o5bVar.a).j5();
        Context context = this.e;
        ewb ewbVar = this.f;
        if (j5) {
            boolean[] zArr2 = {false};
            i7b i7bVar = new i7b(context, ewbVar, j2, this.g ? 9 : 0, this.h, new hz1(o5bVar, zArr2, ca7Var, inputInvoice, tL_payments_paymentFormStars, zArr, i, xkcVar2, xkcVar), this.m);
            i7bVar.setOnDismissListener(new vv0(o5bVar, xkcVar, zArr2, zArr, xkcVar2, (byte) 3));
            i7bVar.show();
            return;
        }
        if (xkcVar != null) {
            xkcVar.a(Boolean.FALSE);
        }
        if (!zArr[0] && xkcVar2 != null) {
            xkcVar2.a("cancelled");
            zArr[0] = true;
        }
        o5b.d0(context, ewbVar);
    }
}
