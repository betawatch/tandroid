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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xid extends ked {
    public final /* synthetic */ byte b = 1;
    public final Object c;

    public xid(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 2);
        this.c = revocationBoundService;
    }

    public final void T() {
        if (!adf.a((RevocationBoundService) this.c, Binder.getCallingUid())) {
            throw new SecurityException(go4.n(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        }
    }

    @Override // ked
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
                Status status = (Status) fjd.a(parcel, Status.CREATOR);
                si0 si0Var = (si0) fjd.a(parcel, si0.CREATOR);
                fjd.b(parcel);
                taf.a(status, si0Var, (TaskCompletionSource) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    T();
                    ueb a = ueb.a(revocationBoundService);
                    GoogleSignInAccount b2 = a.b();
                    GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.w;
                    if (b2 != null) {
                        String e2 = a.e("defaultGoogleSignInAccount");
                        if (!TextUtils.isEmpty(e2) && (e = a.e(ueb.f("googleSignInOptions", e2))) != null) {
                            try {
                                googleSignInOptions = GoogleSignInOptions.b(e);
                            } catch (JSONException unused) {
                            }
                        }
                        googleSignInOptions = null;
                    }
                    ne4 a2 = xye.a(revocationBoundService, googleSignInOptions);
                    if (b2 != null) {
                        ehd ehdVar = a2.i;
                        Context context = a2.a;
                        boolean z = a2.l() == 3;
                        qjd.a.a("Revoking access", new Object[0]);
                        String e3 = ueb.a(context).e("refreshToken");
                        qjd.b(context);
                        if (!z) {
                            ojd ojdVar = new ojd(ehdVar, (byte) 1);
                            ehdVar.b.d(1, ojdVar);
                            basePendingResult = ojdVar;
                        } else if (e3 == null) {
                            vi0 vi0Var = cjd.c;
                            Status status2 = new Status(4, null, null, null);
                            z6f.a("Status code must not be SUCCESS", !status2.b());
                            basePendingResult = new thd(status2);
                            basePendingResult.a(status2);
                        } else {
                            cjd cjdVar = new cjd(e3);
                            new Thread(cjdVar).start();
                            basePendingResult = cjdVar.b;
                        }
                        krd.a(basePendingResult, new ktf((byte) 29));
                    } else {
                        a2.k();
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    T();
                    rjd.P2(revocationBoundService).Q2();
                }
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xid(TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 2);
        this.c = taskCompletionSource;
    }
}
