// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yhc {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public yhc(aic aicVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = aicVar.b;
        this.b = aicVar.i;
        this.c = aicVar.j;
        arrayList.add(aicVar);
    }

    public final aic a() {
        ArrayList arrayList = this.d;
        aic aicVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            aic aicVar2 = (aic) obj;
            if (aicVar2.b()) {
                return aicVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            aic aicVar3 = (aic) arrayList.get(i2);
            if (aicVar3.k < j && bic.C0(aicVar3.m)) {
                j = aicVar3.k;
                aicVar = aicVar3;
            }
        }
        return aicVar != null ? aicVar : (aic) arrayList.get(0);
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
        return Math.abs(min + (-240)) < 55 ? ep7.O3 : Math.abs(min + (-144)) < 55 ? ep7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = kha.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + sc6.M0(2131746169, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + sc6.M0(2131746169, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(gl.j0((long) ((aic) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((aic) arrayList.get(0)).m != null) {
            str2 = ", " + ((aic) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
