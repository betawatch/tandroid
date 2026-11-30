// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ylb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final xlb a = new xlb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public ylb(ArrayList arrayList, ArrayList arrayList2) {
        this.c = arrayList;
        this.d = arrayList2;
    }

    public static ArrayList i(CharSequence charSequence) {
        String trim = charSequence.toString().trim();
        if (trim.startsWith("|")) {
            trim = trim.substring(1);
        }
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < trim.length()) {
            char charAt = trim.charAt(i);
            if (charAt == '\\') {
                int i2 = i + 1;
                if (i2 >= trim.length() || trim.charAt(i2) != '|') {
                    sb.append('\\');
                } else {
                    sb.append('|');
                    i = i2;
                }
            } else if (charAt != '|') {
                sb.append(charAt);
            } else {
                arrayList.add(sb.toString());
                sb.setLength(0);
            }
            i++;
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        if (this.e) {
            this.e = false;
        } else {
            this.b.add(charSequence);
        }
    }

    @Override // y1
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(wr5 wr5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        hmb hmbVar = new hmb();
        xlb xlbVar = this.a;
        xlbVar.b(hmbVar);
        hl6 ymbVar = new ymb();
        hmbVar.b(ymbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            fmb fmbVar = new fmb();
            if (i < arrayList.size()) {
                fmbVar.h = (dmb) arrayList.get(i);
            }
            wr5Var.a(str.trim(), fmbVar);
            fmbVar.g = true;
            ymbVar.b(fmbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        hl6 hl6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            hl6 ymbVar2 = new ymb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                fmb fmbVar2 = new fmb();
                if (i4 < arrayList.size()) {
                    fmbVar2.h = (dmb) arrayList.get(i4);
                }
                wr5Var.a(str2.trim(), fmbVar2);
                ymbVar2.b(fmbVar2);
                i4++;
            }
            if (hl6Var == null) {
                hl6Var = new zlb();
                xlbVar.b(hl6Var);
            }
            hl6Var.b(ymbVar2);
        }
    }

    @Override // y1
    public final al2 h(zp3 zp3Var) {
        if (zp3Var.a.toString().contains("|")) {
            return al2.a(zp3Var.b);
        }
        return null;
    }
}
