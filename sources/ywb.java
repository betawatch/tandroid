// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ywb {
    public static final ywb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        ywb ywbVar = new ywb();
        ywbVar.a = true;
        ywbVar.b = true;
        ywbVar.c = false;
        ywbVar.d = false;
        e = ywbVar;
        ywbVar.a = true;
        ywbVar.b = true;
        ywbVar.c = false;
        ywbVar.d = false;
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
