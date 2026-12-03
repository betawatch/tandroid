// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zwa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0b b;
    public final /* synthetic */ int c;

    public /* synthetic */ zwa(p0b p0bVar, int i, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.L2 = i;
                yya yyaVar = p0bVar.Q1;
                yyaVar.D(yyaVar.getCurrentPosition() + (i > p0bVar.r1() ? 1 : -1));
                break;
            case 1:
                p0bVar.L2 = i;
                yya yyaVar2 = p0bVar.Q1;
                yyaVar2.D(yyaVar2.getCurrentPosition() + (i > p0bVar.r1() ? 1 : -1));
                break;
            case 2:
                p0bVar.L2 = i;
                yya yyaVar3 = p0bVar.Q1;
                yyaVar3.D(yyaVar3.getCurrentPosition() + (i > p0bVar.r1() ? 1 : -1));
                break;
            default:
                p0bVar.L2 = i;
                yya yyaVar4 = p0bVar.Q1;
                yyaVar4.D(yyaVar4.getCurrentPosition() + (i > p0bVar.r1() ? 1 : -1));
                break;
        }
    }
}
