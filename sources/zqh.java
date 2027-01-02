// default package

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zqh extends ush {
    public final vyg a;
    public final int b;

    public zqh(vyg vygVar) {
        vygVar.getClass();
        this.a = vygVar;
        int i = 0;
        int i2 = 0;
        while (true) {
            vyg vygVar2 = this.a;
            if (i >= vygVar2.s) {
                break;
            }
            int a = ((ush) vygVar2.get(i)).a();
            if (i2 < a) {
                i2 = a;
            }
            i++;
        }
        int i3 = i2 + 1;
        this.b = i3;
        if (i3 > 8) {
            throw new ik2("Exceeded cutoff limit for max depth of cbor value");
        }
    }

    @Override // ush
    public final int a() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        vyg vygVar = this.a;
        int i = vygVar.s;
        ush ushVar = (ush) obj;
        int zza = ushVar.zza();
        int c = ush.c(Byte.MIN_VALUE);
        if (c != zza) {
            return c - ushVar.zza();
        }
        vyg vygVar2 = ((zqh) ushVar).a;
        int i2 = vygVar2.s;
        if (i != i2) {
            return i - i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int compareTo = ((ush) vygVar.get(i3)).compareTo((ush) vygVar2.get(i3));
            if (compareTo != 0) {
                return compareTo;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zqh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zqh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ush.c(Byte.MIN_VALUE)), this.a});
    }

    public final String toString() {
        vyg vygVar = this.a;
        if (vygVar.isEmpty()) {
            return "[]";
        }
        ArrayList arrayList = new ArrayList();
        int i = vygVar.s;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(((ush) vygVar.get(i2)).toString().replace("\n", "\n  "));
        }
        StringBuilder sb = new StringBuilder("[\n  ");
        Iterator it = arrayList.iterator();
        try {
            if (it.hasNext()) {
                sb.append(wof.a(it.next()));
                while (it.hasNext()) {
                    sb.append((CharSequence) ",\n  ");
                    sb.append(wof.a(it.next()));
                }
            }
            sb.append("\n]");
            return sb.toString();
        } catch (IOException e) {
            ig7.j(e);
            return null;
        }
    }
}
