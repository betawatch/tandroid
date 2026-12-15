// default package

import android.util.Property;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                return Float.valueOf(((yd2) obj).Ud);
            case 2:
                return Float.valueOf(((gm8) obj).a);
            case 3:
                return Float.valueOf(((md9) obj).w);
            default:
                return Float.valueOf(((g1c) obj).h);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((View) obj).setTranslationY(((Integer) obj2).intValue());
                break;
            case 1:
                ((yd2) obj).setAnimationOffsetX(((Float) obj2).floatValue());
                break;
            case 2:
                ((gm8) obj).b(((Float) obj2).floatValue());
                break;
            case 3:
                ((md9) obj).setTransitionProgress(((Float) obj2).floatValue());
                break;
            default:
                g1c g1cVar = (g1c) obj;
                g1cVar.h = ((Float) obj2).floatValue();
                g1cVar.invalidate();
                break;
        }
    }
}
