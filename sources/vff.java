// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class vff {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public vff(xff xffVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = xffVar.b;
        this.b = xffVar.i;
        this.c = xffVar.j;
        arrayList.add(xffVar);
    }

    public final xff a() {
        ArrayList arrayList = this.d;
        xff xffVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            xff xffVar2 = (xff) obj;
            if (xffVar2.b()) {
                return xffVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xff xffVar3 = (xff) arrayList.get(i2);
            if (xffVar3.k < j && yff.D0(xffVar3.m)) {
                j = xffVar3.k;
                xffVar = xffVar3;
            }
        }
        return xffVar != null ? xffVar : (xff) arrayList.get(0);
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
        if (Math.abs(min - 240) < 55) {
            return 240;
        }
        return Math.abs(min + (-144)) < 55 ? ex7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = apa.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + fj6.M0(2131745981, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + fj6.M0(2131745981, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(nm.j0((long) ((xff) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((xff) arrayList.get(0)).m != null) {
            str2 = ", " + ((xff) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
