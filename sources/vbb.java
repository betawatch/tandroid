// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vbb implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vbb(TextView textView, Object obj, byte b) {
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
                    cn.g3(new abb((Object) textView, (Object) charSequence, (byte) 4));
                    break;
                }
                break;
            default:
                vj6 vj6Var = (vj6) textView;
                b81 b81Var = (b81) obj;
                if (vj6Var.getLayout() != null && vj6Var.getLayout().getLineCount() > 0) {
                    b81Var.setTranslationX(Math.min(0.0f, ((vj6Var.getLayout().getLineRight(0) + (vj6Var.getPaddingLeft() + vj6Var.getLeft())) + cn.M(6.0f)) - b81Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
