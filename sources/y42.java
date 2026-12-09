// default package

import android.content.Context;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class y42 extends kbb {
    public final /* synthetic */ byte L = 1;
    public final /* synthetic */ Object M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y42(f8c f8cVar, Context context, bo4 bo4Var) {
        super(context, bo4Var, 0, null);
        this.M = f8cVar;
    }

    @Override // kbb
    public final void e(boolean z, boolean z2) {
        switch (this.L) {
            case 2:
                super.e(z, z2);
                f8c f8cVar = (f8c) this.M;
                j6c j6cVar = f8cVar.n;
                if (!z2) {
                    ((TextView) j6cVar.d).animate().cancel();
                    ((TextView) f8cVar.n.d).setAlpha(z ? 0.0f : 1.0f);
                    break;
                } else {
                    ((TextView) j6cVar.d).animate().alpha(z ? 0.0f : 1.0f).start();
                    break;
                }
            default:
                super.e(z, z2);
                break;
        }
    }

    @Override // android.view.View
    public final float getTranslationY() {
        switch (this.L) {
            case 0:
                return super.getTranslationY() - ((l52) this.M).b0;
            default:
                return super.getTranslationY();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                xba xbaVar = ((tba) this.M).d;
                super.onMeasure(i, js8.f(xbaVar.e, xbaVar.n - xbaVar.r.getPaddingTop(), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.L) {
            case 0:
                super.setTranslationY(f + ((l52) this.M).b0);
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y42(int i, g83 g83Var, tba tbaVar, Context context) {
        super(context, null, i, g83Var);
        this.M = tbaVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y42(l52 l52Var, Context context, bo4 bo4Var, iwb iwbVar) {
        super(context, bo4Var, 1, iwbVar);
        this.M = l52Var;
    }
}
