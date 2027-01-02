// default package

import java.util.Map;
import java.util.function.ToIntFunction;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn implements ToIntFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ vn(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.a) {
            case 0:
                return ((wn) obj).d;
            case 1:
                return ((wn) obj).e;
            case 2:
                return ((vl0) obj).a;
            case 3:
                return ((n57) obj).j1();
            case 4:
                return -((xvb) obj).top_message;
            case 5:
                return ((tw4) obj).e.bid_date;
            case 6:
                return ((String) ((Map.Entry) obj).getKey()).hashCode();
            case 7:
                wj5 wj5Var = (wj5) obj;
                return wj5Var.d - wj5Var.b;
            case 8:
                return Integer.parseInt((String) obj);
            case 9:
                return ((a9c) obj).id;
            case 10:
                return ((a9c) obj).id;
            case 11:
                lfc lfcVar = (lfc) obj;
                int i = lfcVar.date;
                return (i <= 0 || lfcVar.reaction != null) ? TLObject.FLAG_31 : -i;
            case 12:
                lfc lfcVar2 = (lfc) obj;
                int i2 = lfcVar2.date;
                return (i2 <= 0 || lfcVar2.reaction != null) ? TLObject.FLAG_31 : -i2;
            case 13:
                return -((x0d) obj).date;
            case 14:
                return ((cwc) obj).sold_out ? 1 : 0;
            case 15:
                return ((cwc) obj).birthday ? -1 : 0;
            case 16:
                return ((cwc) obj).sold_out ? 1 : 0;
            case 17:
                return ((cwc) obj).sold_out ? 1 : 0;
            case 18:
                return ((cwc) obj).birthday ? -1 : 0;
            case 19:
                return ((cwc) obj).sold_out ? 1 : 0;
            case 20:
                return ((i0d) obj).date;
            case 21:
                return -((i0d) b50.g(1, ((nmc) obj).stories)).date;
            default:
                return ((Integer) ((Object[]) obj)[1]).intValue();
        }
    }
}
