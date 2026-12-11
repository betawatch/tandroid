// default package

import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class xaf {
    public static zec a(zec zecVar, String[] strArr, Map map) {
        int i = 0;
        if (zecVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (zec) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                zec zecVar2 = new zec();
                int length = strArr.length;
                while (i < length) {
                    zecVar2.a((zec) map.get(strArr[i]));
                    i++;
                }
                return zecVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                zecVar.a((zec) map.get(strArr[0]));
                return zecVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    zecVar.a((zec) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return zecVar;
    }
}
