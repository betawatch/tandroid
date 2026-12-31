// default package

import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wf7 {
    public boolean b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public int a = 0;
    public final int[] g = new int[6];
    public final int[] h = new int[6];

    public static wf7 a(rwb rwbVar) {
        if (!(rwbVar instanceof twb)) {
            return null;
        }
        twb twbVar = (twb) rwbVar;
        wf7 wf7Var = new wf7();
        wf7Var.c = -1;
        wf7Var.d = true;
        int i = twbVar.edge_color | (-16777216);
        int[] iArr = wf7Var.g;
        iArr[0] = i;
        int i2 = twbVar.center_color | (-16777216);
        iArr[1] = i2;
        iArr[2] = i;
        iArr[3] = i2;
        int i3 = twbVar.text_color | (-16777216);
        iArr[4] = i3;
        iArr[5] = i3;
        System.arraycopy(iArr, 0, wf7Var.h, 0, 6);
        wf7Var.a = twbVar.pattern_color | (-16777216);
        return wf7Var;
    }

    public static wf7 b(zjd zjdVar) {
        if (zjdVar == null) {
            return null;
        }
        wf7 wf7Var = new wf7();
        wf7Var.c = zjdVar.color_id;
        wf7Var.d = zjdVar.hidden;
        int i = zjdVar.flags;
        if ((i & 8) != 0) {
            wf7Var.e = zjdVar.channel_min_level;
        }
        if ((i & 16) != 0) {
            wf7Var.f = zjdVar.group_min_level;
        }
        System.arraycopy(p(zjdVar.colors), 0, wf7Var.g, 0, 6);
        System.arraycopy(p(zjdVar.dark_colors), 0, wf7Var.h, 0, 6);
        return wf7Var;
    }

    public static int[] p(akd akdVar) {
        ArrayList<Integer> arrayList;
        int[] iArr = new int[6];
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        if (akdVar instanceof ckd) {
            arrayList = ((ckd) akdVar).colors;
        } else if (akdVar instanceof bkd) {
            bkd bkdVar = (bkd) akdVar;
            ArrayList<Integer> arrayList2 = bkdVar.palette_colors;
            ArrayList<Integer> arrayList3 = bkdVar.bg_colors;
            ArrayList<Integer> arrayList4 = bkdVar.story_colors;
            ArrayList<Integer> arrayList5 = new ArrayList<>();
            if (arrayList2 != null) {
                for (int i = 0; i < Math.min(2, arrayList2.size()); i++) {
                    arrayList5.add(arrayList2.get(i));
                }
            }
            if (arrayList3 != null) {
                for (int i2 = 0; i2 < Math.min(2, arrayList3.size()); i2++) {
                    arrayList5.add(arrayList3.get(i2));
                }
            }
            if (arrayList4 != null) {
                for (int i3 = 0; i3 < Math.min(2, arrayList4.size()); i3++) {
                    arrayList5.add(arrayList4.get(i3));
                }
            }
            arrayList = arrayList5;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                Arrays.fill(iArr, arrayList.get(0).intValue() | (-16777216));
            }
            for (int i4 = 0; i4 < Math.min(6, arrayList.size()); i4++) {
                iArr[i4] = arrayList.get(i4).intValue() | (-16777216);
            }
        }
        return iArr;
    }

    public final int c(boolean z) {
        return o(z) ? j(z) : h(z);
    }

    public final int d(boolean z) {
        if (o(z)) {
            return (z ? this.h : this.g)[3];
        }
        return h(z);
    }

    public final int e(int i, wue wueVar) {
        int i2;
        if (i < 0 || i > 5) {
            return 0;
        }
        if (!this.b || (i2 = this.c) < 0 || i2 >= 7) {
            return (wueVar != null ? wueVar.a() : ave.I.o() ? this.h : this.g)[i];
        }
        return ave.u0(ave.l8[i2], wueVar);
    }

    public final int f() {
        return (ave.I.o() ? this.h : this.g)[0];
    }

    public final int g() {
        return (ave.I.o() ? this.h : this.g)[1];
    }

    public final int h(boolean z) {
        return (z ? this.h : this.g)[1];
    }

    public final int i() {
        return (ave.I.o() ? this.h : this.g)[2];
    }

    public final int j(boolean z) {
        return (z ? this.h : this.g)[2];
    }

    public final int k() {
        return (ave.I.o() ? this.h : this.g)[4];
    }

    public final int l(boolean z) {
        return z ? this.f : this.e;
    }

    public final int m(boolean z) {
        if (o(z)) {
            return (z ? this.h : this.g)[4];
        }
        return j(z);
    }

    public final int n(boolean z) {
        boolean o = o(z);
        int[] iArr = this.g;
        int[] iArr2 = this.h;
        if (o) {
            if (z) {
                iArr = iArr2;
            }
            return iArr[5];
        }
        if (z) {
            iArr = iArr2;
        }
        return iArr[3];
    }

    public final boolean o(boolean z) {
        int[] iArr = this.g;
        int[] iArr2 = this.h;
        int i = (z ? iArr2 : iArr)[5];
        if (z) {
            iArr = iArr2;
        }
        return i != iArr[0];
    }
}
