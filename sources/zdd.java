// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zdd extends x25 {
    public static final yn m = new yn("Auth.Api.Identity.SignIn.API", new su5(8), new wn());
    public final String l;

    public zdd(Context context, ted tedVar) {
        super(context, m, tedVar, w25.c);
        this.l = bed.a();
    }

    public static ypa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new zn(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : a4f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new zn(Status.r);
        }
        if (!status2.b()) {
            throw new zn(status2);
        }
        Parcelable.Creator<ypa> creator2 = ypa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        ypa ypaVar = (ypa) (byteArrayExtra2 != null ? a4f.a(byteArrayExtra2, creator2) : null);
        if (ypaVar != null) {
            return ypaVar;
        }
        throw new zn(status);
    }
}
