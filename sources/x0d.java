// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x0d {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public x0d(z0d z0dVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = z0dVar.b;
        this.b = z0dVar.i;
        this.c = z0dVar.j;
        arrayList.add(z0dVar);
    }

    public final z0d a() {
        ArrayList arrayList = this.d;
        z0d z0dVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z0d z0dVar2 = (z0d) obj;
            if (z0dVar2.b()) {
                return z0dVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            z0d z0dVar3 = (z0d) arrayList.get(i2);
            if (z0dVar3.k < j && a1d.D0(z0dVar3.m)) {
                j = z0dVar3.k;
                z0dVar = z0dVar3;
            }
        }
        return z0dVar != null ? z0dVar : (z0d) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? v28.P3 : Math.abs(min + (-144)) < 55 ? v28.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = xwa.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + uo6.M0(2131746014, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + uo6.M0(2131746014, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(cn.j0((long) ((z0d) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((z0d) arrayList.get(0)).m != null) {
            str2 = ", " + ((z0d) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
