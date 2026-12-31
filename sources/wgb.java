// default package

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wgb extends bhb {
    public final bhb c;
    public final double d;
    public final double[] e;
    public final bhb[] f;

    public wgb(bhb bhbVar, double d, double[] dArr, bhb[] bhbVarArr) {
        this.c = bhbVar;
        this.d = d;
        this.e = dArr;
        this.f = bhbVarArr;
    }

    @Override // bhb
    public final Object c(wz4 wz4Var) {
        double[] dArr = this.e;
        vgb vgbVar = null;
        if (dArr.length == 0) {
            return null;
        }
        double f = bhb.f(this.c.c(wz4Var), 0.0f);
        double d = dArr[0];
        bhb[] bhbVarArr = this.f;
        if (f <= d) {
            return bhbVarArr[0].c(wz4Var);
        }
        int length = dArr.length - 1;
        if (f >= dArr[length]) {
            return bhbVarArr[length].c(wz4Var);
        }
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            if (f < dArr[i2]) {
                break;
            }
            i = i2;
        }
        int i3 = i + 1;
        double d2 = dArr[i3];
        double d3 = dArr[i];
        double d4 = d2 - d3;
        double d5 = f - d3;
        double d6 = 0.0d;
        if (d4 != 0.0d) {
            double d7 = this.d;
            if (d7 != 1.0d) {
                d5 = Math.pow(d7, d5) - 1.0d;
                d4 = Math.pow(d7, d4) - 1.0d;
            }
            d6 = d5 / d4;
        }
        Object c = bhbVarArr[i].c(wz4Var);
        Object c2 = bhbVarArr[i3].c(wz4Var);
        if ((c instanceof Double) && (c2 instanceof Double)) {
            Double d8 = (Double) c;
            return Double.valueOf(((((Double) c2).doubleValue() - d8.doubleValue()) * d6) + d8.doubleValue());
        }
        vgb d9 = c instanceof vgb ? (vgb) c : c instanceof String ? bhb.d((String) c) : null;
        if (c2 instanceof vgb) {
            vgbVar = (vgb) c2;
        } else if (c2 instanceof String) {
            vgbVar = bhb.d((String) c2);
        }
        if (d9 != null && vgbVar != null) {
            int i4 = d9.a;
            int i5 = vgbVar.a;
            float f2 = (float) d6;
            return new vgb((Math.round((((i5 >>> 24) - r4) * f2) + (i4 >>> 24)) << 24) | (Math.round(((((i5 >> 16) & ws7.d4) - r5) * f2) + ((i4 >> 16) & ws7.d4)) << 16) | (Math.round(((((i5 >> 8) & ws7.d4) - r6) * f2) + ((i4 >> 8) & ws7.d4)) << 8) | Math.round((((i5 & ws7.d4) - r1) * f2) + (i4 & ws7.d4)));
        }
        if ((c instanceof List) && (c2 instanceof List)) {
            List list = (List) c;
            if (list.size() == ((List) c2).size()) {
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < list.size(); i6++) {
                    arrayList.add(Double.valueOf(((bhb.f(r6.get(i6), 0.0f) - r1) * d6) + bhb.f(list.get(i6), 0.0f)));
                }
                return arrayList;
            }
        }
        return d6 < 0.5d ? c : c2;
    }
}
