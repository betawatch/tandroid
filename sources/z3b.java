// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z3b implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z3b(TextView textView, Object obj, byte b) {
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
                    bm.g3(new qma((Object) textView, (Object) charSequence, (byte) 20));
                    break;
                }
                break;
            default:
                ud6 ud6Var = (ud6) textView;
                h61 h61Var = (h61) obj;
                if (ud6Var.getLayout() != null && ud6Var.getLayout().getLineCount() > 0) {
                    h61Var.setTranslationX(Math.min(0.0f, ((ud6Var.getLayout().getLineRight(0) + (ud6Var.getPaddingLeft() + ud6Var.getLeft())) + bm.M(6.0f)) - h61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
