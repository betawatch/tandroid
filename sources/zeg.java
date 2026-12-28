// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zeg extends c4 {
    public static final Parcelable.Creator<zeg> CREATOR = new sbg((byte) 24);
    public final tgg a;
    public final int b;
    public final int c;
    public final int d;

    public zeg(tgg tggVar, int i, int i2, int i3) {
        this.a = tggVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final void b(bi1 bi1Var) {
        tgg tggVar = this.a;
        int i = this.b;
        if (i == 1) {
            bi1Var.a(tggVar);
            return;
        }
        if (i == 2) {
            bi1Var.b(tggVar);
            return;
        }
        if (i == 3) {
            bi1Var.c(tggVar);
        } else {
            if (i == 4) {
                bi1Var.d(tggVar);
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
        StringBuilder n = emb.n("ChannelEventParcelable[, channel=", valueOf, ", type=", num, ", closeReason=");
        n.append(num2);
        n.append(", appErrorCode=");
        n.append(this.d);
        n.append("]");
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        wwh.s(parcel, r);
    }
}
