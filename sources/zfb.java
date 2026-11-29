// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zfb {
    public static final zfb e;
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;

    static {
        zfb zfbVar = new zfb();
        zfbVar.a = true;
        zfbVar.b = true;
        zfbVar.c = false;
        zfbVar.d = false;
        e = zfbVar;
        zfbVar.a = true;
        zfbVar.b = true;
        zfbVar.c = false;
        zfbVar.d = false;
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
