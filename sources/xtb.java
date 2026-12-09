// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xtb extends kr5 {
    public final String b;
    public final cu5 c;

    public xtb(String str, String str2, mh9 mh9Var) {
        super(str);
        p5f.f(!mh9Var.isEmpty());
        this.b = str2;
        cu5 q = cu5.q(mh9Var);
        this.c = q;
    }

    public static ArrayList d(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kr5, vl7
    public final void b(ez6 ez6Var) {
        char c;
        Integer valueOf;
        String str = this.a;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 82878:
                if (str.equals("TCM")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 82897:
                if (str.equals("TDA")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 83253:
                if (str.equals("TP1")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 83254:
                if (str.equals("TP2")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 83255:
                if (str.equals("TP3")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 83341:
                if (str.equals("TRK")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 83378:
                if (str.equals("TT2")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 83536:
                if (str.equals("TXT")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 83552:
                if (str.equals("TYE")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 2569358:
                if (str.equals("TCON")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 2581856:
                if (str.equals("TPOS")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 2584864:
                if (str.equals("TSST")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        cu5 cu5Var = this.c;
        try {
            switch (c) {
                case 0:
                case '\n':
                    ez6Var.c = (CharSequence) cu5Var.get(0);
                    break;
                case 1:
                case 11:
                    ez6Var.A = (CharSequence) cu5Var.get(0);
                    break;
                case 2:
                case '\r':
                    String str2 = (String) cu5Var.get(0);
                    int parseInt = Integer.parseInt(str2.substring(2, 4));
                    int parseInt2 = Integer.parseInt(str2.substring(0, 2));
                    ez6Var.u = Integer.valueOf(parseInt);
                    ez6Var.v = Integer.valueOf(parseInt2);
                    break;
                case 3:
                case 18:
                    ez6Var.b = (CharSequence) cu5Var.get(0);
                    break;
                case 4:
                case 19:
                    ez6Var.d = (CharSequence) cu5Var.get(0);
                    break;
                case 5:
                case 20:
                    ez6Var.B = (CharSequence) cu5Var.get(0);
                    break;
                case 6:
                case 22:
                    String str3 = (String) cu5Var.get(0);
                    String str4 = wkc.a;
                    String[] split = str3.split("/", -1);
                    int parseInt3 = Integer.parseInt(split[0]);
                    valueOf = split.length > 1 ? Integer.valueOf(Integer.parseInt(split[1])) : null;
                    ez6Var.o = Integer.valueOf(parseInt3);
                    ez6Var.p = valueOf;
                    break;
                case 7:
                case 17:
                    ez6Var.a = (CharSequence) cu5Var.get(0);
                    break;
                case '\b':
                case 16:
                    ez6Var.z = (CharSequence) cu5Var.get(0);
                    break;
                case '\t':
                case 24:
                    ez6Var.t = Integer.valueOf(Integer.parseInt((String) cu5Var.get(0)));
                    break;
                case '\f':
                    Integer f = jze.f((String) cu5Var.get(0));
                    if (f != null) {
                        String a = lr5.a(f.intValue());
                        if (a != null) {
                            ez6Var.F = a;
                            break;
                        }
                    } else {
                        ez6Var.F = (CharSequence) cu5Var.get(0);
                        break;
                    }
                    break;
                case 14:
                    ArrayList d = d((String) cu5Var.get(0));
                    int size = d.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                ez6Var.v = (Integer) d.get(2);
                            }
                        }
                        ez6Var.u = (Integer) d.get(1);
                    }
                    ez6Var.t = (Integer) d.get(0);
                    break;
                case 15:
                    ArrayList d2 = d((String) cu5Var.get(0));
                    int size2 = d2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                ez6Var.y = (Integer) d2.get(2);
                            }
                        }
                        ez6Var.x = (Integer) d2.get(1);
                    }
                    ez6Var.w = (Integer) d2.get(0);
                    break;
                case 21:
                    String str5 = (String) cu5Var.get(0);
                    String str6 = wkc.a;
                    String[] split2 = str5.split("/", -1);
                    int parseInt4 = Integer.parseInt(split2[0]);
                    valueOf = split2.length > 1 ? Integer.valueOf(Integer.parseInt(split2[1])) : null;
                    ez6Var.D = Integer.valueOf(parseInt4);
                    ez6Var.E = valueOf;
                    break;
                case 23:
                    ez6Var.C = (CharSequence) cu5Var.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xtb.class != obj.getClass()) {
            return false;
        }
        xtb xtbVar = (xtb) obj;
        return this.a.equals(xtbVar.a) && Objects.equals(this.b, xtbVar.b) && this.c.equals(xtbVar.c);
    }

    public final int hashCode() {
        int i = lu2.i(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // kr5
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
