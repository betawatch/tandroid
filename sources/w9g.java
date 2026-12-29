// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w9g extends u75 {
    public static final mp m = new mp("Auth.Api.Identity.SignIn.API", new sy5(8), new kp());
    public final String l;

    public w9g(Context context, qag qagVar) {
        super(context, m, qagVar, t75.c);
        this.l = y9g.a();
    }

    public static hua f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new np(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : p0i.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new np(Status.r);
        }
        if (!status2.b()) {
            throw new np(status2);
        }
        Parcelable.Creator<hua> creator2 = hua.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        hua huaVar = (hua) (byteArrayExtra2 != null ? p0i.a(byteArrayExtra2, creator2) : null);
        if (huaVar != null) {
            return huaVar;
        }
        throw new np(status);
    }
}
