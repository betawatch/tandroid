// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xxd extends scd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xxd(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // scd
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) hud.a(parcel, Status.CREATOR);
                    Location location = (Location) hud.a(parcel, Location.CREATOR);
                    hud.b(parcel);
                    z8f.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    kj6 kj6Var = (kj6) hud.a(parcel, kj6.CREATOR);
                    hud.b(parcel);
                    Status status2 = kj6Var.a;
                    jj6 jj6Var = new jj6();
                    jj6Var.a = kj6Var;
                    z8f.a(status2, jj6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
