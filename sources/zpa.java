// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zpa extends ypa {
    public final /* synthetic */ aqa H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpa(aqa aqaVar, Context context, int i) {
        super(aqaVar.e, context, i, false);
        this.H = aqaVar;
    }

    @Override // ypa, yd9
    public final void f() {
        super.f();
        aqa aqaVar = this.H;
        bqa bqaVar = aqaVar.e;
        int i = aqaVar.a;
        int[] iArr = bqa.v2;
        xoa R = bqaVar.R(i);
        if (R != null && R.n.getVisibility() == 0) {
            aqaVar.d.f();
        }
        if (R != null) {
            tna tnaVar = R.w;
            fdb fdbVar = this.s;
            tnaVar.e(fdbVar != null && (fdbVar.k() || (bqaVar.f0() && this.s.g() > 0)), true);
        }
    }
}
