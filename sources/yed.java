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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yed extends mad {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public yed(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!v8f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(jg4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // mad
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
                Status status = (Status) gfd.a(parcel, Status.CREATOR);
                gi0 gi0Var = (gi0) gfd.a(parcel, gi0.CREATOR);
                gfd.b(parcel);
                q6f.a(status, gi0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    vab a = vab.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(vab.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    jd4 a2 = sue.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        gdd gddVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        rfd.a.a("Revoking access", new Object[0]);
                        String e3 = vab.a(context).e("refreshToken");
                        rfd.b(context);
                        if (!z) {
                            pfd pfdVar = new pfd(gddVar, (byte) 1);
                            gddVar.b.d(1, pfdVar);
                            basePendingResult = pfdVar;
                        } else if (e3 == null) {
                            ji0 ji0Var = dfd.c;
                            Status status2 = new Status(4, null, null, null);
                            v2f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new vdd(status2);
                            basePendingResult.a(status2);
                        } else {
                            dfd dfdVar = new dfd(e3);
                            new Thread(dfdVar).start();
                            basePendingResult = dfdVar.b;
                        }
                        mnd.a(basePendingResult, new mpf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    sfd.c1(revocationBoundService).d1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yed(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
