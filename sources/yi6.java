// default package

import java.util.logging.Logger;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class yi6 {
    public static yi6 a(Class cls) {
        if (System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik")) {
            String simpleName = cls.getSimpleName();
            tk tkVar = new tk((byte) 0);
            tkVar.b = simpleName;
            return tkVar;
        }
        String simpleName2 = cls.getSimpleName();
        tk tkVar2 = new tk((byte) 1);
        tkVar2.b = Logger.getLogger(simpleName2);
        return tkVar2;
    }

    public abstract void b(String str);
}
