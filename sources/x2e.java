// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class x2e extends c4 {
    public static final Parcelable.Creator<x2e> CREATOR = new pzd((byte) 24);
    public final q4e a;
    public final int b;
    public final int c;
    public final int d;

    public x2e(q4e q4eVar, int i, int i2, int i3) {
        this.a = q4eVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ui1 ui1Var) {
        q4e q4eVar = this.a;
        int i = this.b;
        if (i == 1) {
            ui1Var.a(q4eVar);
            return;
        }
        if (i == 2) {
            ui1Var.b(q4eVar);
            return;
        }
        if (i == 3) {
            ui1Var.c(q4eVar);
        } else {
            if (i == 4) {
                ui1Var.d(q4eVar);
                return;
            }
            Log.w("ChannelEventParcelable", "Unknown type: " + i);
        }
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int i = this.b;
        String num = i != 1 ? i != 2 ? i != 3 ? i != 4 ? Integer.toString(i) : "OUTPUT_CLOSED" : "INPUT_CLOSED" : "CHANNEL_CLOSED" : "CHANNEL_OPENED";
        int i2 = this.c;
        String num2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? Integer.toString(i2) : "CLOSE_REASON_LOCAL_CLOSE" : "CLOSE_REASON_REMOTE_CLOSE" : "CLOSE_REASON_DISCONNECTED" : "CLOSE_REASON_NORMAL";
        StringBuilder j = cyb.j("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        j.append(num2);
        j.append(", appErrorCode=");
        j.append(this.d);
        j.append("]");
        return j.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        hkf.s(parcel, r);
    }
}
