// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zbf {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public zbf(bcf bcfVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = bcfVar.b;
        this.b = bcfVar.i;
        this.c = bcfVar.j;
        arrayList.add(bcfVar);
    }

    public final bcf a() {
        ArrayList arrayList = this.d;
        bcf bcfVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bcf bcfVar2 = (bcf) obj;
            if (bcfVar2.b()) {
                return bcfVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            bcf bcfVar3 = (bcf) arrayList.get(i2);
            if (bcfVar3.k < j && ccf.D0(bcfVar3.m)) {
                j = bcfVar3.k;
                bcfVar = bcfVar3;
            }
        }
        return bcfVar != null ? bcfVar : (bcf) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? yv7.P3 : Math.abs(min + (-144)) < 55 ? yv7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = fna.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + ki6.M0(2131746014, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + ki6.M0(2131746014, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(nm.j0((long) ((bcf) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((bcf) arrayList.get(0)).m != null) {
            str2 = ", " + ((bcf) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
