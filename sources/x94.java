// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x94 extends qce {
    public final /* synthetic */ byte q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x94(Context context, int i, int i2, boolean z, xfe xfeVar, cge cgeVar, dge dgeVar, bqd bqdVar, int i3, int i4) {
        super(context, i, i2, z, xfeVar, cgeVar, dgeVar, bqdVar, i3, i4);
        this.q3 = (byte) 4;
    }

    @Override // pn9
    public final boolean C1(View view) {
        switch (this.q3) {
            case 4:
                if (view instanceof a5e) {
                    a5e a5eVar = (a5e) view;
                    if (a5eVar.N > 0.0f || a5eVar.Q.d()) {
                        return false;
                    }
                }
                return true;
            default:
                return super.C1(view);
        }
    }

    @Override // pn9
    public final Integer d1(int i) {
        switch (this.q3) {
            case 0:
                zae G = this.j3.G(i);
                if (G != null && G.d == 2) {
                    break;
                } else {
                    break;
                }
                break;
        }
        return super.d1(i);
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
    public /* synthetic */ x94(Context context, int i, int i2, boolean z, xfe xfeVar, cge cgeVar, dge dgeVar, bqd bqdVar, byte b) {
        super(context, i, i2, z, xfeVar, cgeVar, dgeVar, bqdVar);
        this.q3 = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x94(e eVar, xfe xfeVar, cge cgeVar, dge dgeVar) {
        super(eVar, xfeVar, cgeVar, dgeVar);
        this.q3 = (byte) 0;
    }
}
