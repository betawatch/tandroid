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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vcd extends j8d {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public vcd(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!p6f.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(se4.o(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // j8d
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
                Status status = (Status) ddd.a(parcel, Status.CREATOR);
                jh0 jh0Var = (jh0) ddd.a(parcel, jh0.CREATOR);
                ddd.b(parcel);
                n4f.a(status, jh0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    x8b a = x8b.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(x8b.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    sb4 a2 = nse.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        dbd dbdVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        odd.a.a("Revoking access", new Object[0]);
                        String e3 = x8b.a(context).e("refreshToken");
                        odd.b(context);
                        if (!z) {
                            mdd mddVar = new mdd(dbdVar, (byte) 1);
                            dbdVar.b.d(1, mddVar);
                            basePendingResult = mddVar;
                        } else if (e3 == null) {
                            mh0 mh0Var = add.c;
                            Status status2 = new Status(4, null, null, null);
                            r0f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new sbd(status2);
                            basePendingResult.a(status2);
                        } else {
                            add addVar = new add(e3);
                            new Thread(addVar).start();
                            basePendingResult = addVar.b;
                        }
                        ild.a(basePendingResult, new jnf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    pdd.x1(revocationBoundService).B1();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vcd(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
