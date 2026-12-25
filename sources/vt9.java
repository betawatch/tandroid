// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vt9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yt9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ cxc[] d;

    public /* synthetic */ vt9(yt9 yt9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, cxc[] cxcVarArr) {
        this.b = yt9Var;
        this.c = tL_starGiftUnique;
        this.d = cxcVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cxc[] cxcVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        yt9 yt9Var = this.b;
        switch (b) {
            case 0:
                er1 er1Var = yt9Var.d2;
                if (er1Var != null) {
                    cxcVarArr[0] = (cxc) er1Var.a(tL_starGiftUnique);
                }
                yt9Var.dismiss();
                break;
            default:
                yt9Var.S1.d.s(tL_starGiftUnique);
                cxc cxcVar = cxcVarArr[0];
                if (cxcVar != null) {
                    cxcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vt9(yt9 yt9Var, cxc[] cxcVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = yt9Var;
        this.d = cxcVarArr;
        this.c = tL_starGiftUnique;
    }
}
