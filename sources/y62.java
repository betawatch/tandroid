// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class y62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k72 b;
    public final /* synthetic */ em0 c;

    public /* synthetic */ y62(k72 k72Var, em0 em0Var, byte b) {
        this.a = b;
        this.b = k72Var;
        this.c = em0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        em0 em0Var = this.c;
        k72 k72Var = this.b;
        switch (b) {
            case 0:
                ni9 ni9Var = k72Var.N;
                View L1 = ni9Var.L1(em0Var);
                if (!(L1 instanceof cj9)) {
                    ni9Var.j3.O(false);
                    break;
                } else {
                    ((cj9) L1).h(em0Var, ni9Var.getMapDelegate());
                    break;
                }
            case 1:
                k72Var.N.i5(em0Var, 0);
                break;
            case 2:
                k72Var.N.i5(em0Var, 1);
                break;
            case 3:
                k72Var.N.i5(em0Var, 2);
                break;
            case 4:
                k72Var.N.i5(em0Var, 3);
                break;
            case 5:
                k72Var.N.h5(em0Var, new akc());
                break;
            case 6:
                ni9 ni9Var2 = k72Var.N;
                ArrayList arrayList = ni9.D4;
                vic vicVar = new vic();
                vicVar.caption_text = new fsc();
                ni9Var2.g5(this.c, vicVar, 0, 0, false, false);
                break;
            case 7:
                ni9 ni9Var3 = k72Var.N;
                ArrayList arrayList2 = ni9.D4;
                ekc ekcVar = new ekc();
                ekcVar.caption_text = new fsc();
                ni9Var3.g5(this.c, ekcVar, 0, 0, false, false);
                break;
            case 8:
                k72Var.N.h5(em0Var, new dkc());
                break;
            default:
                k72Var.N.h5(em0Var, new ljc());
                break;
        }
    }
}
