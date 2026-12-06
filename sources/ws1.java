// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ws1 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ws1(gw1 gw1Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = gw1Var;
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                gw1 gw1Var = this.b;
                if (view == gw1Var.j3) {
                    ImageView imageView = gw1Var.h3;
                    int i5 = (imageView == null || imageView.getVisibility() == 8) ? 18 : 66;
                    ImageView imageView2 = gw1Var.i3;
                    if (imageView2 != null && imageView2.getVisibility() != 8) {
                        i5 += 48;
                    }
                    ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin = ul.M(i5);
                }
                super.measureChildWithMargins(view, i, i2, i3, i4);
                break;
            default:
                super.measureChildWithMargins(view, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 2:
                super.setTranslationY(f);
                this.b.m1.invalidate();
                break;
            default:
                super.setTranslationY(f);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                this.b.Gd.s(2, i == 0, getMeasuredWidth() > 0);
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
