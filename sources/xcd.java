// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xcd extends y15 {
    public static final zn m = new zn("Auth.Api.Identity.SignIn.API", new ut5(8), new xn());
    public final String l;

    public xcd(Context context, rdd rddVar) {
        super(context, m, rddVar, x15.c);
        this.l = zcd.a();
    }

    public static roa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new ao(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : v2f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new ao(Status.r);
        }
        if (!status2.b()) {
            throw new ao(status2);
        }
        Parcelable.Creator<roa> creator2 = roa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        roa roaVar = (roa) (byteArrayExtra2 != null ? v2f.a(byteArrayExtra2, creator2) : null);
        if (roaVar != null) {
            return roaVar;
        }
        throw new ao(status);
    }
}
