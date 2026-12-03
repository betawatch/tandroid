// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class wnb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final vnb a = new vnb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public wnb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final el0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(mt5 mt5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        gob gobVar = new gob();
        vnb vnbVar = this.a;
        vnbVar.b(gobVar);
        xm6 xobVar = new xob();
        gobVar.b(xobVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            eob eobVar = new eob();
            if (i < arrayList.size()) {
                eobVar.h = (cob) arrayList.get(i);
            }
            mt5Var.a(str.trim(), eobVar);
            eobVar.g = true;
            xobVar.b(eobVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        xm6 xm6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            xm6 xobVar2 = new xob();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                eob eobVar2 = new eob();
                if (i4 < arrayList.size()) {
                    eobVar2.h = (cob) arrayList.get(i4);
                }
                mt5Var.a(str2.trim(), eobVar2);
                xobVar2.b(eobVar2);
                i4++;
            }
            if (xm6Var == null) {
                xm6Var = new xnb();
                vnbVar.b(xm6Var);
            }
            xm6Var.b(xobVar2);
        }
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        if (nr3Var.a.toString().contains("|")) {
            return hm2.a(nr3Var.b);
        }
        return null;
    }
}
