// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y94 extends cee {
    public final /* synthetic */ byte q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y94(Context context, int i, int i2, boolean z, jhe jheVar, ohe oheVar, phe pheVar, krd krdVar, int i3, int i4) {
        super(context, i, i2, z, jheVar, oheVar, pheVar, krdVar, i3, i4);
        this.q3 = (byte) 4;
    }

    @Override // oo9
    public final boolean C1(View view) {
        switch (this.q3) {
            case 4:
                if (view instanceof m6e) {
                    m6e m6eVar = (m6e) view;
                    if (m6eVar.N > 0.0f || m6eVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override // oo9
    public final Integer d1(int i) {
        switch (this.q3) {
            case 0:
                lce G = this.j3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.d1(i);
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.q3) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (an.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (an.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            case 3:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min((int) (an.q.y * 0.35f), View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y94(Context context, int i, int i2, boolean z, jhe jheVar, ohe oheVar, phe pheVar, krd krdVar, byte b) {
        super(context, i, i2, z, jheVar, oheVar, pheVar, krdVar);
        this.q3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y94(e eVar, jhe jheVar, ohe oheVar, phe pheVar) {
        super(eVar, jheVar, oheVar, pheVar);
        this.q3 = (byte) 0;
    }
}
