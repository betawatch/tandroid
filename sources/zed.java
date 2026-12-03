// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class zed extends s35 {
    public static final no m = new no("Auth.Api.Identity.SignIn.API", new nv5(8), new lo());
    public final String l;

    public zed(Context context, tfd tfdVar) {
        super(context, m, tfdVar, r35.c);
        this.l = bfd.a();
    }

    public static pqa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new oo(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : y4f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new oo(Status.r);
        }
        if (!status2.b()) {
            throw new oo(status2);
        }
        Parcelable.Creator<pqa> creator2 = pqa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        pqa pqaVar = (pqa) (byteArrayExtra2 != null ? y4f.a(byteArrayExtra2, creator2) : null);
        if (pqaVar != null) {
            return pqaVar;
        }
        throw new oo(status);
    }
}
