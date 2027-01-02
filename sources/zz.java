// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zz implements Map.Entry, Cloneable {
    public String a;
    public String b;
    public a00 c;

    public final Object clone() {
        try {
            return (zz) super.clone();
        } catch (CloneNotSupportedException e) {
            o7f.i(e);
            return null;
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zz.class == obj.getClass()) {
            zz zzVar = (zz) obj;
            String str = this.a;
            String str2 = zzVar.a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.b;
            String str4 = zzVar.b;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        String str = this.a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        String str;
        String str2 = (String) obj;
        a00 a00Var = this.c;
        String str3 = this.a;
        int c = a00Var.c(str3);
        String str4 = "";
        if (c != -1 && (str = a00Var.c[c]) != null) {
            str4 = str;
        }
        int c2 = a00Var.c(str3);
        if (c2 != -1) {
            a00Var.c[c2] = str2;
        }
        this.b = str2;
        return str4;
    }
}
