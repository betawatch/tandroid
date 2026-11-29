// default package

/* loaded from: classes.dex */
public final class yxd {
    public static lxd a(Object obj, Object obj2) {
        lxd lxdVar = (lxd) obj;
        lxd lxdVar2 = (lxd) obj2;
        if (!lxdVar2.isEmpty()) {
            if (!lxdVar.a) {
                if (lxdVar.isEmpty()) {
                    lxdVar = new lxd();
                } else {
                    lxd lxdVar3 = new lxd(lxdVar);
                    lxdVar3.a = true;
                    lxdVar = lxdVar3;
                }
            }
            lxdVar.b();
            if (!lxdVar2.isEmpty()) {
                lxdVar.putAll(lxdVar2);
            }
        }
        return lxdVar;
    }
}
