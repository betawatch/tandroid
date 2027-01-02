// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class w10 implements xl8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ w10(byte b) {
        this.a = b;
    }

    @Override // xl8
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((x10) obj).a.m;
            case 1:
                return ((Map.Entry) obj).getKey() != null;
            case 2:
                return ((String) obj) != null;
            case 3:
                return ((l74) obj).b != null;
            case 4:
                return ((l74) obj).c != null;
            case 5:
                it5 it5Var = (it5) obj;
                return it5Var.b.equals("com.apple.iTunes") && it5Var.c.equals("iTunSMPB");
            case 6:
                return p1i.a(((jv3) obj).a, new w10((byte) 9));
            case 7:
                return p1i.a(((jv3) obj).a, new w10((byte) 8));
            case 8:
                return !((iv3) obj).f.b.isEmpty();
            default:
                return !((iv3) obj).f.a.isEmpty();
        }
    }
}
