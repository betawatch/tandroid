// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xjd extends th0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xjd(nhd nhdVar, byte b) {
        super(y50.a, nhdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(dn9 dn9Var) {
        a(dn9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ dn9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // th0
    public final void n(y55 y55Var) {
        switch (this.q) {
            case 0:
                rjd rjdVar = (rjd) y55Var;
                bkd bkdVar = (bkd) rjdVar.k();
                ujd ujdVar = new ujd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = rjdVar.F;
                Parcel e = bkdVar.e();
                int i = ojd.a;
                e.writeStrongBinder(ujdVar);
                ojd.c(e, googleSignInOptions);
                bkdVar.f(e, rv7.m1);
                break;
            default:
                rjd rjdVar2 = (rjd) y55Var;
                bkd bkdVar2 = (bkd) rjdVar2.k();
                ujd ujdVar2 = new ujd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = rjdVar2.F;
                Parcel e2 = bkdVar2.e();
                int i2 = ojd.a;
                e2.writeStrongBinder(ujdVar2);
                ojd.c(e2, googleSignInOptions2);
                bkdVar2.f(e2, rv7.n1);
                break;
        }
    }
}
