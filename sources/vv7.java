// default package

import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class vv7 {
    public static final Logger a = Logger.getLogger(vv7.class.getName());
    public static final HashMap b = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(wb3.class);
        hashSet.add(ix9.class);
        hashSet.add(qg0.class);
        hashSet.add(t94.class);
        hashSet.add(uv7.class);
        hashSet.add(yz8.class);
        hashSet.add(v40.class);
        hashSet.add(u94.class);
        hashSet.add(cv3.class);
        hashSet.add(nb3.class);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            rg3 rg3Var = (rg3) cls.getAnnotation(rg3.class);
            int[] tags = rg3Var.tags();
            int objectTypeIndication = rg3Var.objectTypeIndication();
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

    public static qg0 a(int i, ByteBuffer byteBuffer) {
        qg0 qfcVar;
        int i2 = uwe.i(byteBuffer);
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
            qfcVar = new qfc();
        } else {
            try {
                qfcVar = (qg0) cls.newInstance();
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Couldn't instantiate BaseDescriptor class " + cls + " for objectTypeIndication " + i + " and tag " + i2, (Throwable) e);
                jnb.h(e);
                return null;
            }
        }
        qfcVar.a = i2;
        int a2 = uwe.a(byteBuffer.get());
        qfcVar.b = a2 & ds7.K1;
        int i3 = 1;
        while ((a2 >>> 7) == 1) {
            a2 = uwe.a(byteBuffer.get());
            i3++;
            qfcVar.b = (qfcVar.b << 7) | (a2 & ds7.K1);
        }
        qfcVar.c = i3;
        ByteBuffer slice = byteBuffer.slice();
        slice.limit(qfcVar.b);
        qfcVar.b(slice);
        byteBuffer.position(byteBuffer.position() + qfcVar.b);
        return qfcVar;
    }
}
