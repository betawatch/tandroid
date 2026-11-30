// default package

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class wme {
    protected int zza;

    public static void a(List list, List list2) {
        Charset charset = nxe.a;
        list.getClass();
        if (list instanceof l0f) {
            List zzd = ((l0f) list).zzd();
            l0f l0fVar = (l0f) list2;
            int size = list2.size();
            for (Object obj : zzd) {
                if (obj == null) {
                    int size2 = l0fVar.size() - size;
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    for (int size3 = l0fVar.size() - 1; size3 >= size; size3--) {
                        l0fVar.remove(size3);
                    }
                    p4d.j(sb2);
                    return;
                }
                if (obj instanceof yre) {
                    l0fVar.e((yre) obj);
                } else {
                    l0fVar.add((String) obj);
                }
            }
            return;
        }
        if (list instanceof e5f) {
            list2.addAll(list);
            return;
        }
        if ((list2 instanceof ArrayList) && (list instanceof Collection)) {
            ((ArrayList) list2).ensureCapacity(list.size() + list2.size());
        }
        int size4 = list2.size();
        for (Object obj2 : list) {
            if (obj2 == null) {
                int size5 = list2.size() - size4;
                StringBuilder sb3 = new StringBuilder(37);
                sb3.append("Element at index ");
                sb3.append(size5);
                sb3.append(" is null.");
                String sb4 = sb3.toString();
                for (int size6 = list2.size() - 1; size6 >= size4; size6--) {
                    list2.remove(size6);
                }
                p4d.j(sb4);
                return;
            }
            list2.add(obj2);
        }
    }

    public abstract void b(int i);

    public abstract int c();
}
