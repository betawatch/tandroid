// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wpa implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bta b;
    public final /* synthetic */ int c;

    public /* synthetic */ wpa(bta btaVar, int i, byte b) {
        this.a = b;
        this.b = btaVar;
        this.c = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.c;
        bta btaVar = this.b;
        switch (b) {
            case 0:
                btaVar.T2 = i;
                lr1 lr1Var = btaVar.T1;
                lr1Var.E(lr1Var.getCurrentPosition() + (i > btaVar.w1() ? 1 : -1));
                break;
            case 1:
                btaVar.T2 = i;
                lr1 lr1Var2 = btaVar.T1;
                lr1Var2.E(lr1Var2.getCurrentPosition() + (i > btaVar.w1() ? 1 : -1));
                break;
            case 2:
                btaVar.T2 = i;
                lr1 lr1Var3 = btaVar.T1;
                lr1Var3.E(lr1Var3.getCurrentPosition() + (i > btaVar.w1() ? 1 : -1));
                break;
            default:
                btaVar.T2 = i;
                lr1 lr1Var4 = btaVar.T1;
                lr1Var4.E(lr1Var4.getCurrentPosition() + (i > btaVar.w1() ? 1 : -1));
                break;
        }
    }
}
