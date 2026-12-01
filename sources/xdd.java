// default package

import android.content.Context;
import android.os.Binder;
import android.os.Parcel;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.json.JSONException;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xdd extends m9d {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public xdd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!u7f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(of4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // m9d
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        String e;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) fed.a(parcel, Status.CREATOR);
                th0 th0Var = (th0) fed.a(parcel, th0.CREATOR);
                fed.b(parcel);
                q5f.a(status, th0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    bab a = bab.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(bab.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    oc4 a2 = ste.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        gcd gcdVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        qed.a.a("Revoking access", new Object[0]);
                        String e3 = bab.a(context).e("refreshToken");
                        qed.b(context);
                        if (!z) {
                            oed oedVar = new oed(gcdVar, (byte) 1);
                            gcdVar.b.d(1, oedVar);
                            basePendingResult = oedVar;
                        } else if (e3 == null) {
                            wh0 wh0Var = ced.c;
                            Status status2 = new Status(4, null, null, null);
                            w1f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new vcd(status2);
                            basePendingResult.a(status2);
                        } else {
                            ced cedVar = new ced(e3);
                            new Thread(cedVar).start();
                            basePendingResult = cedVar.b;
                        }
                        lmd.a(basePendingResult, new lof((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    red.c1(revocationBoundService).d1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xdd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
