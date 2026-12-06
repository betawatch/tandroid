// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zpd extends c4 {
    public static final Parcelable.Creator<zpd> CREATOR = new pmd((byte) 24);
    public final trd a;
    public final int b;
    public final int c;
    public final int d;

    public zpd(trd trdVar, int i, int i2, int i3) {
        this.a = trdVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(vh1 vh1Var) {
        trd trdVar = this.a;
        int i = this.b;
        if (i == 1) {
            vh1Var.a(trdVar);
            return;
        }
        if (i == 2) {
            vh1Var.b(trdVar);
            return;
        }
        if (i == 3) {
            vh1Var.c(trdVar);
        } else {
            if (i == 4) {
                vh1Var.d(trdVar);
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
        StringBuilder l = pvb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        l.append(num2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        u6f.s(parcel, r);
    }
}
