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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class whd extends h55 {
    public final GoogleSignInOptions F;

    public whd(Context context, Looper looper, rg4 rg4Var, GoogleSignInOptions googleSignInOptions, n55 n55Var, o55 o55Var) {
        super(91, rg4Var, n55Var, o55Var, context, looper);
        g65 g65Var;
        Set<Scope> set = (Set) rg4Var.c;
        if (googleSignInOptions != null) {
            g65Var = new g65();
            g65Var.a = new HashSet();
            g65Var.h = new HashMap();
            g65Var.a = new HashSet(googleSignInOptions.b);
            g65Var.b = googleSignInOptions.e;
            g65Var.c = googleSignInOptions.f;
            g65Var.d = googleSignInOptions.d;
            g65Var.e = googleSignInOptions.h;
            g65Var.f = googleSignInOptions.c;
            g65Var.g = googleSignInOptions.n;
            g65Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            g65Var.i = googleSignInOptions.s;
        } else {
            g65Var = new g65();
            g65Var.a = new HashSet();
            g65Var.h = new HashMap();
        }
        g65Var.i = phd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = g65Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = g65Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (g65Var.d && (g65Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), g65Var.f, g65Var.d, g65Var.b, g65Var.c, g65Var.e, g65Var.g, g65Var.h, g65Var.i);
    }

    @Override // qh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof gid ? (gid) queryLocalInterface : new gid(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // qh0
    public final int i() {
        return 12451000;
    }

    @Override // qh0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // qh0
    public final Intent m() {
        return eid.a(this.h, this.F);
    }

    @Override // qh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
