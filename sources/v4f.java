// default package

import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class v4f {
    public static s9c a(s9c s9cVar, String[] strArr, Map map) {
        int i = 0;
        if (s9cVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (s9c) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                s9c s9cVar2 = new s9c();
                int length = strArr.length;
                while (i < length) {
                    s9cVar2.a((s9c) map.get(strArr[i]));
                    i++;
                }
                return s9cVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                s9cVar.a((s9c) map.get(strArr[0]));
                return s9cVar;
            }
            if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    s9cVar.a((s9c) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return s9cVar;
    }
}
