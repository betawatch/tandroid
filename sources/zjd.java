// default package

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zjd extends th0 {
    public final /* synthetic */ byte q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjd(phd phdVar, byte b) {
        super(y50.a, phdVar);
        this.q = b;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult, uh0
    public final /* bridge */ /* synthetic */ void a(en9 en9Var) {
        a(en9Var);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ en9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override // th0
    public final void n(z55 z55Var) {
        switch (this.q) {
            case 0:
                tjd tjdVar = (tjd) z55Var;
                dkd dkdVar = (dkd) tjdVar.k();
                wjd wjdVar = new wjd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = tjdVar.F;
                Parcel e = dkdVar.e();
                int i = qjd.a;
                e.writeStrongBinder(wjdVar);
                qjd.c(e, googleSignInOptions);
                dkdVar.f(e, sv7.m1);
                break;
            default:
                tjd tjdVar2 = (tjd) z55Var;
                dkd dkdVar2 = (dkd) tjdVar2.k();
                wjd wjdVar2 = new wjd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = tjdVar2.F;
                Parcel e2 = dkdVar2.e();
                int i2 = qjd.a;
                e2.writeStrongBinder(wjdVar2);
                qjd.c(e2, googleSignInOptions2);
                dkdVar2.f(e2, sv7.n1);
                break;
        }
    }
}
