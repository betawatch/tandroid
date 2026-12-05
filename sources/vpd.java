// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vpd extends c4 {
    public static final Parcelable.Creator<vpd> CREATOR = new kmd((byte) 24);
    public final ord a;
    public final int b;
    public final int c;
    public final int d;

    public vpd(ord ordVar, int i, int i2, int i3) {
        this.a = ordVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(ph1 ph1Var) {
        ord ordVar = this.a;
        int i = this.b;
        if (i == 1) {
            ph1Var.a(ordVar);
            return;
        }
        if (i == 2) {
            ph1Var.b(ordVar);
            return;
        }
        if (i == 3) {
            ph1Var.c(ordVar);
        } else {
            if (i == 4) {
                ph1Var.d(ordVar);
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
        StringBuilder m = wub.m("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        m.append(num2);
        m.append(", appErrorCode=");
        m.append(this.d);
        m.append("]");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }
}
