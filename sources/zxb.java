// default package

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class zxb extends gyb {
    public final String c;
    public final gyb[] d;

    public zxb(String str, gyb[] gybVarArr) {
        this.c = str;
        this.d = gybVarArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x03a2, code lost:
    
        if (r5.equals("<=") == false) goto L256;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // gyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(s65 s65Var) {
        char c;
        int compareTo;
        Double valueOf = Double.valueOf(0.0d);
        String str = this.c;
        char c2 = 2;
        int i = 0;
        switch (str.hashCode()) {
            case -2097799243:
                if (str.equals("geometry-type")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1034364087:
                if (str.equals("number")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -946884697:
                if (str.equals("coalesce")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -891985903:
                if (str.equals("string")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -838876085:
                if (str.equals("upcase")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 33:
                if (str.equals("!")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 37:
                if (str.equals("%")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 42:
                if (str.equals("*")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 43:
                if (str.equals("+")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 45:
                if (str.equals("-")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 47:
                if (str.equals("/")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case j38.w0 /* 60 */:
                if (str.equals("<")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case j38.y0 /* 62 */:
                if (str.equals(">")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1084:
                if (str.equals("!=")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 1921:
                if (str.equals("<=")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 1952:
                if (str.equals("==")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 1983:
                if (str.equals(">=")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 3355:
                if (str.equals("id")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 3365:
                if (str.equals("in")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 96673:
                if (str.equals("all")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 96748:
                if (str.equals("any")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 102230:
                if (str.equals("get")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 103066:
                if (str.equals("has")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 107876:
                if (str.equals("max")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 108114:
                if (str.equals("min")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case 3046192:
                if (str.equals("case")) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 1097052886:
                if (str.equals("to-boolean")) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 1215694555:
                if (str.equals("to-number")) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case 1358072739:
                if (str.equals("to-string")) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case 1414351249:
                if (str.equals("to-color")) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case 1427537618:
                if (str.equals("downcase")) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        double d = 1.0d;
        gyb[] gybVarArr = this.d;
        switch (c) {
            case 0:
                ozc ozcVar = (ozc) s65Var.b;
                if (ozcVar == null) {
                    return null;
                }
                int i2 = ozcVar.c;
                if (i2 == 1) {
                    return "Point";
                }
                if (i2 == 2) {
                    return "LineString";
                }
                if (i2 != 3) {
                    return null;
                }
                return "Polygon";
            case 1:
                StringBuilder sb = new StringBuilder();
                int length = gybVarArr.length;
                while (i < length) {
                    Object c3 = gybVarArr[i].c(s65Var);
                    if (c3 != null) {
                        sb.append(gyb.g(c3));
                    }
                    i++;
                }
                return sb.toString();
            case 2:
                int length2 = gybVarArr.length;
                while (i < length2) {
                    Object c4 = gybVarArr[i].c(s65Var);
                    if (c4 instanceof Double) {
                        return c4;
                    }
                    i++;
                }
                return valueOf;
            case 3:
                int length3 = gybVarArr.length;
                while (i < length3) {
                    Object c5 = gybVarArr[i].c(s65Var);
                    if (c5 != null) {
                        return c5;
                    }
                    i++;
                }
                return null;
            case 4:
                int length4 = gybVarArr.length;
                while (i < length4) {
                    Object c6 = gybVarArr[i].c(s65Var);
                    if (c6 instanceof String) {
                        return c6;
                    }
                    i++;
                }
                return "";
            case 5:
                Object i3 = i(s65Var, 0);
                if (i3 != null) {
                    return gyb.g(i3).toUpperCase(Locale.ROOT);
                }
                return null;
            case 6:
                return Boolean.valueOf(!gyb.h(i(s65Var, 0)));
            case 7:
                return Double.valueOf(gyb.f(i(s65Var, 0), 0.0f) % gyb.f(i(s65Var, 1), 1.0f));
            case '\b':
                while (i < gybVarArr.length) {
                    d *= gyb.f(gybVarArr[i].c(s65Var), 0.0f);
                    i++;
                }
                return Double.valueOf(d);
            case '\t':
                double d2 = 0.0d;
                while (i < gybVarArr.length) {
                    d2 += gyb.f(gybVarArr[i].c(s65Var), 0.0f);
                    i++;
                }
                return Double.valueOf(d2);
            case '\n':
                return gybVarArr.length == 1 ? Double.valueOf(-gyb.f(i(s65Var, 0), 0.0f)) : Double.valueOf(gyb.f(i(s65Var, 0), 0.0f) - gyb.f(i(s65Var, 1), 0.0f));
            case 11:
                return Double.valueOf(gyb.f(i(s65Var, 0), 0.0f) / gyb.f(i(s65Var, 1), 1.0f));
            case '\f':
            case '\r':
            case 15:
            case 17:
                Object i4 = i(s65Var, 0);
                Object i5 = i(s65Var, 1);
                if ((i4 instanceof Double) && (i5 instanceof Double)) {
                    compareTo = Double.compare(((Double) i4).doubleValue(), ((Double) i5).doubleValue());
                } else {
                    if (!(i4 instanceof String) || !(i5 instanceof String)) {
                        return Boolean.FALSE;
                    }
                    compareTo = ((String) i4).compareTo((String) i5);
                }
                switch (str.hashCode()) {
                    case j38.w0 /* 60 */:
                        if (str.equals("<")) {
                            c2 = 0;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case j38.y0 /* 62 */:
                        if (str.equals(">")) {
                            c2 = 1;
                            break;
                        }
                        c2 = 65535;
                        break;
                    case 1921:
                        break;
                    default:
                        c2 = 65535;
                        break;
                }
                switch (c2) {
                    case 0:
                        return Boolean.valueOf(compareTo < 0);
                    case 1:
                        return Boolean.valueOf(compareTo > 0);
                    case 2:
                        return Boolean.valueOf(compareTo <= 0);
                    default:
                        return Boolean.valueOf(compareTo >= 0);
                }
            case 14:
                return Boolean.valueOf(!gyb.b(i(s65Var, 0), i(s65Var, 1)));
            case 16:
                return Boolean.valueOf(gyb.b(i(s65Var, 0), i(s65Var, 1)));
            case 18:
                if (((ozc) s65Var.b) != null) {
                    return Double.valueOf(r0.b);
                }
                return null;
            case 19:
                Object i6 = i(s65Var, 0);
                Object i7 = i(s65Var, 1);
                if (i6 == null) {
                    return Boolean.FALSE;
                }
                if (!(i7 instanceof List)) {
                    return Boolean.valueOf((i7 instanceof String) && ((String) i7).contains(gyb.g(i6)));
                }
                Iterator it = ((List) i7).iterator();
                while (it.hasNext()) {
                    if (gyb.b(i6, it.next())) {
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
            case 20:
                int length5 = gybVarArr.length;
                while (i < length5) {
                    if (!gyb.h(gybVarArr[i].c(s65Var))) {
                        return Boolean.FALSE;
                    }
                    i++;
                }
                return Boolean.TRUE;
            case 21:
                int length6 = gybVarArr.length;
                while (i < length6) {
                    if (gyb.h(gybVarArr[i].c(s65Var))) {
                        return Boolean.TRUE;
                    }
                    i++;
                }
                return Boolean.FALSE;
            case 22:
                Object i8 = i(s65Var, 0);
                ozc ozcVar2 = (ozc) s65Var.b;
                if (ozcVar2 == null || !(i8 instanceof String)) {
                    return null;
                }
                return ozcVar2.c((String) i8);
            case 23:
                Object i9 = i(s65Var, 0);
                ozc ozcVar3 = (ozc) s65Var.b;
                return Boolean.valueOf((ozcVar3 == null || !(i9 instanceof String) || ozcVar3.c((String) i9) == null) ? false : true);
            case 24:
                int length7 = gybVarArr.length;
                double d3 = -1.7976931348623157E308d;
                while (i < length7) {
                    d3 = Math.max(d3, gyb.f(gybVarArr[i].c(s65Var), 0.0f));
                    i++;
                }
                return Double.valueOf(d3);
            case 25:
                int length8 = gybVarArr.length;
                double d4 = Double.MAX_VALUE;
                while (i < length8) {
                    d4 = Math.min(d4, gyb.f(gybVarArr[i].c(s65Var), 0.0f));
                    i++;
                }
                return Double.valueOf(d4);
            case 26:
                while (true) {
                    int i10 = i + 1;
                    if (i10 >= gybVarArr.length) {
                        if (gybVarArr.length % 2 == 1) {
                            return gybVarArr[gybVarArr.length - 1].c(s65Var);
                        }
                        return null;
                    }
                    if (gyb.h(gybVarArr[i].c(s65Var))) {
                        return gybVarArr[i10].c(s65Var);
                    }
                    i += 2;
                }
            case 27:
                int length9 = gybVarArr.length;
                while (i < length9) {
                    Object c7 = gybVarArr[i].c(s65Var);
                    if (c7 instanceof Boolean) {
                        return c7;
                    }
                    i++;
                }
                return Boolean.FALSE;
            case 28:
                return Boolean.valueOf(gyb.h(i(s65Var, 0)));
            case 29:
                int length10 = gybVarArr.length;
                while (i < length10) {
                    Object c8 = gybVarArr[i].c(s65Var);
                    if (c8 instanceof Double) {
                        return c8;
                    }
                    if (c8 instanceof String) {
                        try {
                            return Double.valueOf(Double.parseDouble((String) c8));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (c8 instanceof Boolean) {
                        return Double.valueOf(((Boolean) c8).booleanValue() ? 1.0d : 0.0d);
                    }
                    i++;
                }
                return valueOf;
            case j38.S /* 30 */:
                Object i11 = i(s65Var, 0);
                return i11 != null ? gyb.g(i11) : "";
            case 31:
                Object i12 = i(s65Var, 0);
                if (i12 instanceof ayb) {
                    return i12;
                }
                if (i12 instanceof String) {
                    return gyb.d((String) i12);
                }
                return null;
            case ' ':
                Object i13 = i(s65Var, 0);
                if (i13 != null) {
                    return gyb.g(i13).toLowerCase(Locale.ROOT);
                }
                return null;
            default:
                return null;
        }
    }

    public final Object i(s65 s65Var, int i) {
        gyb[] gybVarArr = this.d;
        if (i < gybVarArr.length) {
            return gybVarArr[i].c(s65Var);
        }
        return null;
    }
}
