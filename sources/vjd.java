// default package

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class vjd extends b65 {
    public final GoogleSignInOptions F;

    public vjd(Context context, Looper looper, hh4 hh4Var, GoogleSignInOptions googleSignInOptions, i65 i65Var, j65 j65Var) {
        super(91, hh4Var, i65Var, j65Var, context, looper);
        b75 b75Var;
        Set<Scope> set = (Set) hh4Var.c;
        if (googleSignInOptions != null) {
            b75Var = new b75();
            b75Var.a = new HashSet();
            b75Var.h = new HashMap();
            b75Var.a = new HashSet(googleSignInOptions.b);
            b75Var.b = googleSignInOptions.e;
            b75Var.c = googleSignInOptions.f;
            b75Var.d = googleSignInOptions.d;
            b75Var.e = googleSignInOptions.h;
            b75Var.f = googleSignInOptions.c;
            b75Var.g = googleSignInOptions.n;
            b75Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            b75Var.i = googleSignInOptions.s;
        } else {
            b75Var = new b75();
            b75Var.a = new HashSet();
            b75Var.h = new HashMap();
        }
        b75Var.i = ojd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = b75Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = b75Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (b75Var.d && (b75Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), b75Var.f, b75Var.d, b75Var.b, b75Var.c, b75Var.e, b75Var.g, b75Var.h, b75Var.i);
    }

    @Override // rh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof fkd ? (fkd) queryLocalInterface : new fkd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // rh0
    public final int i() {
        return 12451000;
    }

    @Override // rh0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // rh0
    public final Intent m() {
        return dkd.a(this.h, this.F);
    }

    @Override // rh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
