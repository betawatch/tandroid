// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yce extends xrd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yce(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // xrd
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) i9e.a(parcel, Status.CREATOR);
                    Location location = (Location) i9e.a(parcel, Location.CREATOR);
                    i9e.b(parcel);
                    nof.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    zq6 zq6Var = (zq6) i9e.a(parcel, zq6.CREATOR);
                    i9e.b(parcel);
                    Status status2 = zq6Var.a;
                    yq6 yq6Var = new yq6();
                    yq6Var.a = zq6Var;
                    nof.a(status2, yq6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
