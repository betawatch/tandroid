// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w72 extends View {
    public final /* synthetic */ byte a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w72(Context context, byte b) {
        super(context);
        this.a = b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 14:
                canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, brb.j0);
                break;
            case 15:
                canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, brb.j0);
                break;
            case 16:
                canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, brb.j0);
                break;
            case 17:
                canvas.drawLine(nd6.a0 ? 0.0f : hm.L(20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(20.0f) : 0), getMeasuredHeight() - 1, brb.j0);
                break;
            case 27:
                super.onDraw(canvas);
                canvas.drawLine(0.0f, hm.L(14.0f), 2.0f, getMeasuredHeight() - hm.L(14.0f), brb.j0);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(6.0f), TLObject.FLAG_30));
                break;
            case 2:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (hm.q.y * 0.4f), TLObject.FLAG_30));
                break;
            case 3:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(300.0f), TLObject.FLAG_30));
                break;
            case 4:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(60.0f), TLObject.FLAG_30));
                break;
            case 5:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), TLObject.FLAG_30));
                break;
            case 6:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(4.0f), TLObject.FLAG_30));
                break;
            case 7:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(81.0f), TLObject.FLAG_30));
                break;
            case 8:
                Point point = hm.q;
                int i3 = point.x;
                int i4 = point.y;
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (i4 * (i3 < i4 ? 0.56f : 0.3f)), TLObject.FLAG_30));
                break;
            case 9:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(db5.u5 ? 0.0f : 8.0f), TLObject.FLAG_30));
                break;
            case 10:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(5.0f), TLObject.FLAG_30));
                break;
            case 11:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), TLObject.FLAG_30));
                break;
            case 12:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), TLObject.FLAG_30));
                break;
            case 13:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(8.0f), TLObject.FLAG_30));
                break;
            case 14:
            case 15:
            case 16:
            case 17:
            case 27:
            default:
                super.onMeasure(i, i2);
                break;
            case 18:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(12.0f), TLObject.FLAG_30));
                break;
            case 19:
                setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(36.0f));
                break;
            case 20:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(68.0f), TLObject.FLAG_30));
                break;
            case 21:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(7.33f), TLObject.FLAG_30));
                break;
            case 22:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), TLObject.FLAG_30));
                break;
            case 23:
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), TLObject.FLAG_30));
                break;
            case 24:
                super.onMeasure(i, i2);
                setPivotX(getMeasuredWidth() / 2);
                setPivotY(getMeasuredHeight());
                break;
            case 25:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), TLObject.FLAG_30));
                break;
            case 26:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), TLObject.FLAG_30));
                break;
            case 28:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(4.0f), TLObject.FLAG_30));
                break;
        }
    }
}
