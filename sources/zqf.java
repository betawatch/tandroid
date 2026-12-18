// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class zqf {
    public static final void a(StringBuilder sb, Iterator it, xtd xtdVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(xtd.a(entry.getKey()));
            sb.append(" : ");
            sb.append(xtd.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(xtd.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(xtd.a(entry2.getValue()));
            }
        }
    }
}
