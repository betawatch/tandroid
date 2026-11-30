// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wgb {
    public static final wgb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        wgb wgbVar = new wgb();
        wgbVar.a = true;
        wgbVar.b = true;
        wgbVar.c = false;
        wgbVar.d = false;
        e = wgbVar;
        wgbVar.a = true;
        wgbVar.b = true;
        wgbVar.c = false;
        wgbVar.d = false;
    }

    public static String a(String str, Class cls, boolean z) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(a(componentType.getName(), componentType, z));
            stringBuffer.append("[]");
            return stringBuffer.toString();
        }
        if (!z) {
            return str.replace('$', '.');
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = str.substring(lastIndexOf + 1);
        }
        return str.replace('$', '.');
    }
}
