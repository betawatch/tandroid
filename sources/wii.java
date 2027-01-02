// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wii {
    public static final void a(StringBuilder sb, Iterator it, wof wofVar) {
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            sb.append(wof.a(entry.getKey()));
            sb.append(" : ");
            sb.append(wof.a(entry.getValue()));
            while (it.hasNext()) {
                sb.append(",\n  ");
                Map.Entry entry2 = (Map.Entry) it.next();
                sb.append(wof.a(entry2.getKey()));
                sb.append(" : ");
                sb.append(wof.a(entry2.getValue()));
            }
        }
    }
}
