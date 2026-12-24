// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vu9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yu9 b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;
    public final /* synthetic */ kyc[] d;

    public /* synthetic */ vu9(yu9 yu9Var, TL_stars.TL_starGiftUnique tL_starGiftUnique, kyc[] kycVarArr) {
        this.b = yu9Var;
        this.c = tL_starGiftUnique;
        this.d = kycVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kyc[] kycVarArr = this.d;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        yu9 yu9Var = this.b;
        switch (b) {
            case 0:
                gr1 gr1Var = yu9Var.d2;
                if (gr1Var != null) {
                    kycVarArr[0] = (kyc) gr1Var.a(tL_starGiftUnique);
                }
                yu9Var.dismiss();
                break;
            default:
                yu9Var.S1.d.s(tL_starGiftUnique);
                kyc kycVar = kycVarArr[0];
                if (kycVar != null) {
                    kycVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vu9(yu9 yu9Var, kyc[] kycVarArr, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        this.b = yu9Var;
        this.d = kycVarArr;
        this.c = tL_starGiftUnique;
    }
}
