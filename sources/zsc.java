// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zsc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public zsc(btc btcVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = btcVar.b;
        this.b = btcVar.i;
        this.c = btcVar.j;
        arrayList.add(btcVar);
    }

    public final btc a() {
        ArrayList arrayList = this.d;
        btc btcVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            btc btcVar2 = (btc) obj;
            if (btcVar2.b()) {
                return btcVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            btc btcVar3 = (btc) arrayList.get(i2);
            if (btcVar3.k < j && ctc.C0(btcVar3.m)) {
                j = btcVar3.k;
                btcVar = btcVar3;
            }
        }
        return btcVar != null ? btcVar : (btc) arrayList.get(0);
    }

    public final int b() {
        int min = Math.min(this.b, this.c);
        if (Math.abs(min - 2160) < 55) {
            return 2160;
        }
        if (Math.abs(min - 1440) < 55) {
            return 1440;
        }
        if (Math.abs(min - 1080) < 55) {
            return 1080;
        }
        if (Math.abs(min - 720) < 55) {
            return 720;
        }
        if (Math.abs(min - 480) < 55) {
            return 480;
        }
        if (Math.abs(min - 360) < 55) {
            return 360;
        }
        return Math.abs(min + (-240)) < 55 ? xw7.P3 : Math.abs(min + (-144)) < 55 ? xw7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = hqa.O0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + wi6.M0(2131746042, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + wi6.M0(2131746042, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(bm.j0((long) ((btc) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((btc) arrayList.get(0)).m != null) {
            str2 = ", " + ((btc) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
