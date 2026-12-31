// default package

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vxg extends xcg {
    public final /* synthetic */ byte b;
    public final /* synthetic */ TaskCompletionSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vxg(TaskCompletionSource taskCompletionSource, byte b) {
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

    @Override // xcg
    public final boolean e(Parcel parcel, int i) {
        byte b = this.b;
        TaskCompletionSource taskCompletionSource = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    Status status = (Status) gug.a(parcel, Status.CREATOR);
                    Location location = (Location) gug.a(parcel, Location.CREATOR);
                    gug.b(parcel);
                    jci.a(status, location, taskCompletionSource);
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ph6 ph6Var = (ph6) gug.a(parcel, ph6.CREATOR);
                    gug.b(parcel);
                    Status status2 = ph6Var.a;
                    oh6 oh6Var = new oh6();
                    oh6Var.a = ph6Var;
                    jci.a(status2, oh6Var, taskCompletionSource);
                    break;
                }
                break;
        }
        return true;
    }
}
