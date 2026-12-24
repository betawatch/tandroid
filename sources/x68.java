// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class x68 {
    public static final Logger a = Logger.getLogger(x68.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(gf3.class);
        hashSet.add(z9a.class);
        hashSet.add(ni0.class);
        hashSet.add(ff4.class);
        hashSet.add(w68.class);
        hashSet.add(ec9.class);
        hashSet.add(s60.class);
        hashSet.add(gf4.class);
        hashSet.add(wz3.class);
        hashSet.add(xe3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            hl3 hl3Var = (hl3) cls.getAnnotation(hl3.class);
            int[] tags = hl3Var.tags();
            int objectTypeIndication = hl3Var.objectTypeIndication();
            Map map = (Map) b.get(Integer.valueOf(objectTypeIndication));
            if (map == null) {
                map = new HashMap();
            }
            for (int i : tags) {
                map.put(Integer.valueOf(i), cls);
            }
            b.put(Integer.valueOf(objectTypeIndication), map);
        }
    }

    public static ni0 a(int i, ByteBuffer byteBuffer) {
        ni0 zucVar;
        int i2 = qef.i(byteBuffer);
        Integer valueOf = Integer.valueOf(i);
        HashMap hashMap = b;
        Map map = (Map) hashMap.get(valueOf);
        if (map == null) {
            map = (Map) hashMap.get(-1);
        }
        Class cls = (Class) map.get(Integer.valueOf(i2));
        Logger logger = a;
        if (cls == null || cls.isInterface() || Modifier.isAbstract(cls.getModifiers())) {
            logger.warning("No ObjectDescriptor found for objectTypeIndication " + Integer.toHexString(i) + " and tag " + Integer.toHexString(i2) + " found: " + cls);
            zucVar = new zuc();
        } else {
            try {
                zucVar = (ni0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                w5c.m(e);
                return null;
            }
        }
        zucVar.a = i2;
        int a2 = qef.a(byteBuffer.get());
        zucVar.b = a2 & j38.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = qef.a(byteBuffer.get());
            i3++;
            zucVar.b = (zucVar.b << 7) | (a2 & j38.K1);
        }
        zucVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(zucVar.b);
        zucVar.b(slice);
        byteBuffer.position(byteBuffer.position() + zucVar.b);
        return zucVar;
    }
}
