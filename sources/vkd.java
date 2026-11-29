// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vkd extends c4 {
    public static final Parcelable.Creator<vkd> CREATOR = new lhd((byte) 24);
    public final omd a;
    public final int b;
    public final int c;
    public final int d;

    public vkd(omd omdVar, int i, int i2, int i3) {
        this.a = omdVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(oh1 oh1Var) {
        omd omdVar = this.a;
        int i = this.b;
        if (i == 1) {
            oh1Var.a(omdVar);
            return;
        }
        if (i == 2) {
            oh1Var.b(omdVar);
            return;
        }
        if (i == 3) {
            oh1Var.c(omdVar);
        } else {
            if (i == 4) {
                oh1Var.d(omdVar);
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
        StringBuilder l = yqb.l("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        l.append(num2);
        l.append(", appErrorCode=");
        l.append(this.d);
        l.append("]");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        m1f.s(parcel, r);
    }
}
