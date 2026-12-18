// default package

/* loaded from: classes.dex */
public final class yfe {
    public static lfe a(Object obj, Object obj2) {
        lfe lfeVar = (lfe) obj;
        lfe lfeVar2 = (lfe) obj2;
        if (!lfeVar2.isEmpty()) {
            if (!lfeVar.a) {
                if (lfeVar.isEmpty()) {
                    lfeVar = new lfe();
                } else {
                    lfe lfeVar3 = new lfe(lfeVar);
                    lfeVar3.a = true;
                    lfeVar = lfeVar3;
                }
            }
            lfeVar.b();
            if (!lfeVar2.isEmpty()) {
                lfeVar.putAll(lfeVar2);
            }
        }
        return lfeVar;
    }
}
