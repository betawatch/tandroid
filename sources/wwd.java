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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wwd extends yb5 {
    public final GoogleSignInOptions F;

    public wwd(Context context, Looper looper, am4 am4Var, GoogleSignInOptions googleSignInOptions, ec5 ec5Var, fc5 fc5Var) {
        super(91, am4Var, ec5Var, fc5Var, context, looper);
        yc5 yc5Var;
        Set<Scope> set = (Set) am4Var.c;
        if (googleSignInOptions != null) {
            yc5Var = new yc5();
            yc5Var.a = new HashSet();
            yc5Var.h = new HashMap();
            yc5Var.a = new HashSet(googleSignInOptions.b);
            yc5Var.b = googleSignInOptions.e;
            yc5Var.c = googleSignInOptions.f;
            yc5Var.d = googleSignInOptions.d;
            yc5Var.e = googleSignInOptions.h;
            yc5Var.f = googleSignInOptions.c;
            yc5Var.g = googleSignInOptions.n;
            yc5Var.h = GoogleSignInOptions.d(googleSignInOptions.r);
            yc5Var.i = googleSignInOptions.s;
        } else {
            yc5Var = new yc5();
            yc5Var.a = new HashSet();
            yc5Var.h = new HashMap();
        }
        yc5Var.i = pwd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = yc5Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = yc5Var.a;
        if (hashSet2.contains(GoogleSignInOptions.I)) {
            Scope scope2 = GoogleSignInOptions.H;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (yc5Var.d && (yc5Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), yc5Var.f, yc5Var.d, yc5Var.b, yc5Var.c, yc5Var.e, yc5Var.g, yc5Var.h, yc5Var.i);
    }

    @Override // dj0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof gxd ? (gxd) queryLocalInterface : new gxd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // dj0
    public final int i() {
        return 12451000;
    }

    @Override // dj0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // dj0
    public final Intent m() {
        return exd.a(this.h, this.F);
    }

    @Override // dj0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
