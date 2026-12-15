// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z1b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z1b(TextView textView, Object obj, byte b) {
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
                    bm.f3(new ara((Object) textView, (Object) charSequence, (byte) 13));
                    break;
                }
                break;
            default:
                fd6 fd6Var = (fd6) textView;
                k61 k61Var = (k61) obj;
                if (fd6Var.getLayout() != null && fd6Var.getLayout().getLineCount() > 0) {
                    k61Var.setTranslationX(Math.min(0.0f, ((fd6Var.getLayout().getLineRight(0) + (fd6Var.getPaddingLeft() + fd6Var.getLeft())) + bm.M(6.0f)) - k61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
