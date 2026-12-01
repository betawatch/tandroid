// default package

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xpa extends t25 {
    public final boolean F;
    public final ef4 G;
    public final Bundle H;
    public final Integer I;

    public xpa(Context context, Looper looper, ef4 ef4Var, Bundle bundle, a35 a35Var, b35 b35Var) {
        super(44, ef4Var, a35Var, b35Var, context, looper);
        this.F = true;
        this.G = ef4Var;
        this.H = bundle;
        this.I = (Integer) ef4Var.h;
    }

    public final void B(ibd ibdVar) {
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount b = "<<default account>>".equals(account.name) ? bab.a(this.h).b() : null;
            Integer num = this.I;
            w1f.h(num);
            sdd sddVar = new sdd(2, account, num.intValue(), b);
            add addVar = (add) k();
            fdd fddVar = new fdd(1, sddVar);
            Parcel c = addVar.c();
            ncd.b(c, fddVar);
            ncd.c(c, ibdVar);
            addVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                ibdVar.U(new ldd(1, new zt2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof add ? (add) queryLocalInterface : new add(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override // sg0
    public final Bundle h() {
        ef4 ef4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ef4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ef4Var.a);
        }
        return bundle;
    }

    @Override // sg0
    public final int i() {
        return 12451000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // sg0
    public final boolean w() {
        return this.F;
    }
}
