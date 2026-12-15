// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class vrb extends y1 {
    public final ArrayList c;
    public final ArrayList d;
    public final urb a = new urb();
    public final ArrayList b = new ArrayList();
    public boolean e = true;

    public vrb(ArrayList arrayList, ArrayList arrayList2) {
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
    public final rl0 e() {
        return this.a;
    }

    @Override // y1
    public final void g(aw5 aw5Var) {
        ArrayList arrayList;
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        gsb gsbVar = new gsb();
        urb urbVar = this.a;
        urbVar.b(gsbVar);
        pp6 xsbVar = new xsb();
        gsbVar.b(xsbVar);
        int i = 0;
        while (true) {
            arrayList = this.c;
            if (i >= size) {
                break;
            }
            String str = (String) arrayList2.get(i);
            esb esbVar = new esb();
            if (i < arrayList.size()) {
                esbVar.h = (csb) arrayList.get(i);
            }
            aw5Var.a(str.trim(), esbVar);
            esbVar.g = true;
            xsbVar.b(esbVar);
            i++;
        }
        ArrayList arrayList3 = this.b;
        int size2 = arrayList3.size();
        pp6 pp6Var = null;
        int i2 = 0;
        while (i2 < size2) {
            Object obj = arrayList3.get(i2);
            i2++;
            ArrayList i3 = i((CharSequence) obj);
            pp6 xsbVar2 = new xsb();
            int i4 = 0;
            while (i4 < size) {
                String str2 = i4 < i3.size() ? (String) i3.get(i4) : "";
                esb esbVar2 = new esb();
                if (i4 < arrayList.size()) {
                    esbVar2.h = (csb) arrayList.get(i4);
                }
                aw5Var.a(str2.trim(), esbVar2);
                xsbVar2.b(esbVar2);
                i4++;
            }
            if (pp6Var == null) {
                pp6Var = new wrb();
                urbVar.b(pp6Var);
            }
            pp6Var.b(xsbVar2);
        }
    }

    @Override // y1
    public final cn2 h(js3 js3Var) {
        if (js3Var.a.toString().contains("|")) {
            return cn2.a(js3Var.b);
        }
        return null;
    }
}
