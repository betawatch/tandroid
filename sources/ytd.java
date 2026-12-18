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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ytd extends jpd {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public ytd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!hof.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(nk4.p(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // jpd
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
                Status status = (Status) gud.a(parcel, Status.CREATOR);
                ej0 ej0Var = (ej0) gud.a(parcel, ej0.CREATOR);
                gud.b(parcel);
                amf.a(status, ej0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    tmb a = tmb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(tmb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    di4 a2 = baf.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        esd esdVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        rud.a.a("Revoking access", new Object[0]);
                        String e3 = tmb.a(context).e("refreshToken");
                        rud.b(context);
                        if (!z) {
                            pud pudVar = new pud(esdVar, (byte) 1);
                            esdVar.b.d(1, pudVar);
                            basePendingResult = pudVar;
                        } else if (e3 == null) {
                            hj0 hj0Var = dud.c;
                            Status status2 = new Status(4, null, null, null);
                            mif.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new tsd(status2);
                            basePendingResult.a(status2);
                        } else {
                            dud dudVar = new dud(e3);
                            new Thread(dudVar).start();
                            basePendingResult = dudVar.b;
                        }
                        g2e.a(basePendingResult, new qtd());
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    sud.o1(revocationBoundService).w1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
