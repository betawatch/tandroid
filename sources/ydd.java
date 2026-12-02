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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ydd extends n9d {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public ydd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!v7f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(nf4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // n9d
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
                Status status = (Status) ged.a(parcel, Status.CREATOR);
                th0 th0Var = (th0) ged.a(parcel, th0.CREATOR);
                ged.b(parcel);
                r5f.a(status, th0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    cab a = cab.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(cab.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    nc4 a2 = tte.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        hcd hcdVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        red.a.a("Revoking access", new Object[0]);
                        String e3 = cab.a(context).e("refreshToken");
                        red.b(context);
                        if (!z) {
                            ped pedVar = new ped(hcdVar, (byte) 1);
                            hcdVar.b.d(1, pedVar);
                            basePendingResult = pedVar;
                        } else if (e3 == null) {
                            wh0 wh0Var = ded.c;
                            Status status2 = new Status(4, null, null, null);
                            x1f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new wcd(status2);
                            basePendingResult.a(status2);
                        } else {
                            ded dedVar = new ded(e3);
                            new Thread(dedVar).start();
                            basePendingResult = dedVar.b;
                        }
                        mmd.a(basePendingResult, new mof((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    sed.c1(revocationBoundService).d1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
