// default package

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zed extends q35 {
    public static final mo m = new mo("Auth.Api.Identity.SignIn.API", new lv5(8), new ko());
    public final String l;

    public zed(Context context, tfd tfdVar) {
        super(context, m, tfdVar, p35.c);
        this.l = bfd.a();
    }

    public static oqa f(Intent intent) {
        Status status = Status.h;
        if (intent == null) {
            throw new no(status);
        }
        Parcelable.Creator<Status> creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        Status status2 = (Status) (byteArrayExtra == null ? null : y4f.a(byteArrayExtra, creator));
        if (status2 == null) {
            throw new no(Status.r);
        }
        if (!status2.b()) {
            throw new no(status2);
        }
        Parcelable.Creator<oqa> creator2 = oqa.CREATOR;
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
        oqa oqaVar = (oqa) (byteArrayExtra2 != null ? y4f.a(byteArrayExtra2, creator2) : null);
        if (oqaVar != null) {
            return oqaVar;
        }
        throw new no(status);
    }
}
