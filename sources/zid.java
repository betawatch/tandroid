// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zid extends a65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new yx5(8), new yo());
    public final String l;

    public zid(Context context, tjd tjdVar) {
        super(context, m, tjdVar, z55.c);
        this.l = bjd.a();
    }

    public static gua f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new bp(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : d9f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new bp(Status.r);
        }
        if (!status2.b()) {
            throw new bp(status2);
        }
        Parcelable.Creator<gua> creator2 = gua.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        gua guaVar = (gua) (byteArrayExtra2 != null ? d9f.a(byteArrayExtra2, creator2) : null);
        if (guaVar != null) {
            return guaVar;
        }
        throw new bp(status);
    }
}
