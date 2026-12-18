// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w9b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w9b(TextView textView, Object obj, byte b) {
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
                    cm.f3(new gka((Object) textView, (Object) charSequence, (byte) 26));
                    break;
                }
                break;
            default:
                mi6 mi6Var = (mi6) textView;
                b71 b71Var = (b71) obj;
                if (mi6Var.getLayout() != null && mi6Var.getLayout().getLineCount() > 0) {
                    b71Var.setTranslationX(Math.min(0.0f, ((mi6Var.getLayout().getLineRight(0) + (mi6Var.getPaddingLeft() + mi6Var.getLeft())) + cm.M(6.0f)) - b71Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
