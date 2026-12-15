// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wyc implements im7 {
    public final String a;
    public final String b;

    public wyc(String str, String str2) {
        this.a = p2e.d(str);
        this.b = str2;
    }

    @Override // im7
    public final hs4 a() {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // im7
    public final void b(qz6 qz6Var) {
        String str = this.a;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    c = 0;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    c = 1;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    c = 2;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c = 3;
                    break;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c = 4;
                    break;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c = 5;
                    break;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c = 6;
                    break;
                }
                break;
            case 905239725:
                if (str.equals("DISCSUBTITLE")) {
                    c = 7;
                    break;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    c = '\b';
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c = '\t';
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c = '\n';
                    break;
                }
                break;
        }
        String str2 = this.b;
        switch (c) {
            case 0:
                Integer f = f1f.f(str2);
                if (f != null) {
                    qz6Var.p = f;
                    break;
                }
                break;
            case 1:
                Integer f2 = f1f.f(str2);
                if (f2 != null) {
                    qz6Var.E = f2;
                    break;
                }
                break;
            case 2:
                Integer f3 = f1f.f(str2);
                if (f3 != null) {
                    qz6Var.o = f3;
                    break;
                }
                break;
            case 3:
                qz6Var.c = str2;
                break;
            case 4:
                qz6Var.F = str2;
                break;
            case 5:
                qz6Var.a = str2;
                break;
            case 6:
                qz6Var.g = str2;
                break;
            case 7:
                qz6Var.C = str2;
                break;
            case '\b':
                Integer f4 = f1f.f(str2);
                if (f4 != null) {
                    qz6Var.D = f4;
                    break;
                }
                break;
            case '\t':
                qz6Var.d = str2;
                break;
            case '\n':
                qz6Var.b = str2;
                break;
        }
    }

    @Override // im7
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && wyc.class == obj.getClass()) {
            wyc wycVar = (wyc) obj;
            if (this.a.equals(wycVar.a) && this.b.equals(wycVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + zu2.h(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
