// default package

import java.util.Comparator;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf9 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh9 b;

    public /* synthetic */ wf9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                vg9 vg9Var = eh9Var.e;
                Integer num = (Integer) vg9Var.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                Integer num2 = (Integer) vg9Var.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                if (num == null) {
                    return 1;
                }
                if (num2 != null) {
                    return num2.intValue() - num.intValue();
                }
                return -1;
            case 1:
                vg9 vg9Var2 = eh9Var.e;
                Integer num3 = (Integer) vg9Var2.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                Integer num4 = (Integer) vg9Var2.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                if (num3 == null) {
                    return 1;
                }
                if (num4 != null) {
                    return num4.intValue() - num3.intValue();
                }
                return -1;
            default:
                vg9 vg9Var3 = eh9Var.e;
                Integer num5 = (Integer) vg9Var3.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                Integer num6 = (Integer) vg9Var3.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                if (num5 == null) {
                    return 1;
                }
                if (num6 != null) {
                    return num6.intValue() - num5.intValue();
                }
                return -1;
        }
    }
}
