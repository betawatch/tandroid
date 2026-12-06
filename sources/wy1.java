// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wy1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wy1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((qd2) obj).yd);
            case 2:
                return Float.valueOf(((ck8) obj).a);
            case 3:
                return Float.valueOf(((ib9) obj).w);
            default:
                return Float.valueOf(((nyb) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((qd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((ck8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((ib9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                nyb nybVar = (nyb) obj;
                nybVar.h = ((Float) obj2).floatValue();
                nybVar.invalidate();
                break;
        }
    }
}
