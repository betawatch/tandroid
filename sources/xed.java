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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xed extends lad {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public xed(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!u8f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(ig4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // lad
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
                Status status = (Status) ffd.a(parcel, Status.CREATOR);
                gi0 gi0Var = (gi0) ffd.a(parcel, gi0.CREATOR);
                ffd.b(parcel);
                p6f.a(status, gi0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    uab a = uab.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(uab.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    id4 a2 = rue.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        fdd fddVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        qfd.a.a("Revoking access", new Object[0]);
                        String e3 = uab.a(context).e("refreshToken");
                        qfd.b(context);
                        if (!z) {
                            ofd ofdVar = new ofd(fddVar, (byte) 1);
                            fddVar.b.d(1, ofdVar);
                            basePendingResult = ofdVar;
                        } else if (e3 == null) {
                            ji0 ji0Var = cfd.c;
                            Status status2 = new Status(4, null, null, null);
                            u2f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new udd(status2);
                            basePendingResult.a(status2);
                        } else {
                            cfd cfdVar = new cfd(e3);
                            new Thread(cfdVar).start();
                            basePendingResult = cfdVar.b;
                        }
                        lnd.a(basePendingResult, new lpf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    rfd.c1(revocationBoundService).d1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xed(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
