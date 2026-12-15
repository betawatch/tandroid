// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zzd extends ted {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(TaskCompletionSource taskCompletionSource, byte b) {
        super("com.google.android.gms.location.internal.ILocationStatusCallback", (byte) 8);
        this.b = b;
        switch (b) {
            case 1:
                this.c = taskCompletionSource;
                super("com.google.android.gms.location.internal.ISettingsCallbacks", (byte) 8);
                break;
            default:
                this.c = taskCompletionSource;
                break;
        }
    }

    @Override // ted
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) iwd.a(parcel, Status.CREATOR);
                    Location location = (Location) iwd.a(parcel, Location.CREATOR);
                    iwd.b(parcel);
                    dbf.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ik6 ik6Var = (ik6) iwd.a(parcel, ik6.CREATOR);
                    iwd.b(parcel);
                    Status status2 = ik6Var.a;
                    hk6 hk6Var = new hk6();
                    hk6Var.a = ik6Var;
                    dbf.a(status2, hk6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
