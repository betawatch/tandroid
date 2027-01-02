// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xnf {
    public final boolean a;
    public final int b;
    public final int c;
    public final ArrayList d;

    public xnf(znf znfVar) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.a = znfVar.b;
        this.b = znfVar.i;
        this.c = znfVar.j;
        arrayList.add(znfVar);
    }

    public final znf a() {
        ArrayList arrayList = this.d;
        znf znfVar = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            znf znfVar2 = (znf) obj;
            if (znfVar2.b()) {
                return znfVar2;
            }
        }
        long j = Long.MAX_VALUE;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            znf znfVar3 = (znf) arrayList.get(i2);
            if (znfVar3.k < j && aof.D0(znfVar3.m)) {
                j = znfVar3.k;
                znfVar = znfVar3;
            }
        }
        return znfVar != null ? znfVar : (znf) arrayList.get(0);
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
        return Math.abs(min + (-144)) < 55 ? jq7.Z1 : min;
    }

    public final String toString() {
        String str;
        boolean z = yda.N0;
        boolean z2 = this.a;
        String str2 = "";
        if (!z) {
            StringBuilder sb = new StringBuilder();
            sb.append(b());
            sb.append("p");
            if (z2) {
                str2 = " (" + md6.M0(2131745981, null) + ")";
            }
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append("x");
        sb2.append(this.c);
        if (z2) {
            str = " (" + md6.M0(2131745981, null) + ")";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("\n");
        ArrayList arrayList = this.d;
        sb2.append(pm.j0((long) ((znf) arrayList.get(0)).l, false, false).replace(" ", ""));
        sb2.append("/s");
        if (((znf) arrayList.get(0)).m != null) {
            str2 = ", " + ((znf) arrayList.get(0)).m;
        }
        sb2.append(str2);
        return sb2.toString();
    }
}
