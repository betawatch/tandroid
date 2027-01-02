// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vhg extends ci0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vhg(nfg nfgVar, byte b) {
        super(m60.a, nfgVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, di0
    public final /* bridge */ /* synthetic */ void a(ve9 ve9Var) {
        a(ve9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ ve9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // ci0
    public final void n(a35 a35Var) {
        switch (this.q) {
            case 0:
                phg phgVar = (phg) a35Var;
                zhg zhgVar = (zhg) phgVar.k();
                shg shgVar = new shg(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = phgVar.F;
                Parcel e = zhgVar.e();
                int i = mhg.a;
                e.writeStrongBinder(shgVar);
                mhg.c(e, googleSignInOptions);
                zhgVar.f(e, jq7.m1);
                break;
            default:
                phg phgVar2 = (phg) a35Var;
                zhg zhgVar2 = (zhg) phgVar2.k();
                shg shgVar2 = new shg(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = phgVar2.F;
                Parcel e2 = zhgVar2.e();
                int i2 = mhg.a;
                e2.writeStrongBinder(shgVar2);
                mhg.c(e2, googleSignInOptions2);
                zhgVar2.f(e2, jq7.n1);
                break;
        }
    }
}
