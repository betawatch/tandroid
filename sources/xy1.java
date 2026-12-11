// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xy1 extends Property {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xy1(Class cls, String str, byte b) {
        super(cls, str);
        this.a = b;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                return Integer.valueOf(Math.round(((View) obj).getTranslationY()));
            case 1:
                return Float.valueOf(((td2) obj).Jd);
            case 2:
                return Float.valueOf(((al8) obj).a);
            case 3:
                return Float.valueOf(((ec9) obj).w);
            default:
                return Float.valueOf(((dzb) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((td2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((al8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((ec9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                dzb dzbVar = (dzb) obj;
                dzbVar.h = ((Float) obj2).floatValue();
                dzbVar.invalidate();
                break;
        }
    }
}
