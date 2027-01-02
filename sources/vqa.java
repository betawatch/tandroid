// default package

import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class vqa implements View.OnLayoutChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TextView b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vqa(TextView textView, Object obj, byte b) {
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
                    pm.h3(new npa((Object) textView, (Object) charSequence, (byte) 6));
                    break;
                }
                break;
            default:
                x76 x76Var = (x76) textView;
                a61 a61Var = (a61) obj;
                if (x76Var.getLayout() != null && x76Var.getLayout().getLineCount() > 0) {
                    a61Var.setTranslationX(Math.min(0.0f, ((x76Var.getLayout().getLineRight(0) + (x76Var.getPaddingLeft() + x76Var.getLeft())) + pm.M(6.0f)) - a61Var.getLeft()));
                    break;
                }
                break;
        }
    }
}
