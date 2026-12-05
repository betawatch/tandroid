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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xgd extends w35 {
    public final GoogleSignInOptions F;

    public xgd(Context context, Looper looper, jg4 jg4Var, GoogleSignInOptions googleSignInOptions, d45 d45Var, e45 e45Var) {
        super(91, jg4Var, d45Var, e45Var, context, looper);
        w45 w45Var;
        Set<Scope> set = (Set) jg4Var.c;
        if (googleSignInOptions != null) {
            w45Var = new w45();
            w45Var.a = new HashSet();
            w45Var.h = new HashMap();
            w45Var.a = new HashSet(googleSignInOptions.b);
            w45Var.b = googleSignInOptions.e;
            w45Var.c = googleSignInOptions.f;
            w45Var.d = googleSignInOptions.d;
            w45Var.e = googleSignInOptions.h;
            w45Var.f = googleSignInOptions.c;
            w45Var.g = googleSignInOptions.n;
            w45Var.h = GoogleSignInOptions.c(googleSignInOptions.r);
            w45Var.i = googleSignInOptions.s;
        } else {
            w45Var = new w45();
            w45Var.a = new HashSet();
            w45Var.h = new HashMap();
        }
        w45Var.i = qgd.a();
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = w45Var.a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        HashSet hashSet2 = w45Var.a;
        if (hashSet2.contains(GoogleSignInOptions.F)) {
            Scope scope2 = GoogleSignInOptions.E;
            if (hashSet2.contains(scope2)) {
                hashSet2.remove(scope2);
            }
        }
        if (w45Var.d && (w45Var.f == null || !hashSet2.isEmpty())) {
            hashSet2.add(GoogleSignInOptions.y);
        }
        this.F = new GoogleSignInOptions(3, new ArrayList(hashSet2), w45Var.f, w45Var.d, w45Var.b, w45Var.c, w45Var.e, w45Var.g, w45Var.h, w45Var.i);
    }

    @Override // gh0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return queryLocalInterface instanceof hhd ? (hhd) queryLocalInterface : new hhd(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService", (byte) 2);
    }

    @Override // gh0
    public final int i() {
        return 12451000;
    }

    @Override // gh0
    public final String l() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // gh0
    public final Intent m() {
        return fhd.a(this.h, this.F);
    }

    @Override // gh0
    public final String n() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }
}
