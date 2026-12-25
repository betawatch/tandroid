// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class wab implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wab(TextView textView, Object obj, byte b) {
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
                    cn.g3(new xab((Object) textView, (Object) charSequence, (byte) 1));
                    break;
                }
                break;
            default:
                tj6 tj6Var = (tj6) textView;
                z71 z71Var = (z71) obj;
                if (tj6Var.getLayout() != null && tj6Var.getLayout().getLineCount() > 0) {
                    z71Var.setTranslationX(Math.min(0.0f, ((tj6Var.getLayout().getLineRight(0) + (tj6Var.getPaddingLeft() + tj6Var.getLeft())) + cn.M(6.0f)) - z71Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
