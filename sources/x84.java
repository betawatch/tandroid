// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x84 extends qsc {
    public final /* synthetic */ byte r3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x84(Context context, int i, int i2, boolean z, rvc rvcVar, wvc wvcVar, xvc xvcVar, f6c f6cVar, int i3, int i4) {
        super(context, i, i2, z, rvcVar, wvcVar, xvcVar, f6cVar, i3, i4);
        this.r3 = (byte) 4;
    }

    @Override // bn9
    public final boolean B1(View view) {
        switch (this.r3) {
            case 4:
                if (view instanceof elc) {
                    elc elcVar = (elc) view;
                    if (elcVar.N > 0.0f || elcVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.B1(view);
        }
    }

    @Override // bn9
    public final Integer c1(int i) {
        switch (this.r3) {
            case 0:
                zqc G = this.k3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.c1(i);
    }

    @Override // bn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.r3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (cm.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x84(Context context, int i, int i2, boolean z, rvc rvcVar, wvc wvcVar, xvc xvcVar, f6c f6cVar, byte b) {
        super(context, i, i2, z, rvcVar, wvcVar, xvcVar, f6cVar);
        this.r3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x84(e eVar, rvc rvcVar, wvc wvcVar, xvc xvcVar) {
        super(eVar, rvcVar, wvcVar, xvcVar);
        this.r3 = (byte) 0;
    }
}
