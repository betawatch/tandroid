// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class yze {
    public final String b;
    public int a = 0;
    public final ArrayList d = new ArrayList();
    public final long c = System.currentTimeMillis();

    public yze(String str) {
        this.b = str;
    }

    public static void a(xze xzeVar) {
        if (xzeVar != null) {
            if (xzeVar.b < 0) {
                yze yzeVar = xzeVar.e;
                int i = yzeVar.a;
                yzeVar.a = i - 1;
                xzeVar.d = i;
            }
            xzeVar.b = System.currentTimeMillis();
        }
    }

    public static void b(yze yzeVar) {
        if (yzeVar != null) {
            ArrayList arrayList = yzeVar.d;
            long currentTimeMillis = System.currentTimeMillis() - yzeVar.c;
            StringBuilder sb = new StringBuilder(yzeVar.b);
            sb.append(" total=");
            sb.append(currentTimeMillis);
            sb.append("ms\n");
            for (int i = 0; i < arrayList.size(); i++) {
                if (arrayList.get(i) != null) {
                    sb.append("#");
                    sb.append(i);
                    int i2 = ((xze) arrayList.get(i)).d;
                    for (int i3 = 0; i3 < i2; i3++) {
                        sb.append(" ");
                    }
                    sb.append(" ");
                    sb.append(arrayList.get(i));
                    sb.append("\n");
                }
            }
            xc4.b(sb.toString());
        }
    }

    public static void c(yze yzeVar, String str) {
        if (yzeVar != null) {
            yzeVar.d.add(new wze(yzeVar, str));
        }
    }

    public static xze d(yze yzeVar, String str) {
        if (yzeVar == null) {
            return null;
        }
        xze xzeVar = new xze(yzeVar, str);
        yzeVar.d.add(xzeVar);
        return xzeVar;
    }
}
