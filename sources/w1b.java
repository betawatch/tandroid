// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w1b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w1b(TextView textView, Object obj, byte b) {
        this.a = b;
        this.b = textView;
        this.c = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        byte b = this.a;
        Object obj = this.c;
        TextView textView = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                if (i3 - i != i7 - i5) {
                    bm.f3(new hra((Object) textView, (Object) charSequence, (byte) 12));
                    break;
                }
                break;
            default:
                dd6 dd6Var = (dd6) textView;
                k61 k61Var = (k61) obj;
                if (dd6Var.getLayout() != null && dd6Var.getLayout().getLineCount() > 0) {
                    k61Var.setTranslationX(Math.min(0.0f, ((dd6Var.getLayout().getLineRight(0) + (dd6Var.getPaddingLeft() + dd6Var.getLeft())) + bm.M(6.0f)) - k61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
