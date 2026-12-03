// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class xnb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final wnb a = new wnb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public xnb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final fl0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(ot5 ot5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        hob hobVar = new hob();
        wnb wnbVar = this.a;
        wnbVar.b(hobVar);
        zm6 yobVar = new yob();
        hobVar.b(yobVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            fob fobVar = new fob();
            if (i < arrayList.size()) {
                fobVar.h = (dob) arrayList.get(i);
            }
            ot5Var.a(str.trim(), fobVar);
            fobVar.g = true;
            yobVar.b(fobVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        zm6 zm6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            zm6 yobVar2 = new yob();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                fob fobVar2 = new fob();
                if (i4 < arrayList.size()) {
                    fobVar2.h = (dob) arrayList.get(i4);
                }
                ot5Var.a(str2.trim(), fobVar2);
                yobVar2.b(fobVar2);
                i4++;
            }
            if (zm6Var == null) {
                zm6Var = new ynb();
                wnbVar.b(zm6Var);
            }
            zm6Var.b(yobVar2);
        }
    }

    @Override // y1
    public final im2 h(or3 or3Var) {
        if (or3Var.a.toString().contains("|")) {
            return im2.a(or3Var.b);
        }
        return null;
    }
}
